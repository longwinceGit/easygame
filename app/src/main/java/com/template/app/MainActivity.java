package com.template.app;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * 应用唯一入口 Activity。
 * <p>
 * 本项目为空白模板：页面架构（Navigation / BottomNav / 单 Activity 多 Fragment 等）
 * 由使用方自行设计，此处仅提供最小可运行的容器。
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
}
