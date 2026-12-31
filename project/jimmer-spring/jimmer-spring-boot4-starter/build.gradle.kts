plugins {
    `kotlin-publish-convention`
    `ksp-convention`
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

dependencies {
    api(projects.jimmerSpring.jimmerSpringCommon)
    api(projects.jimmerJsonJackson3)
    api(libs.spring.boot4.starter.jdbc)
    api(libs.spring.data4.commons)

    compileOnly(libs.spring.boot4.starter.webmvc)
    compileOnly(libs.spring.boot4.starter.jackson)
    compileOnly(libs.jakarta.validation.api)

    testAnnotationProcessor(projects.jimmerApt)
    testAnnotationProcessor(libs.lombok)

    kspTest(projects.jimmerKsp)

    testImplementation(platform(libs.spring.boot4.dependencies))
    testImplementation(libs.spring.boot.starter.test.bom)
    testImplementation(libs.spring.boot.starter.webmvc.bom)
    testImplementation(libs.spring.boot.starter.webmvc.test.bom)
    testImplementation(libs.spring.boot.starter.jackson.bom)
    testImplementation(libs.spring.boot.starter.validation.bom)
    testImplementation(libs.h2)
    testRuntimeOnly(libs.antlrRuntime)
    testRuntimeOnly(projects.jimmerClientSwagger)
    testRuntimeOnly(projects.jimmerClientScalar)
    testImplementation(projects.jimmerJsonGson)
    testImplementation(projects.jimmerJsonFastjson2)
    testImplementation(projects.jimmerJsonJackson3)
}

val sharedTestDir = project.projectDir.parentFile.resolve("src/test")

sourceSets {
    test {
        java.srcDir(sharedTestDir.resolve("java"))
        java.srcDir(sharedTestDir.resolve("jakarta/java"))
        resources.srcDir(sharedTestDir.resolve("resources"))
    }
}

kotlin {
    sourceSets.test {
        kotlin.srcDir(sharedTestDir.resolve("kotlin"))
        kotlin.srcDir("build/generated/ksp/test/kotlin")
    }
}

ksp {
    arg("jimmer.source.excludes", "org.babyfish.jimmer.spring.java")
}
