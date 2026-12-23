plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.paperweightUserdev)
}

dependencies {
    paperweight.paperDevBundle("26.4.1.build.+")
    compileOnly(project(":shared"))
}