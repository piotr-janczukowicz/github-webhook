package io.github.piotr_janczukowicz.github.webhook.mergegroup;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookMergeGroupDestroyedEventBuilder {

    private GitHubWebhookMergeGroupDestroyedReason reason;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookMergeGroup mergeGroup;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookMergeGroupDestroyedEventBuilder() {}

    public static GitHubWebhookMergeGroupDestroyedEventBuilder builder() {
        return new GitHubWebhookMergeGroupDestroyedEventBuilder();
    }

    public static GitHubWebhookMergeGroupDestroyedEventBuilder builder(final GitHubWebhookMergeGroupDestroyedEvent from) {
        return new GitHubWebhookMergeGroupDestroyedEventBuilder()
                .reason(from.reason())
                .installation(from.installation())
                .mergeGroup(from.mergeGroup())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookMergeGroupDestroyedEventBuilder reason(final GitHubWebhookMergeGroupDestroyedReason reason) {
        this.reason = reason;
        return this;
    }

    public GitHubWebhookMergeGroupDestroyedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookMergeGroupDestroyedEventBuilder mergeGroup(final GitHubWebhookMergeGroup mergeGroup) {
        this.mergeGroup = mergeGroup;
        return this;
    }

    public GitHubWebhookMergeGroupDestroyedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookMergeGroupDestroyedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookMergeGroupDestroyedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookMergeGroupDestroyedEvent build() {
        return new GitHubWebhookMergeGroupDestroyedEvent(reason, installation, mergeGroup, organization, repository, sender);
    }
}
