package cn.iocoder.yudao.framework.common.util.date;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 * 中国时区时间工具类
 * 提供获取中国标准时间的各种方法，适配JDK 17
 */
public class ChinaTimeUtils {
    
    /**
     * 中国时区标识
     */
    public static final String CHINA_ZONE_ID = "Asia/Shanghai";
    
    /**
     * 获取中国时区ID
     * @return ZoneId 中国时区对象
     */
    public static ZoneId getChinaZoneId() {
        return ZoneId.of(CHINA_ZONE_ID);
    }
    
    /**
     * 获取当前中国时间
     * @return LocalDateTime 当前中国时间
     */
    public static LocalDateTime getCurrentChinaTime() {
        return LocalDateTime.now(getChinaZoneId());
    }
    
    /**
     * 获取当前中国日期
     * @return LocalDate 当前中国日期
     */
    public static LocalDate getCurrentChinaDate() {
        return LocalDate.now(getChinaZoneId());
    }
    
    /**
     * 获取当前中国时间戳
     * @return long 当前中国时间戳(毫秒)
     */
    public static long getCurrentChinaTimestamp() {
        return Instant.now().atZone(getChinaZoneId()).toInstant().toEpochMilli();
    }
    
    /**
     * 将指定时间转换为中国时间
     * @param localDateTime 指定时间
     * @param zoneId 原始时区
     * @return LocalDateTime 转换后的中国时间
     */
    public static LocalDateTime convertToChinaTime(LocalDateTime localDateTime, ZoneId zoneId) {
        ZonedDateTime sourceZonedDateTime = localDateTime.atZone(zoneId);
        return sourceZonedDateTime.withZoneSameInstant(getChinaZoneId()).toLocalDateTime();
    }
    
    /**
     * 将Date对象转换为中国时间
     * @param date Date对象
     * @return LocalDateTime 中国时间
     */
    public static LocalDateTime convertToChinaTime(Date date) {
        return date.toInstant().atZone(getChinaZoneId()).toLocalDateTime();
    }
    
    /**
     * 将Instant对象转换为中国时间
     * @param instant Instant对象
     * @return LocalDateTime 中国时间
     */
    public static LocalDateTime convertToChinaTime(Instant instant) {
        return instant.atZone(getChinaZoneId()).toLocalDateTime();
    }
    
    /**
     * 格式化中国时间
     * @param pattern 时间格式模式
     * @return String 格式化后的时间字符串
     */
    public static String formatChinaTime(String pattern) {
        return getCurrentChinaTime().format(DateTimeFormatter.ofPattern(pattern));
    }
    
    /**
     * 格式化指定的中国时间
     * @param localDateTime 指定时间
     * @param pattern 时间格式模式
     * @return String 格式化后的时间字符串
     */
    public static String formatChinaTime(LocalDateTime localDateTime, String pattern) {
        return localDateTime.format(DateTimeFormatter.ofPattern(pattern));
    }
    
    /**
     * 获取中国时间的年份
     * @return int 年份
     */
    public static int getChinaYear() {
        return getCurrentChinaTime().getYear();
    }
    
    /**
     * 获取中国时间的月份
     * @return int 月份 (1-12)
     */
    public static int getChinaMonth() {
        return getCurrentChinaTime().getMonthValue();
    }
    
    /**
     * 获取中国时间的日期
     * @return int 日期
     */
    public static int getChinaDay() {
        return getCurrentChinaTime().getDayOfMonth();
    }
    
    /**
     * 获取中国时间的小时
     * @return int 小时 (0-23)
     */
    public static int getChinaHour() {
        return getCurrentChinaTime().getHour();
    }
    
    /**
     * 获取中国时间的分钟
     * @return int 分钟
     */
    public static int getChinaMinute() {
        return getCurrentChinaTime().getMinute();
    }
    
    /**
     * 获取中国时间的秒数
     * @return int 秒数
     */
    public static int getChinaSecond() {
        return getCurrentChinaTime().getSecond();
    }
    
    /**
     * 获取中国时间的毫秒数
     * @return int 毫秒数
     */
    public static int getChinaMillisecond() {
        return getCurrentChinaTime().getNano() / 1_000_000;
    }
    
    /**
     * 获取当前中国时区的ZonedDateTime
     * @return ZonedDateTime 中国时区的完整时间信息
     */
    public static ZonedDateTime getCurrentChinaZonedDateTime() {
        return ZonedDateTime.now(getChinaZoneId());
    }
}
