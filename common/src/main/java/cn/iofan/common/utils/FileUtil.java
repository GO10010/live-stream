package cn.iofan.common.utils;


import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.util.StringUtils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.file.Paths;
import java.util.*;

/**
 * 文件工具类
 */
public class FileUtil {

    public static void main(String[] args) {


    }

    /**
     * 获得源文件的扩展名（不带.）
     * @param filePath
     * @return
     */
    public static String getExt(String filePath){
        int index=filePath.lastIndexOf(".");

        if(index==-1){
            return "";
        }else{
            return filePath.substring(index+1);
        }
    }

    /**
     * 获得源文件的扩展名（带.）
     * @param filePath
     * @return
     */
    public static String getExtWithPoint(String filePath){
        int index=filePath.lastIndexOf(".");

        if(index==-1){
            return "";
        }else{
            return filePath.substring(index);
        }
    }

    /**
     * 下载文件
     * @param filename
     * @param path
     * @return
     */
    public static void downloadLocalFile(String filename,String path, HttpServletResponse response){
        try {
            HttpHeaders headers = new HttpHeaders();
            File file = new File(path);
            filename=(StringUtils.isEmpty(filename)?file.getName():filename);
            filename= URLDecoder.decode(filename, "UTF-8");
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            headers.setContentDispositionFormData("attachment", filename);
            if(file.exists()) {
                InputStream fis = new BufferedInputStream(new FileInputStream(file));   //用BufferedInputStream读取文件
                response.reset();
                response.setContentType("application/x-download");
                response.addHeader("Content-Disposition","attachment;filename="+ new String(filename.getBytes(),"iso-8859-1"));
                response.addHeader("Content-Length", "" + file.length());
                OutputStream os = new BufferedOutputStream(response.getOutputStream());
                response.setContentType("application/octet-stream");
                byte[] buffer = new byte[1024];
                int i = -1;
                while ((i = fis.read(buffer)) != -1) {   //不能一次性读完，大文件会内存溢出（不能直接fis.read(buffer);）
                    os.write(buffer, 0, i);
                }
                fis.close();
                os.flush();
                os.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
