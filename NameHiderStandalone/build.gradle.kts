plugins {
    java
    id("gg.essential.loom") version "0.10.0.+"
    id("dev.architectury.architectury-pack200") version "0.1.3"
}

group = "org.openb4.namehider"
version = "1.0.0"

java { toolchain.languageVersion.set(JavaLanguageVersion.of(8)) }

loom {
    forge {
        pack200Provider.set(dev.architectury.pack200.java.Pack200Adapter())
        mixinConfig("namehider.mixins.json")
    }
    mixin { defaultRefmapName.set("namehider.refmap.json") }
    runConfigs {
        "client" {
            isIdeConfigGenerated = true
            programArgs("--tweakClass", "org.spongepowered.asm.launch.MixinTweaker", "--mixin", "namehider.mixins.json")
        }
    }
}

repositories {
    mavenCentral()
    maven("https://repo.spongepowered.org/repository/maven-public/")
}

val embed: Configuration by configurations.creating
configurations.implementation.get().extendsFrom(embed)

dependencies {
    minecraft("com.mojang:minecraft:1.8.9")
    mappings("de.oceanlabs.mcp:mcp_stable:22-1.8.9")
    forge("net.minecraftforge:forge:1.8.9-11.15.1.2318-1.8.9")
    embed(files("libs/mixin-0.7.11-SNAPSHOT.jar"))
}

tasks.withType<JavaCompile> { options.encoding = "UTF-8" }

tasks.jar {
    from(embed.map { if (it.isDirectory) it else zipTree(it) }) {
        exclude("META-INF/*.SF", "META-INF/*.DSA", "META-INF/*.RSA", "META-INF/MANIFEST.MF", "LICENSE.txt")
        exclude("META-INF/services/javax.annotation.processing.Processor")
    }
    manifest.attributes(
        "TweakClass" to "org.spongepowered.asm.launch.MixinTweaker",
        "TweakOrder" to "0",
        "MixinConfigs" to "namehider.mixins.json",
        "FMLCorePluginContainsFMLMod" to "true",
        "ForceLoadAsMod" to "true"
    )
}

tasks.named<org.gradle.jvm.tasks.Jar>("remapJar") { archiveFileName.set("B4-NameHider-1.0.0.jar") }
