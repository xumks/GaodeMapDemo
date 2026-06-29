# GaodeMapDemo

`GaodeMapDemo` 是一个基于 Android 原生 Java 开发的高德地图示例应用，应用名称为“我的地图”。项目集成高德地图、定位、POI 搜索、路线规划和导航能力，并包含登录注册、个人中心和新闻列表等辅助功能，适合作为 Android 地图类应用学习或课程演示项目。

## 功能特性

- 用户登录与注册：使用 LitePal 在本地保存用户信息，支持登录、注册和退出登录。
- 地图展示与定位：基于高德地图 SDK 展示地图、当前位置、比例尺、定位蓝点和室内地图。
- POI 搜索：支持搜索餐饮、酒店、停车场等周边地点，并展示搜索结果列表和地点详情。
- 地址与坐标解析：使用高德地理编码和逆地理编码接口完成地址、经纬度转换。
- 路线规划：支持步行、骑行、驾车等出行方式的路径规划，并在地图上绘制路线。
- 导航跳转：可从地点详情或路线结果进入高德导航页面。
- 新闻模块：通过 Retrofit 请求聚合数据新闻接口，展示今日头条列表，并使用 WebView 查看新闻详情。
- 个人中心：展示当前登录用户信息，支持退出回到登录页。

## 技术栈

- 开发语言：Java
- 构建工具：Gradle
- Android Gradle Plugin：4.2.2
- compileSdk：32
- minSdk：23
- targetSdk：32
- UI 组件：AndroidX AppCompat、Material Components、ConstraintLayout、RecyclerView
- 地图能力：高德地图、定位、搜索、导航 SDK
- 网络请求：Retrofit、OkHttp、RxJava、Gson
- 本地存储：LitePal
- 图片加载：Glide
- 权限处理：EasyPermissions
- 视图绑定：ButterKnife、ViewBinding

## 项目结构

```text
GISDemo/
├── app/
│   ├── libs/                         # 高德 SDK、LitePal 等本地 jar/so 依赖
│   ├── release/                      # 已生成的 release APK 与构建元数据
│   ├── src/main/
│   │   ├── java/com/llw/mapdemo/
│   │   │   ├── adapter/              # RecyclerView 列表适配器
│   │   │   ├── app/                  # Application 初始化
│   │   │   ├── entity/               # 用户、新闻等实体类
│   │   │   ├── http/                 # Retrofit 网络请求封装
│   │   │   ├── overlay/              # 高德路线覆盖物绘制
│   │   │   ├── util/                 # 地图、用户、通用工具类
│   │   │   ├── LoginActivity.java    # 登录页
│   │   │   ├── MainActivity.java     # 地图主页
│   │   │   ├── RouteActivity.java    # 路线规划页
│   │   │   ├── SearchListActivity.java
│   │   │   ├── SearchDetailActivity.java
│   │   │   ├── NewsActivity.java
│   │   │   └── MineActivity.java
│   │   ├── res/                      # 布局、图片、颜色、样式等资源
│   │   └── AndroidManifest.xml       # 权限、Activity、Service 与高德 Key 配置
│   ├── build.gradle                  # app 模块构建配置
│   └── proguard-rules.pro
├── gradle/wrapper/                   # Gradle Wrapper
├── build.gradle                      # 根项目构建配置
├── settings.gradle                   # 项目名称与模块声明
└── gradlew.bat                       # Windows 构建脚本
```

## 运行环境

- Android Studio Arctic Fox 或兼容版本
- JDK 8
- Android SDK Platform 32
- 可联网的 Android 设备或模拟器
- 高德开放平台应用 Key
- 聚合数据新闻接口 Key，如需使用新闻模块

## 快速运行

1. 使用 Android Studio 打开项目根目录 `GISDemo`。
2. 等待 Gradle Sync 完成。
3. 在 `app/src/main/AndroidManifest.xml` 中配置高德地图 Key。
4. 如需使用新闻模块，在 `NetService.java` 中配置自己的聚合数据接口 Key。
5. 连接 Android 设备或启动模拟器。
6. 点击 Android Studio 的 Run 按钮运行 `app` 模块。

也可以在 Windows PowerShell 中执行命令构建调试包：

```powershell
.\gradlew.bat assembleDebug
```

构建完成后，APK 通常位于：

```text
app/build/outputs/apk/debug/
```

## 权限说明

应用需要以下权限以完成地图定位、搜索、导航、新闻加载和语音导航等功能：

- `INTERNET`
- `ACCESS_FINE_LOCATION`
- `ACCESS_COARSE_LOCATION`
- `ACCESS_NETWORK_STATE`
- `ACCESS_WIFI_STATE`
- `READ_PHONE_STATE`
- `READ_EXTERNAL_STORAGE`
- `WRITE_EXTERNAL_STORAGE`
- `RECORD_AUDIO`
- `WAKE_LOCK`

Android 6.0 及以上版本会通过 EasyPermissions 动态申请定位、存储、录音等权限。

## 配置说明

- 高德地图 Key：在 `AndroidManifest.xml` 的 `com.amap.api.v2.apikey` 中配置，请替换为自己的 Key。
- 新闻接口 Key：在 `NetService.java` 的新闻请求接口中配置，请替换为自己的聚合数据 Key。
- 签名配置：当前 `app/build.gradle` 中存在 debug 和 release 签名配置，实际项目建议改为本地环境变量或独立配置文件，避免提交真实签名信息。
- 本地属性：`local.properties` 与本机 SDK 路径有关，不建议提交到远程仓库。

## 核心页面

- `LoginActivity`：登录入口，校验本地 LitePal 用户数据。
- `RegisterActivity`：注册用户，保存账号、密码、手机号、姓名和地址。
- `MainActivity`：地图主页，负责定位、地图交互、POI 搜索、标记点、逆地理编码和导航入口。
- `RouteActivity`：路线规划页，支持步行、骑行、驾车模式，绘制路线并展示预计耗时和距离。
- `SearchListActivity`：展示 POI 搜索结果。
- `SearchDetailActivity`：展示 POI 详情并支持发起导航。
- `NewsActivity`：拉取并展示新闻列表。
- `NewsDetailActivity`：通过 WebView 展示新闻详情页面。
- `MineActivity`：个人中心与退出登录。

## 截图

当前仓库未提供独立的应用截图文件。可以运行项目后将截图保存到 `screenshots/` 目录，并在此处补充：

```markdown
![首页](screenshots/home.png)
![路线规划](screenshots/route.png)
![新闻列表](screenshots/news.png)
```

## 常见问题

- Gradle Sync 失败：确认 Android Gradle Plugin 4.2.2、Gradle Wrapper 和 JDK 8 环境兼容。
- 地图无法显示：检查高德 Key、应用包名、SHA1、网络权限和隐私合规初始化是否正确。
- 定位失败：确认设备开启定位服务，并授予定位权限。
- 新闻加载失败：确认聚合数据接口 Key 有效，设备网络可用。
- 本地 so 加载失败：确认 `app/libs/` 下对应 CPU 架构的 `.so` 文件完整。

## 说明

本项目主要用于 Android 地图能力学习和演示。若用于生产环境，请完善密钥管理、异常处理、隐私合规、权限降级、网络错误提示和接口安全策略。
