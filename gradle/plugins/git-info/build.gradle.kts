plugins {
    `java-gradle-plugin`
    `kotlin-dsl`
}

gradlePlugin {
    plugins {
        create("git-info") {
            id = "convention.git-info"
            implementationClass = "dev.tonycode.composed.infra.plugin.gitinfo.GitInfoConventionPlugin"
        }
    }
}
