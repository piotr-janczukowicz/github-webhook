package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubWebhookRubyGemsMetadataBuilder {

    private String name;
    private String description;
    private String readme;
    private String homepage;
    private GitHubWebhookRubyGemsMetadataVersionInfo versionInfo;
    private String platform;
    private Map<String, String> metadata;
    private String repo;
    private List<Map<String, String>> dependencies;
    private String commitOid;

    private GitHubWebhookRubyGemsMetadataBuilder() {}

    public static GitHubWebhookRubyGemsMetadataBuilder builder() {
        return new GitHubWebhookRubyGemsMetadataBuilder();
    }

    public static GitHubWebhookRubyGemsMetadataBuilder builder(final GitHubWebhookRubyGemsMetadata from) {
        return new GitHubWebhookRubyGemsMetadataBuilder()
                .name(from.name())
                .description(from.description())
                .readme(from.readme())
                .homepage(from.homepage())
                .versionInfo(from.versionInfo())
                .platform(from.platform())
                .metadata(from.metadata())
                .repo(from.repo())
                .dependencies(from.dependencies())
                .commitOid(from.commitOid());
    }

    public GitHubWebhookRubyGemsMetadataBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookRubyGemsMetadataBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookRubyGemsMetadataBuilder readme(final String readme) {
        this.readme = readme;
        return this;
    }

    public GitHubWebhookRubyGemsMetadataBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubWebhookRubyGemsMetadataBuilder versionInfo(final GitHubWebhookRubyGemsMetadataVersionInfo versionInfo) {
        this.versionInfo = versionInfo;
        return this;
    }

    public GitHubWebhookRubyGemsMetadataBuilder platform(final String platform) {
        this.platform = platform;
        return this;
    }

    public GitHubWebhookRubyGemsMetadataBuilder metadata(final Map<String, String> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubWebhookRubyGemsMetadataBuilder repo(final String repo) {
        this.repo = repo;
        return this;
    }

    public GitHubWebhookRubyGemsMetadataBuilder dependencies(final List<Map<String, String>> dependencies) {
        this.dependencies = dependencies;
        return this;
    }

    public GitHubWebhookRubyGemsMetadataBuilder commitOid(final String commitOid) {
        this.commitOid = commitOid;
        return this;
    }

    public GitHubWebhookRubyGemsMetadata build() {
        return new GitHubWebhookRubyGemsMetadata(name, description, readme, homepage, versionInfo, platform, metadata, repo, dependencies, commitOid);
    }
}
