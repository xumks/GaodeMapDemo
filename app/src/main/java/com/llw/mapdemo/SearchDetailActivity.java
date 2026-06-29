package com.llw.mapdemo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Poi;
import com.amap.api.navi.AmapNaviPage;
import com.amap.api.navi.AmapNaviParams;
import com.amap.api.navi.AmapNaviType;

import androidx.appcompat.app.AppCompatActivity;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

public class SearchDetailActivity extends AppCompatActivity {

    @BindView(R.id.iv_back)
    ImageView ivBack;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    @BindView(R.id.btn_save)
    Button btnSave;
    @BindView(R.id.tv_name)
    TextView tvName;
    @BindView(R.id.tv_address)
    TextView tvAddress;
    @BindView(R.id.tv_location)
    TextView tvLocation;
    @BindView(R.id.tv_distance)
    TextView tvDistance;
    @BindView(R.id.btn_go)
    Button btnGo;
    @BindView(R.id.tv_phone)
    TextView tvPhone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_detail);
        ButterKnife.bind(this);
//        view.putExtra("title", poiItems.get(position).getTitle());
//        view.putExtra("address",
//                poiItems.get(position).getCityName() +
//                        poiItems.get(position).getAdName() +
//                        poiItems.get(position).getSnippet());
//        view.putExtra("location", poiItems.get(position).getLatLonPoint().getLatitude() + "," + poiItems.get(position).getLatLonPoint().getLongitude());
//        view.putExtra("distance", poiItems.get(position).getDistance() + "km");

        tvTitle.setText("详情");

        tvName.setText(getIntent().getStringExtra("title"));
        tvAddress.setText(getIntent().getStringExtra("address"));
        tvLocation.setText(getIntent().getStringExtra("location"));
        tvDistance.setText(getIntent().getStringExtra("distance"));
        tvPhone.setText(getIntent().getStringExtra("phone"));

    }

    @OnClick({R.id.iv_back, R.id.btn_go})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.iv_back:
                finish();
                break;
            case R.id.btn_go:

                AmapNaviPage.getInstance().showRouteActivity(getApplicationContext(), new AmapNaviParams(null, null, new Poi(tvName.getText().toString(), new LatLng(Double.parseDouble(tvLocation.getText().toString().split(",")[0]), Double.parseDouble(tvLocation.getText().toString().split(",")[1])), ""), AmapNaviType.DRIVER), null);

                break;
        }
    }
}
