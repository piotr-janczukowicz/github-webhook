package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookProjectsV2ItemEditedChangesFieldValueBuilder {

    private GitHubWebhookProjectsV2ItemEditedChangesFieldValueValue fieldValue;

    private GitHubWebhookProjectsV2ItemEditedChangesFieldValueBuilder() {}

    public static GitHubWebhookProjectsV2ItemEditedChangesFieldValueBuilder builder() {
        return new GitHubWebhookProjectsV2ItemEditedChangesFieldValueBuilder();
    }

    public static GitHubWebhookProjectsV2ItemEditedChangesFieldValueBuilder builder(final GitHubWebhookProjectsV2ItemEditedChangesFieldValue from) {
        return new GitHubWebhookProjectsV2ItemEditedChangesFieldValueBuilder()
                .fieldValue(from.fieldValue());
    }

    public GitHubWebhookProjectsV2ItemEditedChangesFieldValueBuilder fieldValue(final GitHubWebhookProjectsV2ItemEditedChangesFieldValueValue fieldValue) {
        this.fieldValue = fieldValue;
        return this;
    }

    public GitHubWebhookProjectsV2ItemEditedChangesFieldValue build() {
        return new GitHubWebhookProjectsV2ItemEditedChangesFieldValue(fieldValue);
    }
}
