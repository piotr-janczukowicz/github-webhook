package io.github.piotr_janczukowicz.github.webhook.customproperty;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCustomPropertyDeletedDefinition;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCustomPropertyDeletedEventBuilder {

    private GitHubWebhookCustomPropertyDeletedDefinition definition;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCustomPropertyDeletedEventBuilder() {}

    public static GitHubWebhookCustomPropertyDeletedEventBuilder builder() {
        return new GitHubWebhookCustomPropertyDeletedEventBuilder();
    }

    public static GitHubWebhookCustomPropertyDeletedEventBuilder builder(final GitHubWebhookCustomPropertyDeletedEvent from) {
        return new GitHubWebhookCustomPropertyDeletedEventBuilder()
                .definition(from.definition())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .sender(from.sender());
    }

    public GitHubWebhookCustomPropertyDeletedEventBuilder definition(final GitHubWebhookCustomPropertyDeletedDefinition definition) {
        this.definition = definition;
        return this;
    }

    public GitHubWebhookCustomPropertyDeletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCustomPropertyDeletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCustomPropertyDeletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCustomPropertyDeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCustomPropertyDeletedEvent build() {
        return new GitHubWebhookCustomPropertyDeletedEvent(definition, enterprise, installation, organization, sender);
    }
}
