package com.llw.mapdemo.entity;

import java.io.Serializable;

public class NewsBeen implements Serializable {

   /**
    * uniquekey : 93f07c0194319a705be73920120b52b0
    * title : 60厘米深积雪中民警徒手刨出被困拖拉机
    * date : 2023-01-08 16:20:00
    * category : 头条
    * author_name : 每日看点快看
    * url : https://mini.eastday.com/mobile/230108162022868437752.html
    * thumbnail_pic_s : https://dfzximg02.dftoutiao.com/news/20230108/20230108162022_04a7e4a2b257b2767337ce15c23b96ce_1_mwpm_03201609.jpeg
    * is_content : 1
    */

   private String uniquekey;
   private String title;
   private String date;
   private String category;
   private String author_name;
   private String url;
   private String thumbnail_pic_s;
   private String is_content;

   public String getUniquekey() {
      return uniquekey;
   }

   public void setUniquekey(String uniquekey) {
      this.uniquekey = uniquekey;
   }

   public String getTitle() {
      return title;
   }

   public void setTitle(String title) {
      this.title = title;
   }

   public String getDate() {
      return date;
   }

   public void setDate(String date) {
      this.date = date;
   }

   public String getCategory() {
      return category;
   }

   public void setCategory(String category) {
      this.category = category;
   }

   public String getAuthor_name() {
      return author_name;
   }

   public void setAuthor_name(String author_name) {
      this.author_name = author_name;
   }

   public String getUrl() {
      return url;
   }

   public void setUrl(String url) {
      this.url = url;
   }

   public String getThumbnail_pic_s() {
      return thumbnail_pic_s;
   }

   public void setThumbnail_pic_s(String thumbnail_pic_s) {
      this.thumbnail_pic_s = thumbnail_pic_s;
   }

   public String getIs_content() {
      return is_content;
   }

   public void setIs_content(String is_content) {
      this.is_content = is_content;
   }
}
