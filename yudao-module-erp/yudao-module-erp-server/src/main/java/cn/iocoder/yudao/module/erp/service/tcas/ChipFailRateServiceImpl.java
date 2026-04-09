package cn.iocoder.yudao.module.erp.service.tcas;
import cn.iocoder.yudao.framework.common.exception.enums.GlobalErrorCodeConstants;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.tcas.vo.ChipFailRateReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.tcas.vo.ChipRateReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.tcas.*;
import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.tcas.*;
import com.alibaba.cloud.commons.lang.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
@Slf4j
@Service
@Validated
public class ChipFailRateServiceImpl implements ChipFailRateService{


    @Autowired
    ErpWipRcardProfileMapper wipRcardProfileMapper;

    @Autowired
    ErpMasterMapper masterMapper;

    @Autowired
    ErpResultTabMapper resultTabMapper;

    @Autowired
    ErpProductMapper erpProductMapper;

    @Autowired
    ErpChipFailRecordMapper chipFailRecordMapper;

    @Autowired
    ErpPc1ChipRecordMapper erpPc1ChipRecordMapper;

    @Autowired
    ErpPc3ChipRecordMapper erpPc3ChipRecordMapper;

    @Autowired
    ErpTabColumnsMapper tabColumnsMapper;

    @Autowired
    private RedisTemplate redisTemplate;

    final String TCAS_KEY ="tcas:pump_new_test:";

    @Value("${yudao.tcas.data-base}")
    private String DATA_BASE;

    private static final DateTimeFormatter INPUT_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    private static final DateTimeFormatter OUTPUT_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private static final ZoneId DEFAULT_ZONE = ZoneId.of("Asia/Shanghai");
    private static final Pattern PATTERN = Pattern.compile("^(\\d+)\\.$");

    private static final  String CHIP_PC1 ="pc1";
    private static final  String CHIP_PC3 ="pc3";

    private static final  String SHORT_LINE = "-";
    private static final  String PREFIX_C = "C";
    private static final  String SUFFIX_LU = "LU";


    private List<String> getTableColumns(String tableName,String databaseName){
        List<String>  columnNames = tabColumnsMapper.getTableColumns(databaseName,tableName);
        return columnNames;
    }

    private String pc3AppendSql(List<String> tableColums,String tableName){
        String REGEX = "^设电流\\d+$";
        String REGEX_WAVElENGTH = "^中心波长\\d+$";
        String REGEX_BAK ="^设电流(\\d+)$";
        Pattern pattern = Pattern.compile(REGEX_BAK);
        List<String> match = tableColums.stream().filter(item->item.matches(REGEX)).collect(Collectors.toList());
        final boolean hasWavelengthDrift = tableColums.stream().anyMatch("波长漂移"::equals);
        final boolean hasWavelength = tableColums != null && tableColums.stream().anyMatch(item -> item.matches(REGEX_WAVElENGTH));
        StringBuilder appendSql = new StringBuilder();
            if(match.size() > 0){
                for(int i=0;i<match.size();i++){
                    String item = match.get(i);
                    Matcher matcher = pattern.matcher(item);
                    String num ="";
                    if(matcher.matches()){
                        num = matcher.group(1);
                    }else{
                        num = item.replace("设电流","");
                    }
                    if(i != 0){
                        appendSql.append("UNION ALL \n");
                    }
                    appendSql.append("SELECT\n" +
                            "  `序列号` AS rcard_no,\n" +
                            "  `产品型号` AS product_code,\n" +
                            "  `芯片类型` AS chip_type,\n" +
                            "  `设NA电流` AS na_current, \n");
                    if(hasWavelengthDrift){
                        appendSql.append( "  `波长漂移` AS wavelength_drift,\n");
                    }
                    if(hasWavelength){
                        appendSql.append( "  `中心波长"+num+"` AS wavelength,\n");
                    }
                    appendSql.append(
                            "  `功率漂移` AS power_drift,\n" +
                            "  `BOOT温度` AS boot_temperature,\n" +
                            "  `壳体温度` AS house_temperature,\n" +
                            "  `测试工位` AS test_station,\n" +
                            "  `备注` AS remark,\n" +
                            "  `测试开始时间` AS start_time,\n" +
                            "  `设电流"+num+"` AS match_current,\n" +
                            "  `功率"+num+"` AS power,\n" +
                            "  `电压"+num+"` AS voltage\n" +
                            " FROM `"+tableName+"`\n" +
                            " WHERE `设NA电流` = `设电流"+num+"`\n" +
                            " AND `电压"+num+"` != 0 \n"+
                            " AND `功率"+num+"` != 0 \n"+
                            " AND `设NA电流` IS NOT NULL \n");
                }
            }

       return appendSql.toString();
    }


