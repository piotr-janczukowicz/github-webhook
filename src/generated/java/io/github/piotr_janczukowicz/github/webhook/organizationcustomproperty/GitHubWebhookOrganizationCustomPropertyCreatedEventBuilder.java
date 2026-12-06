package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookOrganizationCustomPropertyCreatedEventBuilder {

    private GitHubWebhookCustomPropertyForOrganization definition;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookOrganizationCustomPropertyCreatedEventBuilder() {}

    public static GitHubWebhookOrganizationCustomPropertyCreatedEventBuilder builder() {
        return new GitHubWebhookOrganizationCustomPropertyCreatedEventBuilder();
    }

    public static GitHubWebhookOrganizationCustomPropertyCreatedEventBuilder builder(final GitHubWebhookOrganizationCustomPropertyCreatedEvent from) {
        return new GitHubWebhookOrganizationCustomPropertyCreatedEventBuilder()
                .definition(from.definition())
                .enterprise(from.enterprise())
                .sender(from.sender());
    }

    public GitHubWebhookOrganizationCustomPropertyCreatedEventBuilder definition(final GitHubWebhookCustomPropertyForOrganization definition) {
        this.definition = definition;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyCreatedEvent build() {
        return new GitHubWebhookOrganizationCustomPropertyCreatedEvent(definition, enterprise, sender);
    }
}
