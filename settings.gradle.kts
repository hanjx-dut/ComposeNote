rootProject.name = "ComposeNote"

pluginManagement {
  repositories {
    maven {
      setUrl("https://mirrors.cloud.tencent.com/nexus/repository/maven-public/")
      content { excludeGroupByRegex("com.github.*") }
    }

    google {
      content {
        includeGroupByRegex("com\\.android.*")
        includeGroupByRegex("com\\.google.*")
        includeGroupByRegex("androidx.*")
        includeGroupByRegex("android.*")
      }
    }
    gradlePluginPortal()
    mavenCentral()
  }
}

dependencyResolutionManagement {
  repositories {
    google {
      content {
        includeGroupByRegex("com\\.android.*")
        includeGroupByRegex("com\\.google.*")
        includeGroupByRegex("androidx.*")
        includeGroupByRegex("android.*")
      }
    }
    mavenCentral()
  }
}

include(":sharedUI")

include(":androidApp")

include(":desktopApp")