    private String pc1AppendSql(List<String> tableColums,String tableName){
        String REGEX = "^设电流\\d+$";
        String REGEX_BAK ="^设电流(\\d+)$";
        Pattern pattern = Pattern.compile(REGEX_BAK);
        List<String> match = tableColums.stream().filter(item->item.matches(REGEX)).collect(Collectors.toList());
        StringBuilder appendSql = new StringBuilder();
        if(match.size() > 0){
            for(int i=0;i<match.size();i++){
                String item = match.get(i);
                Matcher matcher = pattern.matcher(item);
                String num ="";
                if(matcher.matches()){
                    num = matcher.group(1);
                }else{
                    num = item.replace("设电流","");
                }
                if(i != 0){
                    appendSql.append("UNION ALL \n");
                }
                appendSql.append("SELECT\n" +
                        "  `序列号` AS rcard_no,\n" +
                        "  `产品型号` AS product_code,\n" +
                        "  `芯片类型` AS chip_type,\n" +
                        "  `测试工位` AS test_station,\n" +
                        "  `备注` AS remark,\n" +
                        "  `测试开始时间` AS start_time,\n" +
                        "  `设电流"+num+"` AS match_current,\n" +
                        "  `功率"+num+"` AS power,\n" +
                        "  `电压"+num+"` AS voltage \n" +
                        "FROM `"+tableName+"`\n" +
                        "WHERE `设NA电流` = `设电流"+num+"`\n" +
                        " AND `电压"+num+"` != 0 \n"+
                        " AND `功率"+num+"` != 0 \n"+
                        " AND `设NA电流` IS NOT NULL \n");
            }
        }
        return appendSql.toString();
    }

