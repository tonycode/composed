package dev.tonycode.composed.infra.plugin.gitinfo

import org.gradle.api.file.DirectoryProperty
import org.gradle.api.provider.ListProperty
import org.gradle.api.provider.Property
import org.gradle.api.provider.ValueSource
import org.gradle.api.provider.ValueSourceParameters
import org.gradle.process.ExecOperations
import java.io.ByteArrayOutputStream
import javax.inject.Inject

/**
 * Runs `git <args>` and returns its trimmed output.
 * Returns [Params.fallback] if git is not installed, [Params.workingDir] is not a git repo, or the output is empty.
 *
 * Unlike `providers.exec`, a missing git binary does not fail the build.
 */
abstract class GitValueSource : ValueSource<String, GitValueSource.Params> {
    interface Params : ValueSourceParameters {
        val args: ListProperty<String>
        val workingDir: DirectoryProperty
        val fallback: Property<String>
    }

    @get:Inject
    abstract val execOperations: ExecOperations

    override fun obtain(): String {
        val fallback = parameters.fallback.get()
        val stdout = ByteArrayOutputStream()
        return try {
            val result =
                execOperations.exec {
                    commandLine(listOf("git") + parameters.args.get())
                    workingDir = parameters.workingDir.get().asFile
                    standardOutput = stdout
                    errorOutput = ByteArrayOutputStream()
                    isIgnoreExitValue = true
                }
            if (result.exitValue == 0) {
                stdout.toString(Charsets.UTF_8).trim().ifEmpty { fallback }
            } else {
                fallback
            }
        } catch (_: Exception) {
            // git is not installed or cannot be started
            fallback
        }
    }
}
