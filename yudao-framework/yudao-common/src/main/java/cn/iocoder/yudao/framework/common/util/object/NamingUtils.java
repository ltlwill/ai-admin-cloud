package cn.iocoder.yudao.framework.common.util.object;

/**
 * 驼峰命名与下划线命名转换工具类
 */
public class NamingUtils {
    
    /**
     * 将Java驼峰命名转换为MySQL下划线命名
     * 例如：userName -> user_name, firstName -> first_name, ID -> id
     * 
     * @param camelCaseName 驼峰命名的字段名
     * @return 转换后的下划线命名
     */
    public static String camelToUnderscore(String camelCaseName) {
        if (camelCaseName == null || camelCaseName.isEmpty()) {
            return camelCaseName;
        }
        
        StringBuilder result = new StringBuilder();
        char[] chars = camelCaseName.toCharArray();
        
        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            // 如果是大写字母
            if (Character.isUpperCase(c)) {
                // 不是第一个字符时添加下划线
                if (i > 0) {
                    result.append("_");
                }
                // 转换为小写并添加
                result.append(Character.toLowerCase(c));
            } else {
                result.append(c);
            }
        }
        
        return result.toString();
    }
    
    /**
     * 将MySQL下划线命名转换为Java驼峰命名
     * 例如：user_name -> userName, first_name -> firstName
     * 
     * @param underscoreName 下划线命名的字段名
     * @return 转换后的驼峰命名
     */
    public static String underscoreToCamel(String underscoreName) {
        if (underscoreName == null || underscoreName.isEmpty()) {
            return underscoreName;
        }
        
        StringBuilder result = new StringBuilder();
        String[] parts = underscoreName.split("_");
        
        for (int i = 0; i < parts.length; i++) {
            if (i == 0) {
                // 第一个单词全小写
                result.append(parts[i].toLowerCase());
            } else {
                // 后续单词首字母大写
                if (!parts[i].isEmpty()) {
                    result.append(Character.toUpperCase(parts[i].charAt(0)))
                           .append(parts[i].substring(1).toLowerCase());
                }
            }
        }
        
        return result.toString();
    }
    
    /**
     * 批量转换驼峰命名列表为下划线命名
     * 
     * @param camelCaseNames 驼峰命名列表
     * @return 下划线命名列表
     */
    public static java.util.List<String> batchCamelToUnderscore(java.util.List<String> camelCaseNames) {
        if (camelCaseNames == null) {
            return null;
        }
        
        java.util.List<String> result = new java.util.ArrayList<>();
        for (String name : camelCaseNames) {
            result.add(camelToUnderscore(name));
        }
        return result;
    }
}
