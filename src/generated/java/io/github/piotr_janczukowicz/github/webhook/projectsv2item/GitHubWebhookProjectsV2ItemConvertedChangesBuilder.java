package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMemberEditedChangesPermission;

@Generated
public final class GitHubWebhookProjectsV2ItemConvertedChangesBuilder {

    private GitHubWebhookMemberEditedChangesPermission contentType;

    private GitHubWebhookProjectsV2ItemConvertedChangesBuilder() {}

    public static GitHubWebhookProjectsV2ItemConvertedChangesBuilder builder() {
        return new GitHubWebhookProjectsV2ItemConvertedChangesBuilder();
    }

    public static GitHubWebhookProjectsV2ItemConvertedChangesBuilder builder(final GitHubWebhookProjectsV2ItemConvertedChanges from) {
        return new GitHubWebhookProjectsV2ItemConvertedChangesBuilder()
                .contentType(from.contentType());
    }

    public GitHubWebhookProjectsV2ItemConvertedChangesBuilder contentType(final GitHubWebhookMemberEditedChangesPermission contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubWebhookProjectsV2ItemConvertedChanges build() {
        return new GitHubWebhookProjectsV2ItemConvertedChanges(contentType);
    }
}
