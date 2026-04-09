/**
 * @author TianLong Liu
 * @date 2025-12-30 09:50:37
 * @description
 */

package cn.iocoder.yudao.module.erp.utils;

import org.apache.commons.lang3.StringUtils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author TianLong Liu
 * @date 2025-12-30 09:50:37
 */
public final class MaterialUtils {

//    public static void main(String[] args) {
//        String str1 = "9W 976泵源锁波-V1-T壳体 C1 f105";
//        String str2 = "10W 940泵源-L1壳体-105um光纤（II）";
//        String str3 = "780W 976泵源 26PZE-L壳体  C26-f220";
//        String str4 = "290W 976锁波泵源 23PZE-R6壳体 C22 -f135";
//        System.out.println(extractShellTypeFromMaterialName(str1));
//        System.out.println(extractShellTypeFromMaterialName(str2));
//        System.out.println(extractShellTypeFromMaterialName(str3));
//        System.out.println(extractShellTypeFromMaterialName(str4));
//    }

    public static String extractShellTypeFromMaterialName(String materialName) {
        if (StringUtils.isBlank(materialName)) {
            return "";
        }
//        final String regex = "([A-Za-z0-9][A-Za-z0-9\\-]+)\\s*(?=壳体|锁波)";
        final String regex = "泵源(?:锁波)?[^\\w]*([\\w-]+)[^\\w]*壳体";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(materialName);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return "";
    }

    public static Integer extractChipChannelsFromMaterialName(String materialName) {
        if (StringUtils.isBlank(materialName)) {
            return null;
        }
        String[] strArr = materialName.split("\\s+");
        final Pattern chipPattern = Pattern.compile("[Cc]\\d{1,3}\\D*");
        final Pattern numberPattern = Pattern.compile("^\\d+$");
        String chipChannels = "";
        for(String str : strArr){
            str = str.toLowerCase().trim();
            if(chipPattern.matcher(str).find()){
                str = str.contains("-") ? str.split("-")[0] : str;
                chipChannels = str.replaceAll("[cC]", "").trim();
                break;
            }
        }
        return numberPattern.matcher(chipChannels).matches() ? Integer.parseInt(chipChannels) : null;
    }

}