    //@Transactional(rollbackFor = Exception.class)
    @Override
    public void chipFailRecord(String startTime, String endTime) {

            ChipFailRateReqVO rateReqVo = null;
            List<ErpMasterDO> erpMasterDOS = null;
            if(StringUtils.isBlank(startTime) && StringUtils.isBlank(endTime)){
                //如果参数都为空则默认当前时间
                SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
                String currentDateStr = sdf.format(new Date());
                startTime = currentDateStr+"000000";
                endTime = currentDateStr+"235959";
                rateReqVo = ChipFailRateReqVO.builder().build().setStartTime(startTime).setEndTime(endTime);
                //查询出当天所有产品型号的数据
                erpMasterDOS = masterMapper.selectMasterListByRcardNo(rateReqVo);
            }else{
                //测试
                rateReqVo = ChipFailRateReqVO.builder().build().setStartTime(startTime).setEndTime(endTime);
                //查询出当天所有产品型号的数据
                erpMasterDOS = masterMapper.selectMasterListByRcardNo(rateReqVo);

            }
            //筛选出pc1与pc3的数据
            erpMasterDOS = erpMasterDOS.stream().filter(item->item.getStation().toLowerCase().equals(CHIP_PC1) || item.getStation().toLowerCase().equals(CHIP_PC3)).toList();
            //获取当天，查出的序列号下的工单单号
            Date startDate = null;
            Date endDate = null;
            try {
                startDate = parseToDate(startTime);
                endDate = parseToDate(endTime);
            } catch (IllegalArgumentException e) {
                throw new RuntimeException(e);
            }
            List<String> rcardNoList = erpMasterDOS.stream().map(ErpMasterDO::getRcardNo).toList();
            ChipRateReqVO chipRateReqVO = ChipRateReqVO.builder().build()
                    //.setStartTime(startDate)
                   // .setEndTime(endDate)
                    .setRcardNoList(rcardNoList);
            List<ErpWipRcardProfileDO> erpWipRcardProfileDOS = wipRcardProfileMapper.selectWipRcardProfileListByRcardNo(chipRateReqVO);

            //获取序列号对应的工单单号map
            Map<String,String> map = erpWipRcardProfileDOS.stream().collect(
                    Collectors.toMap(ErpWipRcardProfileDO::getRcardNo,
                    ErpWipRcardProfileDO::getOrderNo,
                    (existingValue, newValue) -> existingValue ));
            //设置工单单号
            erpMasterDOS.forEach(item->{
                item.setOrderNo(map.get(item.getRcardNo()));
            });

            //查询出产品型号对应的单个器件内芯片数
            List<ErpProductDO> erpProductDOS = erpProductMapper.selectList();
            Map<String, Integer> collect = erpProductDOS.stream()
                    .filter(item->StringUtils.isNotEmpty(item.getStandard()) && item.getChipChannels() != null)
                    .collect(Collectors.toMap(
                            ErpProductDO::getStandard,
                            ErpProductDO::getChipChannels,
                            (existingValue, newValue) -> {
                                if (existingValue != null) {
                                    return existingValue;
                                }
                                return newValue;
                            }));

            //获取按产品型号，工单单号，pc1与pc3的序列号map,与表map
            Map<String,List<String>> rcardNoMap = new HashMap<>();
            Map<String,Set<String>> tableMap = new HashMap<>();

            erpMasterDOS.forEach(item -> {
                String key = item.getProductCode() + ":" + item.getOrderNo() + ":" + item.getStation().toLowerCase();
                String rcardNo = item.getRcardNo();
                String tableName = item.getResultTableId();

                addToMap(rcardNoMap, key, rcardNo);
                addToMapToSet(tableMap, key, tableName);
            });

            Map<String,String> keyMap = new HashMap<>();
            //生成当天的ErpChipFailRecordDO对象
            LocalDateTime workTime = null;
            if(StringUtils.isBlank(startTime) && StringUtils.isBlank(endTime)){
                workTime = LocalDateTime.now();
            }else{
                workTime = parseLocalDateTime(startTime);
            }
            // 先删除当天的老数据
            final String workDayStr = workTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            chipFailRecordMapper.deleteByWorkDay(workDayStr);
            erpPc1ChipRecordMapper.deleteByWorkDay(workDayStr);
            erpPc3ChipRecordMapper.deleteByWorkDay(workDayStr);

            for(String key:rcardNoMap.keySet()){
                if(keyMap.containsKey(key)){
                    continue;
                }
                Set<String> tables = tableMap.get(key);
                keyMap.put(key,"1");
                String[] split = key.split(":");
                List<ErpChipTestDataDO> pc1ResultTabData = null;
                List<ErpChipTestDataDO> pc3ResultTabData = null;
                if(split[2].equals(CHIP_PC1)){
                    pc1ResultTabData = getResultTabData(tables, rcardNoMap, rateReqVo, key,CHIP_PC1);
                    String selectkey = split[0]+":"+split[1]+":"+CHIP_PC3;
                    keyMap.put(selectkey,"1");
                    Set<String> pc3Tables = tableMap.get(selectkey);
                    pc3ResultTabData = getResultTabData(pc3Tables, rcardNoMap, rateReqVo, selectkey,CHIP_PC3);
                }else{
                    pc3ResultTabData = getResultTabData(tables, rcardNoMap, rateReqVo, key,CHIP_PC3);
                    String selectkey = split[0]+":"+split[1]+":"+CHIP_PC1;
                    keyMap.put(selectkey,"1");
                    Set<String> pc1Tables = tableMap.get(selectkey);
                    pc1ResultTabData = getResultTabData(pc1Tables, rcardNoMap, rateReqVo, selectkey,CHIP_PC1);
                }
                //计算pc1的芯片死亡数量
                AtomicLong pc1ChipFailNum = new AtomicLong();
                if(pc1ResultTabData != null){
                    pc1ResultTabData.forEach(item -> {
                        // 提取remark变量，减少重复调用getter
                        String remark = item.getRemark();
                        remark = extractNumber(remark);
                        // 检查remark非空
                        if (StringUtils.isNotEmpty(remark)) {
                            try {
                                // 转换为整数并累加（pc1ChipFailNum应为AtomicInteger，确保线程安全）
                                pc1ChipFailNum.addAndGet(Integer.parseInt(remark));
                            } catch (NumberFormatException e) {
                                // 处理转换失败的异常（建议日志记录，避免静默失败）
                                log.error("remark转换整数失败，remark值：{}", remark, e);
                            }
                        }
                    });
                }

                //截取芯片路数
                long chipPerDeviceNum = numOfChips(split[0]);
                //计算pc3的芯片死亡数量
                //pc3的芯片死亡数量 = 功率漂移/单芯片平均功率
                //单芯片平均功率 = 该电流点下平均功率/单个器件内芯片数
                Double total_power = 0.00;
                Double average_power;
                Double per_average_power;
                AtomicLong pc3ChipFailNum = new AtomicLong();
                if(pc3ResultTabData != null){
                    total_power = pc3ResultTabData.stream().mapToDouble(item->{
                        if(StringUtils.isNotEmpty(item.getPower())){
                            return Double.valueOf(item.getPower());
                        }else{
                            return 0;
                        }
                      }).sum();
                    //计算pc3的平均功率
                    average_power = total_power/pc3ResultTabData.size();

                    //单芯片器件数
                    chipPerDeviceNum = chipPerDeviceNum > 0 ? chipPerDeviceNum : collect.get(split[0]) == null ? 0 : collect.get(split[0]);


                    //单芯片平均功率
                    if(chipPerDeviceNum > 0){
                        per_average_power = average_power/chipPerDeviceNum;
                    } else {
                        per_average_power = 0.0;
                    }

                    pc3ResultTabData.forEach(item->{
                        Double powerDrift = 0.0;
                        if(StringUtils.isNotEmpty(item.getPowerDrift())){
                            powerDrift=  Double.valueOf(item.getPowerDrift());
                        }
                        double power = 0.0;
                        if(per_average_power > 0){
                            power = (double) powerDrift / per_average_power;
                        }

                        if(power < 0){
                            pc3ChipFailNum.addAndGet((int) Math.round(power));
                        }
                    });
                } else {
                    average_power = 0.0;
                    per_average_power = 0.0;
                }

                long pc1deviceCount = pc1ResultTabData == null ? 0: pc1ResultTabData.size();
                long pc3DeviceCount = pc3ResultTabData == null ? 0: pc3ResultTabData.size();
                //生成当天的ErpChipFailRecordDO对象
//                LocalDateTime workTime = null;
//                if(StringUtils.isBlank(startTime) && StringUtils.isBlank(endTime)){
//                    workTime = LocalDateTime.now();
//                }else{
//                    workTime = parseLocalDateTime(startTime);
//                }


                ErpChipFailRecordDO erpChipFailRecordDO = ErpChipFailRecordDO.builder().build()
                        .setProductCode(split[0])
                        .setOrderNo(split[1])
                        .setWorkTime(workTime)
                        .setChipsPerDeviceNum(chipPerDeviceNum)
                        .setPc1DeviceCount(pc1deviceCount)
                        .setPc3DeviceCount(pc3DeviceCount)
                        .setPc1ChipFailNum(pc1ChipFailNum.get())
                        .setPc3ChipFailNum(Math.abs(pc3ChipFailNum.get()));

                int insert = chipFailRecordMapper.insert(erpChipFailRecordDO);
                if(insert > 0){
                    //插入pc1记录表的数据
                    if(pc1ResultTabData != null){
                        pc1ResultTabData.forEach(item->{
                            ErpPc1ChipRecordDO erpPc1ChipRecordDO = ErpPc1ChipRecordDO.builder().build()
                                    .setChipFailRecordId(erpChipFailRecordDO.getId())
                                    .setPower(item.getPower());
                            erpPc1ChipRecordMapper.insert(erpPc1ChipRecordDO);
                        });
                    }
                    if(pc3ResultTabData != null){
                        pc3ResultTabData.forEach(item->{
                            ErpPc3ChipRecordDO erpPc3ChipRecordDO = ErpPc3ChipRecordDO.builder().build()
                                    .setChipFailRecordId(erpChipFailRecordDO.getId())
                                    .setPower(item.getPower())
                                    .setWavelength(item.getWavelength())
                                    .setWavelengthDrift(item.getWavelengthDrift())
                                    .setVoltage(item.getVoltage())
                                    .setHouseTemperature(item.getHouseTemperature())
                                    .setBootTemperature(item.getBootTemperature());
                            erpPc3ChipRecordMapper.insert(erpPc3ChipRecordDO);
                        });
                    }
                    log.info("时间：{},pc1与pc3死亡数量统计完成", LocalDateTime.now());
                }else{
                    log.error("时间：{},pc1与pc3死亡数量统计失败", LocalDateTime.now());
                }
            }

    }


