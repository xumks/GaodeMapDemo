package com.llw.mapdemo;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch;
import com.llw.mapdemo.adapter.PoiAdapter;

import java.util.ArrayList;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

public class SearchListActivity extends AppCompatActivity implements PoiSearch.OnPoiSearchListener {

    @BindView(R.id.iv_back)
    ImageView ivBack;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    @BindView(R.id.btn_save)
    Button btnSave;
    @BindView(R.id.rv_results)
    RecyclerView rvResults;
    private PoiAdapter poiAdapter;

    //声明AMapLocationClient类对象
    public AMapLocationClient mLocationClient = null;
    //声明AMapLocationClientOption对象
    public AMapLocationClientOption mLocationOption = null;

    //POI查询对象
    private PoiSearch.Query query;
    //POI搜索对象
    private PoiSearch poiSearch;

    String key;
    String city;

    double currentLat;
    double currentLot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_list);
        ButterKnife.bind(this);

        tvTitle.setText("搜索结果");

        key = getIntent().getStringExtra("key");
        city = getIntent().getStringExtra("city");

        currentLat = getIntent().getDoubleExtra("currentLat", 0.00);
        currentLot = getIntent().getDoubleExtra("currentLot", 0.00);

        initView();
    }

    private void initView() {
        rvResults.setLayoutManager(new LinearLayoutManager(this));

        queryPOI(key);

    }

    @OnClick(R.id.iv_back)
    public void onViewClicked() {
        finish();
    }

    /**
     * 浮动按钮点击查询附近POI
     */
    public void queryPOI(String keyWord) {
        //构造query对象
        query = new PoiSearch.Query(keyWord, "", city);


        // 设置每页最多返回多少条poiitem
        query.setPageSize(20);
        //设置查询页码
        query.setPageNum(1);
        //构造 PoiSearch 对象
        try {
            poiSearch = new PoiSearch(this, query);

            poiSearch.setBound(new PoiSearch.SearchBound(new LatLonPoint(currentLat, currentLot), 5000));//设置周边搜索的中心点以及半径

        } catch (AMapException e) {
            e.printStackTrace();
        }
        //设置搜索回调监听
        poiSearch.setOnPoiSearchListener(this);
        //发起搜索附近POI异步请求
        poiSearch.searchPOIAsyn();
    }

    /**
     * POI搜索返回
     *
     * @param poiResult POI所有数据
     * @param i
     */
    @Override
    public void onPoiSearched(PoiResult poiResult, int i) {
        //解析result获取POI信息

        //获取POI组数列表
        ArrayList<PoiItem> poiItems = poiResult.getPois();

        poiAdapter = new PoiAdapter(this, poiItems, new PoiAdapter.OnClickListener() {
            @Override
            public void onItemClicked(int position) {
                Intent view = new Intent(SearchListActivity.this, SearchDetailActivity.class);

                view.putExtra("title", poiItems.get(position).getTitle());
                view.putExtra("address",
                        poiItems.get(position).getCityName() +
                                poiItems.get(position).getAdName() +
                                poiItems.get(position).getSnippet());
                view.putExtra("location", poiItems.get(position).getLatLonPoint().getLatitude() + "," + poiItems.get(position).getLatLonPoint().getLongitude());
                view.putExtra("distance", poiItems.get(position).getDistance()/1000 + "km");
                view.putExtra("phone", poiItems.get(position).getTel());

                startActivity(view);

            }
        });

        rvResults.setAdapter(poiAdapter);

    }

    /**
     * POI中的项目搜索返回
     *
     * @param poiItem 获取POI item
     * @param i
     */
    @Override
    public void onPoiItemSearched(PoiItem poiItem, int i) {

    }
}
