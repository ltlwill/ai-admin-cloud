package cn.iocoder.yudao.module.erp.service.tcas;


import cn.iocoder.yudao.module.erp.controller.admin.tcas.vo.ChipScatterPlotReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.tcas.ErpPc1ChipRecordDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.tcas.ErpPc3ChipRecordDO;
import cn.iocoder.yudao.module.erp.dal.mysql.tcas.ErpChipFailRecordMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.tcas.ErpPc1ChipRecordMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.tcas.ErpPc3ChipRecordMapper;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Slf4j
@Service
@Validated
public class ChipScatterPlotServiceImpl implements ChipScatterPlotService{


    @Autowired
    ErpPc1ChipRecordMapper erpPc1ChipRecordMapper;

    @Autowired
    ErpPc3ChipRecordMapper erpPc3ChipRecordMapper;


    @Override
    public JSONObject scatterPlotEcharts(ChipScatterPlotReqVO chipScatterPlotReqVO) {

        JSONObject jsonObject = new JSONObject();

        List<ErpPc1ChipRecordDO> erpPc1ChipRecordDOS = erpPc1ChipRecordMapper.SelectPowerScatterPlotEchartData(chipScatterPlotReqVO);
        String[][] pc1PowerData = new String[erpPc1ChipRecordDOS.size()][2];
        for(int i=0;i<erpPc1ChipRecordDOS.size();i++){
            pc1PowerData[i][0] = String.valueOf(i);
            pc1PowerData[i][1] = String.valueOf(erpPc1ChipRecordDOS.get(i).getPower());
        }
        jsonObject.put("pc1PowerData",pc1PowerData);
        List<ErpPc3ChipRecordDO> erpPc3ChipRecordDOS = erpPc3ChipRecordMapper.selectPc3ScatterPlotEchartData(chipScatterPlotReqVO);

        String[][] pc3PowerData = new String[erpPc3ChipRecordDOS.size()][2];
        String[][] pc3wavelengthData = new String[erpPc3ChipRecordDOS.size()][2];
        String[][] pc3wavelengthDriftData = new String[erpPc3ChipRecordDOS.size()][2];
        String[][] pc3VoltageData = new String[erpPc3ChipRecordDOS.size()][2];
        String[][] pc3HouseTemperatureData = new String[erpPc3ChipRecordDOS.size()][2];
        String[][] pc3BootTemperatureData = new String[erpPc3ChipRecordDOS.size()][2];
        for(int j=0;j<erpPc3ChipRecordDOS.size();j++){
            //功率
            pc3PowerData[j][0] = String.valueOf(j);
            pc3PowerData[j][1] = String.valueOf(erpPc3ChipRecordDOS.get(j).getPower());

            //波长
            if(StringUtils.isNotEmpty(erpPc3ChipRecordDOS.get(j).getWavelength())){
                pc3wavelengthData[j][0] = String.valueOf(j);
                pc3wavelengthData[j][1] = String.valueOf(erpPc3ChipRecordDOS.get(j).getWavelength());
            }

            if(StringUtils.isNotEmpty(erpPc3ChipRecordDOS.get(j).getWavelengthDrift())){
                //波长漂移
                pc3wavelengthDriftData[j][0] = String.valueOf(j);
                pc3wavelengthDriftData[j][1] = String.valueOf(erpPc3ChipRecordDOS.get(j).getWavelengthDrift());
            }

            String voltage = erpPc3ChipRecordDOS.get(j).getVoltage();
            if(StringUtils.isNotEmpty(voltage) && Double.valueOf(voltage) >=0){
                //电压
                pc3VoltageData[j][0] = String.valueOf(j);
                pc3VoltageData[j][1] = String.valueOf(erpPc3ChipRecordDOS.get(j).getVoltage());
            }

            String houseTemperature = erpPc3ChipRecordDOS.get(j).getHouseTemperature();
            if(StringUtils.isNotEmpty(houseTemperature) && Double.valueOf(houseTemperature) >= 25){
                //壳体温度
                pc3HouseTemperatureData[j][0] = String.valueOf(j);
                pc3HouseTemperatureData[j][1] = String.valueOf(erpPc3ChipRecordDOS.get(j).getHouseTemperature());
            }

            String bootTemperature = erpPc3ChipRecordDOS.get(j).getBootTemperature();
            if(StringUtils.isNotEmpty(bootTemperature) && Double.valueOf(bootTemperature) >= 25){
                //boot温度
                pc3BootTemperatureData[j][0] = String.valueOf(j);
                pc3BootTemperatureData[j][1] = String.valueOf(erpPc3ChipRecordDOS.get(j).getBootTemperature());
            }


        }
        jsonObject.put("pc3PowerData",pc3PowerData);
        jsonObject.put("pc3wavelengthData",pc3wavelengthData);
        jsonObject.put("pc3wavelengthDriftData",pc3wavelengthDriftData);
        jsonObject.put("pc3VoltageData",pc3VoltageData);
        jsonObject.put("pc3HouseTemperatureData",pc3HouseTemperatureData);
        jsonObject.put("pc3BootTemperatureData",pc3BootTemperatureData);
        return jsonObject;

    }





}
