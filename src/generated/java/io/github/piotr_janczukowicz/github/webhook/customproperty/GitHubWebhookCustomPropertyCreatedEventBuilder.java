package io.github.piotr_janczukowicz.github.webhook.customproperty;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCustomPropertyCreatedEventBuilder {

    private GitHubWebhookOrganizationCustomProperty definition;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCustomPropertyCreatedEventBuilder() {}

    public static GitHubWebhookCustomPropertyCreatedEventBuilder builder() {
        return new GitHubWebhookCustomPropertyCreatedEventBuilder();
    }

    public static GitHubWebhookCustomPropertyCreatedEventBuilder builder(final GitHubWebhookCustomPropertyCreatedEvent from) {
        return new GitHubWebhookCustomPropertyCreatedEventBuilder()
                .definition(from.definition())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .sender(from.sender());
    }

    public GitHubWebhookCustomPropertyCreatedEventBuilder definition(final GitHubWebhookOrganizationCustomProperty definition) {
        this.definition = definition;
        return this;
    }

    public GitHubWebhookCustomPropertyCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCustomPropertyCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCustomPropertyCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCustomPropertyCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCustomPropertyCreatedEvent build() {
        return new GitHubWebhookCustomPropertyCreatedEvent(definition, enterprise, installation, organization, sender);
    }
}
