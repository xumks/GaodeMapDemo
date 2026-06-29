package com.llw.mapdemo.http;


import android.app.ProgressDialog;
import android.os.Environment;
import android.util.Base64;
import android.util.Log;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Random;
import java.util.Scanner;
import java.util.UUID;

/**
 * Created by Administrator on 2017/3/31.
 */

public class HttpHelper {
    public static String DownLoad(String fileurl) {

        String newfilename = UUID.randomUUID().toString();
        String ext = "";
        if (fileurl.contains(".")) {
            ext = fileurl.substring(fileurl.lastIndexOf('.') + 1);
        }
        newfilename = newfilename + "." + ext;
        InputStream is = null;
        FileOutputStream fos = null;
        try {
            //构建图片的url地址
            URL url = new URL(fileurl);
            //开启连接
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            //设置超时的时间，5000毫秒即5秒
            conn.setConnectTimeout(60000);
            //设置获取图片的方式为GET
            conn.setRequestMethod("GET");
            //响应码为200，则访问成功
            if (conn.getResponseCode() == 200) {
                //LogHelper.Log("开始下载远程图片：" + fileurl, true);
                //获取连接的输入流，这个输入流就是图片的输入流
                is = conn.getInputStream();
                //构建一个file对象用于存储图片
                File dir = new File(Environment.getExternalStorageDirectory() + "/cloud_wechat_temp/");
                if (!dir.exists()) {
                    dir.mkdir();
                }
                File file = new File(dir.getPath(), newfilename);
                fos = new FileOutputStream(file);
                int len = 0;
                byte[] buffer = new byte[1024];
                //将输入流写入到我们定义好的文件中
                while ((len = is.read(buffer)) != -1) {
                    fos.write(buffer, 0, len);
                }
                //将缓冲刷入文件
                fos.flush();
                //告诉handler，图片已经下载成功
                return file.getAbsolutePath();
            }
        } catch (Exception e) {
            //告诉handler，图片已经下载失败

            e.printStackTrace();
        } finally {
            //在最后，将各种流关闭
            try {
                if (is != null) {
                    is.close();
                }
                if (fos != null) {
                    fos.close();
                }
            } catch (Exception e) {

                e.printStackTrace();
            }
        }
        return "";
    }


    public static String DownLoad2(String fileurl) {

        String newfilename = UUID.randomUUID().toString();
        String ext = "";
        if (fileurl.contains(".")) {
            ext = fileurl.substring(fileurl.lastIndexOf('.') + 1);
        }
        newfilename = newfilename + "." + ext;
        InputStream is = null;
        FileOutputStream fos = null;
        try {
            //构建图片的url地址
            URL url = new URL(fileurl);
            //开启连接
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            //设置超时的时间，5000毫秒即5秒
            conn.setConnectTimeout(60000);
            //设置获取图片的方式为GET
            conn.setRequestMethod("GET");
            //响应码为200，则访问成功
            if (conn.getResponseCode() == 200) {
                //LogHelper.Log("开始下载远程图片：" + fileurl, true);
                //获取连接的输入流，这个输入流就是图片的输入流
                is = conn.getInputStream();
                //构建一个file对象用于存储图片
                File dir = new File(Environment.getExternalStorageDirectory() + "/");

                File file = new File(dir.getPath(), newfilename);
                fos = new FileOutputStream(file);
                int len = 0;
                byte[] buffer = new byte[1024];
                //将输入流写入到我们定义好的文件中
                while ((len = is.read(buffer)) != -1) {
                    fos.write(buffer, 0, len);
                }
                //将缓冲刷入文件
                fos.flush();
                //告诉handler，图片已经下载成功
                return file.getAbsolutePath();
            }
        } catch (Exception e) {
            //告诉handler，图片已经下载失败

            e.printStackTrace();
        } finally {
            //在最后，将各种流关闭
            try {
                if (is != null) {
                    is.close();
                }
                if (fos != null) {
                    fos.close();
                }
            } catch (Exception e) {

                e.printStackTrace();
            }
        }
        return "";
    }


    public static String Get(String url) {
        String resultData = "";
        try {
            //LogHelper.Log("访问网址：" + url, false);
            URL uri = new URL(url);
            //2;url.openconnection
            HttpURLConnection conn = (HttpURLConnection) uri.openConnection();
            //3
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(120 * 1000);
            //4
            int code = conn.getResponseCode();
            if (code == 200) {
                InputStream inputStream = conn.getInputStream();
                Scanner scanner = new Scanner(inputStream, "UTF-8");
                resultData = scanner.useDelimiter("\\A").next();
                Log.d("hahahahahahahaha", "200");

            }
        } catch (Exception error) {
            //Log.d("hahahahahahahaha", error.getMessage());
            System.out.print("hahahahahahahaha:" + error.getMessage());//输出name
            return error.getMessage();
        }
        Log.d("hahahahahahahaha", "444");
        return resultData;
    }