    private List<ErpChipTestDataDO> getResultTabData(Set<String> tables,Map<String,List<String>> rcardNoMap,ChipFailRateReqVO rateReqVo,String key,String type){
        List<ErpChipTestDataDO> erpChipTestDataDOList = new ArrayList<>();
        if(tables == null){
             return  null;
        }
        for(String tableName: tables){
            tableName = tableName.toLowerCase();
            //获取表字段
            String sql ="";
            Object obj = redisTemplate.opsForValue().get(TCAS_KEY + tableName);
            if(obj != null){
                sql = obj.toString();
            }else{
                List<String> tableColums = getTableColumns(tableName, DATA_BASE);
                if(type == CHIP_PC1){
                    sql = pc1AppendSql(tableColums,tableName);
                }else if(type == CHIP_PC3){
                    sql = pc3AppendSql(tableColums,tableName);
                }
                if(StringUtils.isNotEmpty(sql)){
                    //redisTemplate.opsForValue().set(TCAS_KEY + tableName,sql,24, TimeUnit.HOURS);
                }
            }
            rateReqVo.setRcardNoList(rcardNoMap.get(key));
            rateReqVo.setSql(sql);
            List<ErpChipTestDataDO> erpChipTestDataDOS = null;
            try {
                erpChipTestDataDOS = resultTabMapper.selectResultTabData(rateReqVo);
            }catch (Exception e){
                log.error("执行sql失败，失败sql：{},错误原因：{}",sql, e);
            }
            //erpChipTestDataDOS去重
            List<ErpChipTestDataDO> distinctList = null;
            if(erpChipTestDataDOS != null && erpChipTestDataDOS.size() > 0){
                distinctList = erpChipTestDataDOS.stream()
                        .collect(Collectors.toMap(
                                ErpChipTestDataDO::getRcardNo,
                                Function.identity(), // value：当前对象本身
                                (existing, replacement) -> existing,
                                LinkedHashMap::new // 用LinkedHashMap保持插入顺序（与原列表排序一致）
                        ))
                        .values()
                        .stream()
                        .collect(Collectors.toList());
            }


            if(distinctList != null && distinctList.size() > 0){
                erpChipTestDataDOList.addAll(distinctList);
            }
        }
        if(erpChipTestDataDOList != null && erpChipTestDataDOList.size() > 0){
            erpChipTestDataDOList = erpChipTestDataDOList.stream().distinct().toList();
        }
       return  erpChipTestDataDOList;
    }


