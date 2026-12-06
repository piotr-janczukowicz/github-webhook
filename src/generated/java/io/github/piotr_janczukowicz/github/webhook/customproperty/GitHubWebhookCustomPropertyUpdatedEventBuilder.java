package io.github.piotr_janczukowicz.github.webhook.customproperty;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCustomPropertyUpdatedEventBuilder {

    private GitHubWebhookOrganizationCustomProperty definition;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCustomPropertyUpdatedEventBuilder() {}

    public static GitHubWebhookCustomPropertyUpdatedEventBuilder builder() {
        return new GitHubWebhookCustomPropertyUpdatedEventBuilder();
    }

    public static GitHubWebhookCustomPropertyUpdatedEventBuilder builder(final GitHubWebhookCustomPropertyUpdatedEvent from) {
        return new GitHubWebhookCustomPropertyUpdatedEventBuilder()
                .definition(from.definition())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .sender(from.sender());
    }

    public GitHubWebhookCustomPropertyUpdatedEventBuilder definition(final GitHubWebhookOrganizationCustomProperty definition) {
        this.definition = definition;
        return this;
    }

    public GitHubWebhookCustomPropertyUpdatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCustomPropertyUpdatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCustomPropertyUpdatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCustomPropertyUpdatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCustomPropertyUpdatedEvent build() {
        return new GitHubWebhookCustomPropertyUpdatedEvent(definition, enterprise, installation, organization, sender);
    }
}
