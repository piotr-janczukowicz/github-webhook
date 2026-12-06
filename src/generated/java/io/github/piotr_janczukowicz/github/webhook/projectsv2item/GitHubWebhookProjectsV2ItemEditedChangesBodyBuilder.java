package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMemberEditedChangesPermission;

@Generated
public final class GitHubWebhookProjectsV2ItemEditedChangesBodyBuilder {

    private GitHubWebhookMemberEditedChangesPermission body;

    private GitHubWebhookProjectsV2ItemEditedChangesBodyBuilder() {}

    public static GitHubWebhookProjectsV2ItemEditedChangesBodyBuilder builder() {
        return new GitHubWebhookProjectsV2ItemEditedChangesBodyBuilder();
    }

    public static GitHubWebhookProjectsV2ItemEditedChangesBodyBuilder builder(final GitHubWebhookProjectsV2ItemEditedChangesBody from) {
        return new GitHubWebhookProjectsV2ItemEditedChangesBodyBuilder()
                .body(from.body());
    }

    public GitHubWebhookProjectsV2ItemEditedChangesBodyBuilder body(final GitHubWebhookMemberEditedChangesPermission body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookProjectsV2ItemEditedChangesBody build() {
        return new GitHubWebhookProjectsV2ItemEditedChangesBody(body);
    }
}