    private static void addToMap(Map<String, List<String>> map, String key, String value) {
        // computeIfAbsent：若key不存在，执行lambda创建新List；若存在，直接返回已有List
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
    }

    private static void addToMapToSet(Map<String, Set<String>> map, String key, String value) {
        // computeIfAbsent：若key不存在，执行lambda创建新List；若存在，直接返回已有List
        map.computeIfAbsent(key, k -> new HashSet<>()).add(value);
    }

    public static LocalDateTime parseLocalDateTime(String dateTimeStr) {
        if (dateTimeStr == null || dateTimeStr.trim().isEmpty()) {
            return null; // 处理 null 或空字符串
        }
        try {
            // 解析字符串为 LocalDateTime
            return LocalDateTime.parse(dateTimeStr, INPUT_FORMATTER);
        } catch (DateTimeParseException e) {
            // 捕获格式不匹配的异常（如字符串长度不对、数字无效等）
            System.err.println("字符串格式错误，无法解析为 LocalDateTime：" + dateTimeStr);
            e.printStackTrace();
            return null;
        }
    }

    public static LocalDateTime dateToLocalDateTime(Date date) {
        if (date == null) {
            return null; // 处理 null 情况
        }
        // Date -> Instant -> ZonedDateTime（系统默认时区）-> LocalDateTime
        return date.toInstant()
                .atZone(ZoneId.systemDefault()) // 系统默认时区（如 Asia/Shanghai）
                .toLocalDateTime();
    }

