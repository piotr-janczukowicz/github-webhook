package io.github.piotr_janczukowicz.github.webhook.mergegroup;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookMergeGroupChecksRequestedEventBuilder {

    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookMergeGroup mergeGroup;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookMergeGroupChecksRequestedEventBuilder() {}

    public static GitHubWebhookMergeGroupChecksRequestedEventBuilder builder() {
        return new GitHubWebhookMergeGroupChecksRequestedEventBuilder();
    }

    public static GitHubWebhookMergeGroupChecksRequestedEventBuilder builder(final GitHubWebhookMergeGroupChecksRequestedEvent from) {
        return new GitHubWebhookMergeGroupChecksRequestedEventBuilder()
                .installation(from.installation())
                .mergeGroup(from.mergeGroup())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookMergeGroupChecksRequestedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookMergeGroupChecksRequestedEventBuilder mergeGroup(final GitHubWebhookMergeGroup mergeGroup) {
        this.mergeGroup = mergeGroup;
        return this;
    }

    public GitHubWebhookMergeGroupChecksRequestedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookMergeGroupChecksRequestedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookMergeGroupChecksRequestedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookMergeGroupChecksRequestedEvent build() {
        return new GitHubWebhookMergeGroupChecksRequestedEvent(installation, mergeGroup, organization, repository, sender);
    }
}
