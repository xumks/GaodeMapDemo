package com.llw.mapdemo.entity;

import java.util.List;

public class NewsRes {
   private int stata;
   private List<NewsBeen> data;

   public int getStata() {
      return stata;
   }

   public void setStata(int stata) {
      this.stata = stata;
   }

   public List<NewsBeen> getData() {
      return data;
   }

   public void setData(List<NewsBeen> data) {
      this.data = data;
   }
}
