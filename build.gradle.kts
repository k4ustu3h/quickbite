import com.diffplug.gradle.spotless.SpotlessExtension

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.spotless) apply false
}

val ktlintVersion = libs.ktlint.get().version
val composeRulesArtifact = libs.composeRules.get().toString()

allprojects {
    apply(plugin = "com.diffplug.spotless")
    extensions.configure<SpotlessExtension> {
        json {
            target("src/main/assets/menu.json")
            gson().indentWithSpaces(2)
        }
        kotlin {
            target("src/**/*.kt")
            ktlint(ktlintVersion)
                .customRuleSets(listOf(composeRulesArtifact))
                .editorConfigOverride(
                    mapOf(
                        "ktlint_function_naming_ignore_when_annotated_with" to "Composable",
                        "ktlint_compose_compositionlocal-allowlist" to "disabled",
                        "ktlint_compose_lambda-param-event-trailing" to "disabled",
                        "ktlint_compose_content-slot-reused" to "disabled",
                    ),
                )
        }
        kotlinGradle {
            target("*.gradle.kts")
            ktlint(ktlintVersion)
        }
    }
}
