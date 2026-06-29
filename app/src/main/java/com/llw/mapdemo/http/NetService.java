package com.llw.mapdemo.http;

import com.llw.mapdemo.entity.NewsRes;

import retrofit2.Call;
import retrofit2.http.GET;

public interface NetService {

    @GET("toutiao/index?key=YOUR_JUHE_NEWS_API_KEY")
    Call<BaseDataResponse<NewsRes>> getNews();

}
