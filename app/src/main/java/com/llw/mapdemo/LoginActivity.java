package com.llw.mapdemo;

import android.Manifest;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.llw.mapdemo.entity.Person;
import com.llw.mapdemo.util.UserUtils;

import org.litepal.LitePal;

import java.util.ArrayList;
import java.util.List;

import androidx.appcompat.app.AppCompatActivity;
import butterknife.ButterKnife;
import pub.devrel.easypermissions.AfterPermissionGranted;
import pub.devrel.easypermissions.EasyPermissions;

public class LoginActivity extends AppCompatActivity implements View.OnClickListener {
    private EditText et_user, et_password;
    private Button login, registe;
    private List<Person> list = new ArrayList<>();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);
        ButterKnife.bind(this);
        login = (Button) findViewById(R.id.denglu);
        registe = (Button) findViewById(R.id.zhuce);
        et_user = (EditText) findViewById(R.id.zhanghao);
        et_password = (EditText) findViewById(R.id.mima);
        login.setOnClickListener(this);
        registe.setOnClickListener(this);

        requestPermission();
    }

    @Override
    public void onClick(View v) {

        switch (v.getId()) {
            case R.id.zhuce:
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
                break;
            case R.id.denglu:
                String user = et_user.getText().toString();
                String password = et_password.getText().toString();

                list = LitePal.where("name=? and password = ?", user, password).find(Person.class);

                if (list.size() == 0) {
                    Toast.makeText(this, "登录失败", Toast.LENGTH_SHORT).show();
                    return;
                }

                Toast.makeText(this, "登录成功", Toast.LENGTH_SHORT).show();

                UserUtils.setUserName(user);

                Intent intent1 = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent1);

                finish();


                break;
            default:
                break;
        }
    }

    //请求权限码
    private static final int REQUEST_PERMISSIONS = 9527;

    /**
     * 动态请求权限
     */
    @AfterPermissionGranted(REQUEST_PERMISSIONS)
    private void requestPermission() {
        String[] permissions = {
                Manifest.permission.ACCESS_COARSE_LOCATION,
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.READ_PHONE_STATE,
                Manifest.permission.WRITE_EXTERNAL_STORAGE,
                Manifest.permission.RECORD_AUDIO
        };

        if (EasyPermissions.hasPermissions(this, permissions)) {
            //true 有权限 开始定位
            //showMsg("已获得权限，可以定位啦！");
        } else {
            //false 无权限
            EasyPermissions.requestPermissions(this, "需要权限", REQUEST_PERMISSIONS, permissions);
        }
    }
}
