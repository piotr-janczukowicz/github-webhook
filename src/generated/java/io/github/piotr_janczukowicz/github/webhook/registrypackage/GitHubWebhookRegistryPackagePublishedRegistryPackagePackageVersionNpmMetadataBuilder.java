package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder {

    private String name;
    private String version;
    private String npmUser;
    private GitHubWebhookNpmMetadataAuthor author;
    private GitHubWebhookNpmMetadataBugs bugs;
    private Map<String, Object> dependencies;
    private Map<String, Object> devDependencies;
    private Map<String, Object> peerDependencies;
    private Map<String, Object> optionalDependencies;
    private String description;
    private GitHubWebhookNpmMetadataDist dist;
    private String gitHead;
    private String homepage;
    private String license;
    private String main;
    private GitHubWebhookNpmMetadataRepository repository;
    private Map<String, Object> scripts;
    private String id;
    private String nodeVersion;
    private String npmVersion;
    private Boolean hasShrinkwrap;
    private List<String> maintainers;
    private List<String> contributors;
    private Map<String, Object> engines;
    private List<String> keywords;
    private List<String> files;
    private Map<String, Object> bin;
    private Map<String, Object> man;
    private GitHubWebhookNpmMetadataDirectories directories;
    private List<String> os;
    private List<String> cpu;
    private String readme;
    private String installationCommand;
    private Long releaseId;
    private String commitOid;
    private Boolean publishedViaActions;
    private Long deletedById;

    private GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder() {}

    public static GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder builder() {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder();
    }

    public static GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder builder(final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadata from) {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder()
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

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder npmUser(final String npmUser) {
        this.npmUser = npmUser;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder author(final GitHubWebhookNpmMetadataAuthor author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder bugs(final GitHubWebhookNpmMetadataBugs bugs) {
        this.bugs = bugs;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder dependencies(final Map<String, Object> dependencies) {
        this.dependencies = dependencies;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder devDependencies(final Map<String, Object> devDependencies) {
        this.devDependencies = devDependencies;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder peerDependencies(final Map<String, Object> peerDependencies) {
        this.peerDependencies = peerDependencies;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder optionalDependencies(final Map<String, Object> optionalDependencies) {
        this.optionalDependencies = optionalDependencies;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder dist(final GitHubWebhookNpmMetadataDist dist) {
        this.dist = dist;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder gitHead(final String gitHead) {
        this.gitHead = gitHead;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder license(final String license) {
        this.license = license;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder main(final String main) {
        this.main = main;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder repository(final GitHubWebhookNpmMetadataRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder scripts(final Map<String, Object> scripts) {
        this.scripts = scripts;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder nodeVersion(final String nodeVersion) {
        this.nodeVersion = nodeVersion;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder npmVersion(final String npmVersion) {
        this.npmVersion = npmVersion;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder hasShrinkwrap(final Boolean hasShrinkwrap) {
        this.hasShrinkwrap = hasShrinkwrap;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder maintainers(final List<String> maintainers) {
        this.maintainers = maintainers;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder contributors(final List<String> contributors) {
        this.contributors = contributors;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder engines(final Map<String, Object> engines) {
        this.engines = engines;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder keywords(final List<String> keywords) {
        this.keywords = keywords;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder files(final List<String> files) {
        this.files = files;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder bin(final Map<String, Object> bin) {
        this.bin = bin;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder man(final Map<String, Object> man) {
        this.man = man;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder directories(final GitHubWebhookNpmMetadataDirectories directories) {
        this.directories = directories;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder os(final List<String> os) {
        this.os = os;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder cpu(final List<String> cpu) {
        this.cpu = cpu;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder readme(final String readme) {
        this.readme = readme;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder installationCommand(final String installationCommand) {
        this.installationCommand = installationCommand;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder releaseId(final Long releaseId) {
        this.releaseId = releaseId;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder commitOid(final String commitOid) {
        this.commitOid = commitOid;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder publishedViaActions(final Boolean publishedViaActions) {
        this.publishedViaActions = publishedViaActions;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder deletedById(final Long deletedById) {
        this.deletedById = deletedById;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadata build() {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadata(name, version, npmUser, author, bugs, dependencies, devDependencies, peerDependencies, optionalDependencies, description, dist, gitHead, homepage, license, main, repository, scripts, id, nodeVersion, npmVersion, hasShrinkwrap, maintainers, contributors, engines, keywords, files, bin, man, directories, os, cpu, readme, installationCommand, releaseId, commitOid, publishedViaActions, deletedById);
    }
}
