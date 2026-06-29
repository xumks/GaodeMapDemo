package com.llw.mapdemo;

import androidx.appcompat.app.AppCompatActivity;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import com.llw.mapdemo.adapter.NewsAdapter;
import com.llw.mapdemo.databinding.ActivityNewsBinding;
import com.llw.mapdemo.entity.NewsBeen;
import com.llw.mapdemo.entity.NewsRes;
import com.llw.mapdemo.http.BaseDataResponse;
import com.llw.mapdemo.http.NetService;
import com.llw.mapdemo.http.RetrofitNewsServiceManager;

import java.util.ArrayList;
import java.util.List;

public class NewsActivity extends AppCompatActivity {

    ActivityNewsBinding binding;

    private List<NewsBeen> newsBeens = new ArrayList<>();
    private NewsAdapter newsAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNewsBinding.inflate(getLayoutInflater());

        setContentView(binding.getRoot());

        binding.llTitle.tvTitle.setText("今日头条");
        binding.llTitle.ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        newsAdapter = new NewsAdapter(this, newsBeens, new NewsAdapter.OnItemClickListener() {
            @Override
            public void onItemClicked(int postion) {
                Intent intent = new Intent(NewsActivity.this,NewsDetailActivity.class);
                intent.putExtra("url",newsBeens.get(postion).getUrl());
                startActivity(intent);
            }
        });
        binding.rvNews.setAdapter(newsAdapter);


        getNews();

    }

    private void getNews() {
        RetrofitNewsServiceManager.getInstance()
                .create(NetService.class)
                .getNews()
                .enqueue(new Callback<BaseDataResponse<NewsRes>>() {
                    @Override
                    public void onResponse(Call<BaseDataResponse<NewsRes>> call, Response<BaseDataResponse<NewsRes>> response) {
                        Log.e("getNews", "onResponse----" + response.code() + "----" + response.message());
                        if (response.body().getError_code() == 0) {

                            newsBeens.addAll(response.body().getResult().getData());
                            newsAdapter.notifyDataSetChanged();

                        } else {
                            Log.e("getNews", "onFailure------1111");
                        }

                    }

                    @Override
                    public void onFailure(Call<BaseDataResponse<NewsRes>> call, Throwable t) {
                        Log.e("getRgetNewsecord", "onFailure");
                    }
                });
    }
}