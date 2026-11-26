package dev.tonycode.composed.infra.plugin.gitinfo

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.provider.Provider

private const val UNKNOWN = "unknown"
private const val DETACHED = "detached"

class GitInfoConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        val extension = target.extensions.create("gitInfo", GitInfoExtension::class.java)

        extension.branchName.set(
            // prints the literal "HEAD" on detached HEAD
            git(target, UNKNOWN, "rev-parse", "--abbrev-ref", "HEAD").map { if (it == "HEAD") DETACHED else it },
        )
        extension.commitId.set(git(target, UNKNOWN, "rev-parse", "--short", "HEAD"))
    }

    private fun git(
        project: Project,
        fallback: String,
        vararg args: String,
    ): Provider<String> =
        project.providers.of(GitValueSource::class.java) {
            parameters.args.set(args.toList())
            parameters.workingDir.set(project.rootProject.layout.projectDirectory)
            parameters.fallback.set(fallback)
        }
}
