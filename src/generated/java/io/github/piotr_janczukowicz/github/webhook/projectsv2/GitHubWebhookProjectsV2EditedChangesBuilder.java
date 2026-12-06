package io.github.piotr_janczukowicz.github.webhook.projectsv2;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMemberEditedChangesPermission;

@Generated
public final class GitHubWebhookProjectsV2EditedChangesBuilder {

    private GitHubWebhookMemberEditedChangesPermission description;
    private GitHubWebhookProjectsV2EditedChangesPublic publicValue;
    private GitHubWebhookMemberEditedChangesPermission shortDescription;
    private GitHubWebhookMemberEditedChangesPermission title;

    private GitHubWebhookProjectsV2EditedChangesBuilder() {}

    public static GitHubWebhookProjectsV2EditedChangesBuilder builder() {
        return new GitHubWebhookProjectsV2EditedChangesBuilder();
    }

    public static GitHubWebhookProjectsV2EditedChangesBuilder builder(final GitHubWebhookProjectsV2EditedChanges from) {
        return new GitHubWebhookProjectsV2EditedChangesBuilder()
                .description(from.description())
                .publicValue(from.publicValue())
                .shortDescription(from.shortDescription())
                .title(from.title());
    }

    public GitHubWebhookProjectsV2EditedChangesBuilder description(final GitHubWebhookMemberEditedChangesPermission description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookProjectsV2EditedChangesBuilder publicValue(final GitHubWebhookProjectsV2EditedChangesPublic publicValue) {
        this.publicValue = publicValue;
        return this;
    }

    public GitHubWebhookProjectsV2EditedChangesBuilder shortDescription(final GitHubWebhookMemberEditedChangesPermission shortDescription) {
        this.shortDescription = shortDescription;
        return this;
    }

    public GitHubWebhookProjectsV2EditedChangesBuilder title(final GitHubWebhookMemberEditedChangesPermission title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookProjectsV2EditedChanges build() {
        return new GitHubWebhookProjectsV2EditedChanges(description, publicValue, shortDescription, title);
    }
}
