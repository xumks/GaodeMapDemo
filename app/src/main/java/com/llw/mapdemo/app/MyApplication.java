package com.llw.mapdemo.app;

import android.app.Application;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

import com.amap.api.location.AMapLocationClient;

import org.litepal.LitePal;

public class MyApplication extends Application {

    private static MyApplication mInstance;
    private static SharedPreferences mSharedPreference;

    @Override
    public void onCreate() {
        super.onCreate();

        mInstance = this;

        AMapLocationClient.updatePrivacyShow(this, true, true);
        AMapLocationClient.updatePrivacyAgree(this, true);

        LitePal.initialize(this);
    }

    public static MyApplication getApplication() {
        return mInstance;
    }

    public static SharedPreferences getmSharedPreference() {
        if (mSharedPreference == null) {
            mSharedPreference = PreferenceManager
                    .getDefaultSharedPreferences(mInstance);
        }
        return mSharedPreference;
    }

}
