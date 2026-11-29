# AndroidTemplate

从现有 Android 工程抽取的**空白项目底座**：只保留 Gradle 构建配置、Material 主题与设计令牌，剔除全部业务代码、业务页面及架构骨架。页面架构（Navigation、BottomNav、MVVM、Room 等）由使用方重新设计。

## 技术栈

| 项 | 值 |
| --- | --- |
| AGP | 8.2.2 |
| Gradle Wrapper | 8.7（腾讯云镜像，避免下载超时） |
| JDK | 17 |
| compileSdk / targetSdk | 34 |
| minSdk | 21 |
| namespace / applicationId | `com.template.app` |
| 主题 | Material 3 DayNight（浅色/暗色） |
| ViewBinding | 已开启 |

> 当前**不含**任何架构依赖（Navigation / Lifecycle / Room / RecyclerView 等），按需在 `app/build.gradle` 添加。

## 目录结构

```text
app/src/main/
├── AndroidManifest.xml              # 仅声明 MainActivity
├── java/com/template/app/
│   └── MainActivity.java            # 空白入口容器，仅 setContentView
└── res/
    ├── layout/activity_main.xml     # 空白根布局 + 占位提示
    ├── drawable/                    # 通用图标 + launcher
    ├── mipmap-anydpi-v26/           # launcher
    ├── values/
    │   ├── colors.xml               # Material 3 色板 + 语义色令牌
    │   ├── dimens.xml               # 间距/排版/圆角/描边/动效令牌
    │   ├── strings.xml              # app_name + 占位提示
    │   └── styles.xml               # 主题 + shape/text/card/input 样式
    └── values-night/
        ├── colors.xml               # 暗色色板
        └── styles.xml               # 暗色主题
```

## 使用方式

1. 复制本目录到新项目位置；
2. 全局替换包名 `com.template.app` 与 `applicationId`；
3. 删除 `res/values/strings.xml` 中的 `template_hint` 占位提示；
4. 按业务架构在 `app/build.gradle` 添加所需依赖，在 `MainActivity` / 布局中搭建页面结构。

## 未包含内容

* 游戏大厅、战绩等一切内容页面及其代码/资源/数据层；
* Navigation / BottomNav / MVVM / Room / RecyclerView 等架构骨架与依赖；
* 业务字符串、业务色板、业务图标；
* 构建产物（`build/`、`local.properties`、APK）；
* 本地环境配置（`.gradle/`、`.idea/`）与 Git 元数据。
