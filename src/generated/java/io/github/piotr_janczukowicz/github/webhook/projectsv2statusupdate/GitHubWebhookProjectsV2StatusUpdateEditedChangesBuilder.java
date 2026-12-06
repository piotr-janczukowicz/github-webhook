package io.github.piotr_janczukowicz.github.webhook.projectsv2statusupdate;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMemberEditedChangesPermission;

@Generated
public final class GitHubWebhookProjectsV2StatusUpdateEditedChangesBuilder {

    private GitHubWebhookMemberEditedChangesPermission body;
    private GitHubWebhookProjectsV2StatusUpdateEditedChangesStatus status;
    private GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDate startDate;
    private GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDate targetDate;

    private GitHubWebhookProjectsV2StatusUpdateEditedChangesBuilder() {}

    public static GitHubWebhookProjectsV2StatusUpdateEditedChangesBuilder builder() {
        return new GitHubWebhookProjectsV2StatusUpdateEditedChangesBuilder();
    }

    public static GitHubWebhookProjectsV2StatusUpdateEditedChangesBuilder builder(final GitHubWebhookProjectsV2StatusUpdateEditedChanges from) {
        return new GitHubWebhookProjectsV2StatusUpdateEditedChangesBuilder()
                .body(from.body())
                .status(from.status())
                .startDate(from.startDate())
                .targetDate(from.targetDate());
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedChangesBuilder body(final GitHubWebhookMemberEditedChangesPermission body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedChangesBuilder status(final GitHubWebhookProjectsV2StatusUpdateEditedChangesStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedChangesBuilder startDate(final GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedChangesBuilder targetDate(final GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDate targetDate) {
        this.targetDate = targetDate;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedChanges build() {
        return new GitHubWebhookProjectsV2StatusUpdateEditedChanges(body, status, startDate, targetDate);
    }
}
