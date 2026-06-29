package com.llw.mapdemo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.llw.mapdemo.entity.Person;

import org.litepal.tablemanager.Connector;

import androidx.appcompat.app.AppCompatActivity;
import butterknife.BindView;
import butterknife.ButterKnife;

public class RegisterActivity extends AppCompatActivity {
    @BindView(R.id.tv_title)
    TextView tvTitle;
    @BindView(R.id.et_phone)
    EditText etPhone;
    @BindView(R.id.et_real_name)
    EditText etRealName;
    @BindView(R.id.et_address)
    EditText etAddress;
    private EditText account, password;
    private Button save,btn_clear;
    private String username, userpassword;
    private ImageView ivBack;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        ButterKnife.bind(this);

        tvTitle.setText("注册");

        account = (EditText) findViewById(R.id.account);
        password = (EditText) findViewById(R.id.password);
        save = (Button) findViewById(R.id.save);
        btn_clear = (Button) findViewById(R.id.btn_clear);
        ivBack = (ImageView) findViewById(R.id.iv_back);
        Connector.getDatabase();
        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Person person = new Person();
                person.setName(account.getText().toString());
                person.setPassword(password.getText().toString());
                person.setAddress(etAddress.getText().toString());
                person.setPhone(etPhone.getText().toString());
                person.setRealName(etRealName.getText().toString());

                if (person.save()) {
                    Toast.makeText(RegisterActivity.this, "注册成功！", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(RegisterActivity.this, "注册失败，用户名已存在", Toast.LENGTH_LONG).show();
                }

            }
        });
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        btn_clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etAddress.setText("");
                etPhone.setText("");
                etRealName.setText("");
                account.setText("");
                password.setText("");

            }
        });

    }
}


