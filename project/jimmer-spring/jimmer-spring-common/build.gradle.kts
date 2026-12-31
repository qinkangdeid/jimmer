plugins {
    `kotlin-publish-convention`
    alias(libs.plugins.buildconfig)
}

dependencies {
    api(projects.jimmerSql)
    api(projects.jimmerSqlKotlin)
    api(projects.jimmerClient)

    compileOnly(libs.spring.boot.starter.jdbc)
    compileOnly(libs.spring.data.commons)
    compileOnly(libs.spring.boot.starter.web)
    compileOnly(libs.spring.data.redis)
    compileOnly(libs.caffeine)
    compileOnly(libs.spring.graphql)
    compileOnly(libs.springdoc.openapi.common)

    annotationProcessor(libs.spring.boot.configurationProcessor)
}

buildConfig {
    packageName("org.babyfish.jimmer.spring.cfg")
    className("SwaggerUiVersion")
    useJavaOutput()
    buildConfigField("String", "DEFAULT_VALUE", "\"${libs.versions.swaggerUi.get()}\"")
}
