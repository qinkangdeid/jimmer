plugins {
    `kotlin-publish-convention`
    `ksp-convention`
}

dependencies {
    api(projects.jimmerSpring.jimmerSpringCommon)
    api(projects.jimmerJsonJackson2)
    api(libs.spring.boot.starter.jdbc)
    api(libs.spring.data.commons)

    compileOnly(libs.jackson2.databind)
    compileOnly(libs.spring.boot.starter.web)
    compileOnly(libs.javax.validation.api)

    testAnnotationProcessor(projects.jimmerApt)
    testAnnotationProcessor(libs.lombok)

    kspTest(projects.jimmerKsp)

    testImplementation(libs.spring.boot.starter.test)
    testImplementation(libs.spring.boot.starter.validation)
    testImplementation(libs.spring.boot.starter.web)
    testImplementation(libs.javax.validation.api)
    testImplementation(libs.h2)
    testRuntimeOnly(libs.antlrRuntime)
    testRuntimeOnly(projects.jimmerClientSwagger)
    testRuntimeOnly(projects.jimmerClientScalar)
    testImplementation(projects.jimmerJsonGson)
    testImplementation(projects.jimmerJsonFastjson2)
    testImplementation(projects.jimmerJsonJackson2)
}

val sharedTestDir = project.projectDir.parentFile.resolve("src/test")

sourceSets {
    test {
        java.srcDir(sharedTestDir.resolve("java"))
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
