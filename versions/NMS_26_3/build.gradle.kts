plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.paperweightUserdev)
}

dependencies {
    paperweight.paperDevBundle("26.3.build.+")
    compileOnly(project(":shared"))
}