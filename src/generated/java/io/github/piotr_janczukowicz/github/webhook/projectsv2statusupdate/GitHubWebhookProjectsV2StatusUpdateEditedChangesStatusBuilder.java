package io.github.piotr_janczukowicz.github.webhook.projectsv2statusupdate;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectsV2StatusUpdateStatus;

@Generated
public final class GitHubWebhookProjectsV2StatusUpdateEditedChangesStatusBuilder {

    private GitHubWebhookProjectsV2StatusUpdateStatus from;
    private GitHubWebhookProjectsV2StatusUpdateStatus to;

    private GitHubWebhookProjectsV2StatusUpdateEditedChangesStatusBuilder() {}

    public static GitHubWebhookProjectsV2StatusUpdateEditedChangesStatusBuilder builder() {
        return new GitHubWebhookProjectsV2StatusUpdateEditedChangesStatusBuilder();
    }

    public static GitHubWebhookProjectsV2StatusUpdateEditedChangesStatusBuilder builder(final GitHubWebhookProjectsV2StatusUpdateEditedChangesStatus source) {
        return new GitHubWebhookProjectsV2StatusUpdateEditedChangesStatusBuilder()
                .from(source.from())
                .to(source.to());
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedChangesStatusBuilder from(final GitHubWebhookProjectsV2StatusUpdateStatus from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedChangesStatusBuilder to(final GitHubWebhookProjectsV2StatusUpdateStatus to) {
        this.to = to;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedChangesStatus build() {
        return new GitHubWebhookProjectsV2StatusUpdateEditedChangesStatus(from, to);
    }
}
