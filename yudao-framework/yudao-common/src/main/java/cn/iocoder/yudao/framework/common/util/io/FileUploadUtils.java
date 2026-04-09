/**
 * @author TianLong Liu
 * @date 2025-08-04 15:52:02
 * @description
 */

package cn.iocoder.yudao.framework.common.util.io;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * @author TianLong Liu
 * @date 2025-08-04 15:52:02
 */
public final class FileUploadUtils {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

    public static File storeFile(MultipartFile file, String absPath){
        File absFile = new File(absPath);
        try {
            if(!absFile.getParentFile().exists()){
                absFile.getParentFile().mkdirs();
            }
            file.transferTo(absFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return absFile;
    }

    public static String buildUrl(String baseUrl,String urlCtxPath,String fileName) {
        return (baseUrl + urlCtxPath + "/" + fileName).replaceAll("\\\\","/");
    }

    public static String buildAbsolutePath(String baseDir,String moduleName,String fileName){
        return baseDir + File.separator +  buildRelativePath(moduleName,fileName);
    }

    public static String buildRelativePath(String moduleName,String fileName){
        String dirName = LocalDate.now().format(DATE_FORMATTER);
        return moduleName + File.separator + dirName + File.separator + fileName;
    }

    public static String generateStorageFileName(String fileExt){
        return IdUtil.fastSimpleUUID() + "_" + System.nanoTime() + "." + fileExt;
    }

    public static String getFileExt(String fileName){
        if(StringUtils.isBlank(fileName)){
            throw new IllegalArgumentException("fileName is null");
        }
        return fileName.substring(fileName.lastIndexOf(".") + 1);
    }

    public static String removeSuffixIfExists(String path, String... suffix){
        for (String s : suffix) {
            if (path.endsWith(s)) {
                path = path.substring(0, path.length() - s.length());
            }
        }
        return path;
    }

    public static void deleteFile(String absPath){
        FileUtil.del(absPath);
    }
}
