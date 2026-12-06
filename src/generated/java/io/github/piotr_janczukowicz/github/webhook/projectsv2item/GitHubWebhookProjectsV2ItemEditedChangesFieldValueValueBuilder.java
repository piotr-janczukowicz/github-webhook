package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueBuilder {

    private String fieldNodeId;
    private String fieldType;
    private String fieldName;
    private Integer projectNumber;
    private GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFrom from;
    private GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo to;

    private GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueBuilder() {}

    public static GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueBuilder builder() {
        return new GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueBuilder();
    }

    public static GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueBuilder builder(final GitHubWebhookProjectsV2ItemEditedChangesFieldValueValue source) {
        return new GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueBuilder()
                .fieldNodeId(source.fieldNodeId())
                .fieldType(source.fieldType())
                .fieldName(source.fieldName())
                .projectNumber(source.projectNumber())
                .from(source.from())
                .to(source.to());
    }

    public GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueBuilder fieldNodeId(final String fieldNodeId) {
        this.fieldNodeId = fieldNodeId;
        return this;
    }

    public GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueBuilder fieldType(final String fieldType) {
        this.fieldType = fieldType;
        return this;
    }

    public GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueBuilder fieldName(final String fieldName) {
        this.fieldName = fieldName;
        return this;
    }

    public GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueBuilder projectNumber(final Integer projectNumber) {
        this.projectNumber = projectNumber;
        return this;
    }

    public GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueBuilder from(final GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFrom from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueBuilder to(final GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo to) {
        this.to = to;
        return this;
    }

    public GitHubWebhookProjectsV2ItemEditedChangesFieldValueValue build() {
        return new GitHubWebhookProjectsV2ItemEditedChangesFieldValueValue(fieldNodeId, fieldType, fieldName, projectNumber, from, to);
    }
}
