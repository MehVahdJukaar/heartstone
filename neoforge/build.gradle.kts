plugins {
    id("com.possible-triangle.neoforge")
}

neoforge {
    dependOn(project(":common"))
    accessWidener(project(":common"))
}

val moonlight_version: String by extra

dependencies {
    modImplementation("net.mehvahdjukaar:moonlight-neoforge:${moonlight_version}")
    accessTransformers("net.mehvahdjukaar:moonlight-neoforge:${moonlight_version}")

    // Mirror of common deps
    modCompileOnly("top.theillusivec4.curios:curios-neoforge:9.2.2+1.21.1:api")
}

sourceSets.named("main") {
    resources.srcDir("src/generated/resources")
}
