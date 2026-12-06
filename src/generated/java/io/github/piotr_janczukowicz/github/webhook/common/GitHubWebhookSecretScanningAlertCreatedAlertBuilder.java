package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookSecretScanningAlertCreatedAlertBuilder {

    private Integer number;
    private Instant createdAt;
    private Instant updatedAt;
    private String url;
    private String htmlUrl;
    private String locationsUrl;
    private GitHubWebhookSecretScanningAlertCreatedAlertResolution resolution;
    private Instant resolvedAt;
    private GitHubWebhookSimpleUser resolvedBy;
    private String resolutionComment;
    private String secretType;
    private String secretTypeDisplayName;
    private String provider;
    private String providerSlug;
    private GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory secretCategory;
    private GitHubWebhookPublicMonitoringAlertWebhookValidity validity;
    private Boolean pushProtectionBypassed;
    private GitHubWebhookSimpleUser pushProtectionBypassedBy;
    private Instant pushProtectionBypassedAt;
    private GitHubWebhookSimpleUser pushProtectionBypassRequestReviewer;
    private String pushProtectionBypassRequestReviewerComment;
    private String pushProtectionBypassRequestComment;
    private String pushProtectionBypassRequestHtmlUrl;
    private Boolean publiclyLeaked;
    private Boolean multiRepo;
    private GitHubWebhookSimpleUser assignedTo;
    private String closureRequestComment;
    private String closureRequestReviewerComment;
    private GitHubWebhookSimpleUser closureRequestReviewer;
    private List<GitHubWebhookSecretScanningAlertCreatedAlertMetadata> metadata;

    private GitHubWebhookSecretScanningAlertCreatedAlertBuilder() {}

    public static GitHubWebhookSecretScanningAlertCreatedAlertBuilder builder() {
        return new GitHubWebhookSecretScanningAlertCreatedAlertBuilder();
    }

    public static GitHubWebhookSecretScanningAlertCreatedAlertBuilder builder(final GitHubWebhookSecretScanningAlertCreatedAlert from) {
        return new GitHubWebhookSecretScanningAlertCreatedAlertBuilder()
                .number(from.number())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .locationsUrl(from.locationsUrl())
                .resolution(from.resolution())
                .resolvedAt(from.resolvedAt())
                .resolvedBy(from.resolvedBy())
                .resolutionComment(from.resolutionComment())
                .secretType(from.secretType())
                .secretTypeDisplayName(from.secretTypeDisplayName())
                .provider(from.provider())
                .providerSlug(from.providerSlug())
                .secretCategory(from.secretCategory())
                .validity(from.validity())
                .pushProtectionBypassed(from.pushProtectionBypassed())
                .pushProtectionBypassedBy(from.pushProtectionBypassedBy())
                .pushProtectionBypassedAt(from.pushProtectionBypassedAt())
                .pushProtectionBypassRequestReviewer(from.pushProtectionBypassRequestReviewer())
                .pushProtectionBypassRequestReviewerComment(from.pushProtectionBypassRequestReviewerComment())
                .pushProtectionBypassRequestComment(from.pushProtectionBypassRequestComment())
                .pushProtectionBypassRequestHtmlUrl(from.pushProtectionBypassRequestHtmlUrl())
                .publiclyLeaked(from.publiclyLeaked())
                .multiRepo(from.multiRepo())
                .assignedTo(from.assignedTo())
                .closureRequestComment(from.closureRequestComment())
                .closureRequestReviewerComment(from.closureRequestReviewerComment())
                .closureRequestReviewer(from.closureRequestReviewer())
                .metadata(from.metadata());
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder locationsUrl(final String locationsUrl) {
        this.locationsUrl = locationsUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder resolution(final GitHubWebhookSecretScanningAlertCreatedAlertResolution resolution) {
        this.resolution = resolution;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder resolvedAt(final Instant resolvedAt) {
        this.resolvedAt = resolvedAt;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder resolvedBy(final GitHubWebhookSimpleUser resolvedBy) {
        this.resolvedBy = resolvedBy;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder resolutionComment(final String resolutionComment) {
        this.resolutionComment = resolutionComment;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder secretType(final String secretType) {
        this.secretType = secretType;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder secretTypeDisplayName(final String secretTypeDisplayName) {
        this.secretTypeDisplayName = secretTypeDisplayName;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder providerSlug(final String providerSlug) {
        this.providerSlug = providerSlug;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder secretCategory(final GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory secretCategory) {
        this.secretCategory = secretCategory;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder validity(final GitHubWebhookPublicMonitoringAlertWebhookValidity validity) {
        this.validity = validity;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder pushProtectionBypassed(final Boolean pushProtectionBypassed) {
        this.pushProtectionBypassed = pushProtectionBypassed;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder pushProtectionBypassedBy(final GitHubWebhookSimpleUser pushProtectionBypassedBy) {
        this.pushProtectionBypassedBy = pushProtectionBypassedBy;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder pushProtectionBypassedAt(final Instant pushProtectionBypassedAt) {
        this.pushProtectionBypassedAt = pushProtectionBypassedAt;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder pushProtectionBypassRequestReviewer(final GitHubWebhookSimpleUser pushProtectionBypassRequestReviewer) {
        this.pushProtectionBypassRequestReviewer = pushProtectionBypassRequestReviewer;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder pushProtectionBypassRequestReviewerComment(final String pushProtectionBypassRequestReviewerComment) {
        this.pushProtectionBypassRequestReviewerComment = pushProtectionBypassRequestReviewerComment;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder pushProtectionBypassRequestComment(final String pushProtectionBypassRequestComment) {
        this.pushProtectionBypassRequestComment = pushProtectionBypassRequestComment;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder pushProtectionBypassRequestHtmlUrl(final String pushProtectionBypassRequestHtmlUrl) {
        this.pushProtectionBypassRequestHtmlUrl = pushProtectionBypassRequestHtmlUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder publiclyLeaked(final Boolean publiclyLeaked) {
        this.publiclyLeaked = publiclyLeaked;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder multiRepo(final Boolean multiRepo) {
        this.multiRepo = multiRepo;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder assignedTo(final GitHubWebhookSimpleUser assignedTo) {
        this.assignedTo = assignedTo;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder closureRequestComment(final String closureRequestComment) {
        this.closureRequestComment = closureRequestComment;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder closureRequestReviewerComment(final String closureRequestReviewerComment) {
        this.closureRequestReviewerComment = closureRequestReviewerComment;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder closureRequestReviewer(final GitHubWebhookSimpleUser closureRequestReviewer) {
        this.closureRequestReviewer = closureRequestReviewer;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlertBuilder metadata(final List<GitHubWebhookSecretScanningAlertCreatedAlertMetadata> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubWebhookSecretScanningAlertCreatedAlert build() {
        return new GitHubWebhookSecretScanningAlertCreatedAlert(number, createdAt, updatedAt, url, htmlUrl, locationsUrl, resolution, resolvedAt, resolvedBy, resolutionComment, secretType, secretTypeDisplayName, provider, providerSlug, secretCategory, validity, pushProtectionBypassed, pushProtectionBypassedBy, pushProtectionBypassedAt, pushProtectionBypassRequestReviewer, pushProtectionBypassRequestReviewerComment, pushProtectionBypassRequestComment, pushProtectionBypassRequestHtmlUrl, publiclyLeaked, multiRepo, assignedTo, closureRequestComment, closureRequestReviewerComment, closureRequestReviewer, metadata);
    }
}