    private Date parseToDate(String inputTime) {
        // 处理null/空字符串
        if (inputTime == null || inputTime.trim().isEmpty()) {
            throw new IllegalArgumentException("输入时间字符串不能为空");
        }

        try {
            // 解析原格式为LocalDateTime
            LocalDateTime localDateTime = LocalDateTime.parse(inputTime.trim(), INPUT_FORMATTER);
            // 转换为Date（指定时区，避免时区偏差）
            return Date.from(localDateTime.atZone(DEFAULT_ZONE).toInstant());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    String.format("输入时间格式错误：%s，正确格式为yyyyMMddHHmmss（如20200624000000）", inputTime), e
            );
        }
    }


    @Override
    public List<ErpChipFailRecordDO> chipFailRate(ChipRateReqVO chipRateReqVO) {
        List<ErpChipFailRecordDO> erpChipFailRecordDOS = chipFailRecordMapper.selectChipFailRecordList(chipRateReqVO);
        erpChipFailRecordDOS.forEach(item->{
            BigDecimal pc1FailRate = calculate(item.getPc1ChipFailNum(),item.getPc1DeviceCount(),item.getChipsPerDeviceNum());
            BigDecimal pc3FailRate = calculate(item.getPc3ChipFailNum(),item.getPc3DeviceCount(), item.getChipsPerDeviceNum());
            BigDecimal pc1AndPc3FailRate = pc1FailRate.add(pc3FailRate);
            item.setPc1ChipFailRate(pc1FailRate.toString()+"%");
            item.setPc3ChipFailRate(pc3FailRate.toString()+"%");
            item.setPc1AndPc3ChipFailRate(pc1AndPc3FailRate.toString()+"%");
        });
        return erpChipFailRecordDOS;
    }


    /**
     * 计算 a÷b÷c 并保留4位小数
     */
    public BigDecimal calculate(long a, long b, long c) {
        if (b == 0 || c == 0) {
            return BigDecimal.ZERO;
        };
        // 计算并保留2位小数
        return BigDecimal.valueOf(a)
                .divide(BigDecimal.valueOf(b),2,RoundingMode.HALF_UP)
                .divide(BigDecimal.valueOf(c),2,RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))
                .setScale(2, RoundingMode.HALF_UP);
    }


    @Override
    public PageResult<ErpChipFailRecordDO> selectRecordPage(ChipRateReqVO chipRateReqVO) {

        chipRateReqVO.setOffset((chipRateReqVO.getPageNo()-1)*chipRateReqVO.getPageSize());
       /* PageResult<ErpChipFailRecordDO> pageResult = ChipFailRecordMapper.selectPage(chipRateReqVO);
        return pageResult;*/
        List<ErpChipFailRecordDO> erpChipFailRecordDOS = chipFailRecordMapper.selectChipFailRecordPage(chipRateReqVO);
        List<ErpChipFailRecordDO> recordDOS = chipFailRecordMapper.selectChipFailRecordPageCount(chipRateReqVO);

       /* Map<AbstractMap.SimpleEntry<String, String>, ErpChipFailRecordDO> mergedMap = erpChipFailRecordDOS.stream()
                .collect(Collectors.toMap(
                        // key：产品型号+工单单号的组合（SimpleEntry）
                        item -> new AbstractMap.SimpleEntry<>(item.getProductCode(), item.getOrderNo()),
                        // value：当前元素本身（作为初始值）
                        item -> item,
                        // 合并函数：当key重复时，对属性求和
                        (existing, current) -> {
                            // 新建一个合并后的对象（避免修改原始对象）
                            ErpChipFailRecordDO merged = new ErpChipFailRecordDO();
                            // 保留分组的key（产品型号和工单单号）
                            merged.setProductCode(existing.getProductCode());
                            merged.setOrderNo(existing.getOrderNo());
                            merged.setChipsPerDeviceNum(existing.getChipsPerDeviceNum());
                            // 对需要求和的属性累加（处理null值，避免NPE）
                            merged.setPc1ChipFailNum(
                                    Optional.ofNullable(existing.getPc1ChipFailNum()).orElse(0)
                                            + Optional.ofNullable(current.getPc1ChipFailNum()).orElse(0)
                            );
                            merged.setPc3ChipFailNum(
                                    Optional.ofNullable(existing.getPc3ChipFailNum()).orElse(0)
                                            + Optional.ofNullable(current.getPc3ChipFailNum()).orElse(0)
                            );
                            merged.setDeviceCount(
                                    Optional.ofNullable(existing.getDeviceCount()).orElse(0)
                                            + Optional.ofNullable(current.getDeviceCount()).orElse(0)
                            );
                            // 其他需要求和的属性（如failRate若需求和也类似处理，根据业务定）
                            // merged.setFailRate(...);

                            return merged;
                        }
                ));*/
        ArrayList<ErpChipFailRecordDO> failRecordDOS = new ArrayList<>(erpChipFailRecordDOS);
        PageResult<ErpChipFailRecordDO> pageResult = new PageResult<ErpChipFailRecordDO>(failRecordDOS,Long.valueOf(recordDOS.size()));
        return pageResult;
    }


    private int numOfChips(String productModelFullName) {
        String[] productModelSplit = productModelFullName.split(SHORT_LINE);
        String lastNumOfChipsStr = productModelSplit[productModelSplit.length - 1];
        int numOfChips = 0;
        try {
            if (lastNumOfChipsStr.contains(PREFIX_C) || lastNumOfChipsStr.contains(SUFFIX_LU)) {
                String prefixReplace = lastNumOfChipsStr.replace(PREFIX_C, "");
                String suffixReplace = prefixReplace.replace(SUFFIX_LU, "");
                numOfChips = Integer.valueOf(suffixReplace);
            }
        } catch (Exception e) {
            return 0;
        }
        return numOfChips;
    }

    public static String extractNumber(String input) {
        if (input == null) {
            return null;
        }
        Matcher matcher = PATTERN.matcher(input);
        // 若匹配成功，返回第一个捕获组（即数字部分）
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return input;
    }

    @Override
    public CommonResult intervalChipFailRecord(String startTime, String endTime) {

        if(StringUtils.isNotEmpty(startTime)&&StringUtils.isNotEmpty(endTime)){
            //new Thread(()->{
                intervalChipFailRecordExecute(startTime,endTime);
            //});
            return CommonResult.success("执行成功");
        }else{
           return  CommonResult.error(GlobalErrorCodeConstants.BAD_REQUEST.getCode(),"请求参数，开始时间与结束时间为空");
        }
    }



    private void intervalChipFailRecordExecute(String startTime, String endTime){
        List<LocalDateTime> dates = getDailyDates(startTime, endTime);
        for(LocalDateTime time : dates){
            String start = time.format(INPUT_FORMATTER);
            String end = getMaxTimeOfDay(start);
            chipFailRecord(start,end);
        }
    }



    public static List<LocalDateTime> getDailyDates(String startStr, String endStr) {
        // 1. 解析开始时间和结束时间
        LocalDateTime startTime = LocalDateTime.parse(startStr, INPUT_FORMATTER);
        LocalDateTime endTime = LocalDateTime.parse(endStr, INPUT_FORMATTER);

        // 校验：如果开始时间晚于结束时间，返回空列表
        if (startTime.isAfter(endTime)) {
            return new ArrayList<>();
        }

        // 2. 循环累加天数，收集所有时间点
        List<LocalDateTime> dateList = new ArrayList<>();
        LocalDateTime currentTime = startTime;

        while (!currentTime.isAfter(endTime)) { // 当前时间 <= 结束时间时继续
            dateList.add(currentTime); // 加入当前时间
            currentTime = currentTime.plusDays(1); // 加 1 天（自动处理月份/年份跨期，如 12月31日加1天为1月1日）
        }

        return dateList;
    }

    public static String getMaxTimeOfDay(String timeStr) {
        LocalDateTime dateTime = LocalDateTime.parse(timeStr, INPUT_FORMATTER);
        LocalDateTime maxTimeOfDay = dateTime
                .withHour(23)
                .withMinute(59)
                .withSecond(59);
        return maxTimeOfDay.format(INPUT_FORMATTER);
    }
}