    public static String Posttext(String url, String postdata) {

        HttpURLConnection urlConnection = null;
        FileInputStream fileInput = null;
        DataOutputStream requestStream = null;

        try {
            // open connection
            URL uri = new URL(url);
            urlConnection = (HttpURLConnection) uri.openConnection();
            // create random boundary
            Random random = new Random();
            byte[] randomBytes = new byte[16];
            random.nextBytes(randomBytes);
            /* for POST request */
            urlConnection.setDoOutput(true);
            urlConnection.setDoInput(true);
            urlConnection.setUseCaches(false);
            urlConnection.setRequestMethod("POST");
            // 构建Entity form
            urlConnection.setRequestProperty("Connection", "Keep-Alive");
            urlConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded" );
            urlConnection.setRequestProperty("Cache-Control", "no-cache");

            OutputStream outputStream = urlConnection.getOutputStream();
            PrintStream printStream = new PrintStream(outputStream);
            //例如这样写入参数
            printStream.print(postdata); //向服务器提交数据

            int statusCode = urlConnection.getResponseCode();
            if (statusCode == 200) {
                InputStream is = urlConnection.getInputStream();

                BufferedReader reader = new BufferedReader(new InputStreamReader(is));
                StringBuilder sb = new StringBuilder();

                String line = "";
                try {
                    while ((line = reader.readLine()) != null) {
                        sb.append(line + "\n");
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                } finally {
                    try {
                        is.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                return sb.toString();

            } else {
                return "服务器错误：" + statusCode;
            }
        } catch (Exception e) {
            //LogHelper.Log(e.toString(), true);

        } finally {
            try {
                if (fileInput != null) {
                    fileInput.close();
                }
                if (requestStream != null) {
                    requestStream.close();
                }

            } catch (Exception e) {
               // LogHelper.Log(e.toString(), true);
            }

        }

        return null;

    }





    public static String Post(String url, String filename) {

       // LogHelper.Log("上传文件[" + filename + "]到：" + url, true);
        HttpURLConnection urlConnection = null;
        FileInputStream fileInput = null;
        DataOutputStream requestStream = null;

        try {
            // open connection
            URL uri = new URL(url);
            urlConnection = (HttpURLConnection) uri.openConnection();
            // create random boundary
            Random random = new Random();
            byte[] randomBytes = new byte[16];
            random.nextBytes(randomBytes);
            String boundary = Base64.encodeToString(randomBytes, Base64.NO_WRAP);
            /* for POST request */
            urlConnection.setDoOutput(true);
            urlConnection.setDoInput(true);
            urlConnection.setUseCaches(false);
            urlConnection.setRequestMethod("POST");

            // 构建Entity form
            urlConnection.setRequestProperty("Connection", "Keep-Alive");
            urlConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=----" + boundary);
            urlConnection.setRequestProperty("Cache-Control", "no-cache");

            fileInput = new FileInputStream(filename);
            requestStream = new DataOutputStream(urlConnection.getOutputStream());


            int bytesRead;
            byte[] buffer = new byte[8192];

            while ((bytesRead = fileInput.read(buffer)) != -1) {
                requestStream.write(buffer, 0, bytesRead);
            }
            requestStream.flush();

            int statusCode = urlConnection.getResponseCode();
            if (statusCode == 200) {
                InputStream is = urlConnection.getInputStream();

                BufferedReader reader = new BufferedReader(new InputStreamReader(is));
                StringBuilder sb = new StringBuilder();

                String line = "";
                try {
                    while ((line = reader.readLine()) != null) {
                        sb.append(line + "\n");
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                } finally {
                    try {
                        is.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                return sb.toString();

            } else {
                return "服务器错误：" + statusCode;
            }
        } catch (Exception e) {
           // LogHelper.Log(e.toString(), true);

        } finally {
            try {
                if (fileInput != null) {
                    fileInput.close();
                }
                if (requestStream != null) {
                    requestStream.close();
                }

            } catch (Exception e) {
              //  LogHelper.Log(e.toString(), true);
            }

        }

        return null;

    }

    public static File DownLoadFile(String path, ProgressDialog pd) throws Exception {

        pd.setProgressNumberFormat("%1d kb/%2d kb");
        //如果相等的话表示当前的sdcard挂载在手机上并且是可用的
        if (Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) {
            URL url = new URL(path);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestProperty("Accept-Encoding", "identity");
            conn.setConnectTimeout(5000);

            //获取到文件的大小
            pd.setMax(conn.getContentLength() / 1024);
            InputStream is = conn.getInputStream();
            File file = new File(Environment.getExternalStorageDirectory().getPath() + "/cloud_wechat", "update.apk");
            FileOutputStream fos = new FileOutputStream(file);
            BufferedInputStream bis = new BufferedInputStream(is);
            byte[] buffer = new byte[1024];
            int len;
            int total = 0;
            while ((len = bis.read(buffer)) != -1) {

                fos.write(buffer, 0, len);
                total += len;
                //获取当前下载量
                pd.setProgress(total / 1024);
            }
            fos.close();
            bis.close();
            is.close();
            return file;
        } else {
            return null;
        }
    }


}
