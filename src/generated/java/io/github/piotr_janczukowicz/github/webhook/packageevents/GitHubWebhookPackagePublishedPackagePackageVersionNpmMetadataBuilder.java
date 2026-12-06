package io.github.piotr_janczukowicz.github.webhook.packageevents;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder {

    private String name;
    private String version;
    private String npmUser;
    private Map<String, Object> author;
    private Map<String, Object> bugs;
    private Map<String, Object> dependencies;
    private Map<String, Object> devDependencies;
    private Map<String, Object> peerDependencies;
    private Map<String, Object> optionalDependencies;
    private String description;
    private Map<String, Object> dist;
    private String gitHead;
    private String homepage;
    private String license;
    private String main;
    private Map<String, Object> repository;
    private Map<String, Object> scripts;
    private String id;
    private String nodeVersion;
    private String npmVersion;
    private Boolean hasShrinkwrap;
    private List<Map<String, Object>> maintainers;
    private List<Map<String, Object>> contributors;
    private Map<String, Object> engines;
    private List<String> keywords;
    private List<String> files;
    private Map<String, Object> bin;
    private Map<String, Object> man;
    private Map<String, Object> directories;
    private List<String> os;
    private List<String> cpu;
    private String readme;
    private String installationCommand;
    private Long releaseId;
    private String commitOid;
    private Boolean publishedViaActions;
    private Long deletedById;

    private GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder() {}

    public static GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder builder() {
        return new GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder();
    }

    public static GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder builder(final GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadata from) {
        return new GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder()
                .name(from.name())
                .version(from.version())
                .npmUser(from.npmUser())
                .author(from.author())
                .bugs(from.bugs())
                .dependencies(from.dependencies())
                .devDependencies(from.devDependencies())
                .peerDependencies(from.peerDependencies())
                .optionalDependencies(from.optionalDependencies())
                .description(from.description())
                .dist(from.dist())
                .gitHead(from.gitHead())
                .homepage(from.homepage())
                .license(from.license())
                .main(from.main())
                .repository(from.repository())
                .scripts(from.scripts())
                .id(from.id())
                .nodeVersion(from.nodeVersion())
                .npmVersion(from.npmVersion())
                .hasShrinkwrap(from.hasShrinkwrap())
                .maintainers(from.maintainers())
                .contributors(from.contributors())
                .engines(from.engines())
                .keywords(from.keywords())
                .files(from.files())
                .bin(from.bin())
                .man(from.man())
                .directories(from.directories())
                .os(from.os())
                .cpu(from.cpu())
                .readme(from.readme())
                .installationCommand(from.installationCommand())
                .releaseId(from.releaseId())
                .commitOid(from.commitOid())
                .publishedViaActions(from.publishedViaActions())
                .deletedById(from.deletedById());
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder npmUser(final String npmUser) {
        this.npmUser = npmUser;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder author(final Map<String, Object> author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder bugs(final Map<String, Object> bugs) {
        this.bugs = bugs;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder dependencies(final Map<String, Object> dependencies) {
        this.dependencies = dependencies;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder devDependencies(final Map<String, Object> devDependencies) {
        this.devDependencies = devDependencies;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder peerDependencies(final Map<String, Object> peerDependencies) {
        this.peerDependencies = peerDependencies;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder optionalDependencies(final Map<String, Object> optionalDependencies) {
        this.optionalDependencies = optionalDependencies;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder dist(final Map<String, Object> dist) {
        this.dist = dist;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder gitHead(final String gitHead) {
        this.gitHead = gitHead;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder license(final String license) {
        this.license = license;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder main(final String main) {
        this.main = main;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder repository(final Map<String, Object> repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder scripts(final Map<String, Object> scripts) {
        this.scripts = scripts;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder nodeVersion(final String nodeVersion) {
        this.nodeVersion = nodeVersion;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder npmVersion(final String npmVersion) {
        this.npmVersion = npmVersion;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder hasShrinkwrap(final Boolean hasShrinkwrap) {
        this.hasShrinkwrap = hasShrinkwrap;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder maintainers(final List<Map<String, Object>> maintainers) {
        this.maintainers = maintainers;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder contributors(final List<Map<String, Object>> contributors) {
        this.contributors = contributors;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder engines(final Map<String, Object> engines) {
        this.engines = engines;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder keywords(final List<String> keywords) {
        this.keywords = keywords;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder files(final List<String> files) {
        this.files = files;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder bin(final Map<String, Object> bin) {
        this.bin = bin;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder man(final Map<String, Object> man) {
        this.man = man;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder directories(final Map<String, Object> directories) {
        this.directories = directories;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder os(final List<String> os) {
        this.os = os;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder cpu(final List<String> cpu) {
        this.cpu = cpu;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder readme(final String readme) {
        this.readme = readme;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder installationCommand(final String installationCommand) {
        this.installationCommand = installationCommand;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder releaseId(final Long releaseId) {
        this.releaseId = releaseId;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder commitOid(final String commitOid) {
        this.commitOid = commitOid;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder publishedViaActions(final Boolean publishedViaActions) {
        this.publishedViaActions = publishedViaActions;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder deletedById(final Long deletedById) {
        this.deletedById = deletedById;
        return this;
    }

    public GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadata build() {
        return new GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadata(name, version, npmUser, author, bugs, dependencies, devDependencies, peerDependencies, optionalDependencies, description, dist, gitHead, homepage, license, main, repository, scripts, id, nodeVersion, npmVersion, hasShrinkwrap, maintainers, contributors, engines, keywords, files, bin, man, directories, os, cpu, readme, installationCommand, releaseId, commitOid, publishedViaActions, deletedById);
    }
}
