pluginManagement {
    repositories {
        // Android / Kotlin 插件走阿里云镜像
        maven {
            setUrl("https://maven.aliyun.com/repository/google")
            metadataSources { mavenPom(); artifact() }
        }
        maven {
            setUrl("https://maven.aliyun.com/repository/public")
            metadataSources { mavenPom(); artifact() }
        }
        google()
        mavenCentral()
        // gradlePluginPortal 不用镜像 — 阿里云的 gradle-plugin 镜像不全
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    @Suppress("UnstableApiUsage")
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)
    @Suppress("UnstableApiUsage")
    repositories {
        // 腾讯云镜像 (只用一个镜像，减少重复查询)
        maven {
            setUrl("https://mirrors.cloud.tencent.com/nexus/repository/maven-public/")
            metadataSources { mavenPom(); artifact() }
        }
        // JCenter (via Aliyun, 含 Xposed API)
        maven {
            setUrl("https://maven.aliyun.com/repository/jcenter")
            metadataSources { mavenPom(); artifact() }
        }
        // Xposed API (备用)
        maven { setUrl("https://api.xposed.info/repository/") }
        maven { url = uri("https://jitpack.io") }
        google()
        mavenCentral()
    }
}

rootProject.name = "XtcFreedom"
include(":app")
include(":uilib")
include(":moment-plus")
