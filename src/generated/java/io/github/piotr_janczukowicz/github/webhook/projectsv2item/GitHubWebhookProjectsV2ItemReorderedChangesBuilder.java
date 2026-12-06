package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMemberEditedChangesPermission;

@Generated
public final class GitHubWebhookProjectsV2ItemReorderedChangesBuilder {

    private GitHubWebhookMemberEditedChangesPermission previousProjectsV2ItemNodeId;

    private GitHubWebhookProjectsV2ItemReorderedChangesBuilder() {}

    public static GitHubWebhookProjectsV2ItemReorderedChangesBuilder builder() {
        return new GitHubWebhookProjectsV2ItemReorderedChangesBuilder();
    }

    public static GitHubWebhookProjectsV2ItemReorderedChangesBuilder builder(final GitHubWebhookProjectsV2ItemReorderedChanges from) {
        return new GitHubWebhookProjectsV2ItemReorderedChangesBuilder()
                .previousProjectsV2ItemNodeId(from.previousProjectsV2ItemNodeId());
    }

    public GitHubWebhookProjectsV2ItemReorderedChangesBuilder previousProjectsV2ItemNodeId(final GitHubWebhookMemberEditedChangesPermission previousProjectsV2ItemNodeId) {
        this.previousProjectsV2ItemNodeId = previousProjectsV2ItemNodeId;
        return this;
    }

    public GitHubWebhookProjectsV2ItemReorderedChanges build() {
        return new GitHubWebhookProjectsV2ItemReorderedChanges(previousProjectsV2ItemNodeId);
    }
}
