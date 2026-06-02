/*
Старая версия для обычного спринга
plugins {

    id("java")
    id("war")
}

group = "ru.vagapov.spring"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

dependencies {
    implementation("org.springframework:spring-webmvc:5.3.14")
    implementation("org.springframework:spring-orm:5.3.14")
    implementation("org.hibernate:hibernate-core:5.6.3.Final")
    implementation("org.hibernate:hibernate-entitymanager:5.6.3.Final")
    implementation("org.postgresql:postgresql:42.3.1")
    implementation("org.thymeleaf:thymeleaf-spring5:3.0.14.RELEASE")

    compileOnly("javax.servlet:javax.servlet-api:4.0.1")

    testImplementation("org.springframework:spring-test:5.3.14")
    testImplementation(platform("org.junit:junit-bom:5.11.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}
*/

plugins {
    id("java")
    id("org.springframework.boot") version "2.7.18"
    id("io.spring.dependency-management") version "1.1.5"
}

group = "ru.vagapov.spring"
version = "1.0-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_17
}

repositories {
    mavenCentral()
}

dependencies {

    implementation("org.springframework.boot:spring-boot-starter-web")

    implementation("org.springframework.boot:spring-boot-starter-thymeleaf")

    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    implementation("org.springframework.boot:spring-boot-starter-security")

    runtimeOnly("org.postgresql:postgresql")

    testImplementation("org.springframework.boot:spring-boot-starter-test")

    compileOnly("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")
}

tasks.test {
    useJUnitPlatform()
}