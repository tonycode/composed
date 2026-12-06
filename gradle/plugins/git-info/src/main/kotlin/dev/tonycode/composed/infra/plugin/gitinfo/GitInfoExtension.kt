package dev.tonycode.composed.infra.plugin.gitinfo

import org.gradle.api.provider.Property

/**
 * Git state of the root project, safe for the configuration cache.
 */
abstract class GitInfoExtension {
    /** Current branch name, "detached" on detached HEAD, "unknown" if there is no git info. */
    abstract val branchName: Property<String>

    /** Abbreviated id of the HEAD commit, "unknown" if there is no git info. */
    abstract val commitId: Property<String>
}
