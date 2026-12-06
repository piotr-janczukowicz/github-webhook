package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCustomPropertyDeletedDefinition;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookOrganizationCustomPropertyDeletedEventBuilder {

    private GitHubWebhookCustomPropertyDeletedDefinition definition;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookOrganizationCustomPropertyDeletedEventBuilder() {}

    public static GitHubWebhookOrganizationCustomPropertyDeletedEventBuilder builder() {
        return new GitHubWebhookOrganizationCustomPropertyDeletedEventBuilder();
    }

    public static GitHubWebhookOrganizationCustomPropertyDeletedEventBuilder builder(final GitHubWebhookOrganizationCustomPropertyDeletedEvent from) {
        return new GitHubWebhookOrganizationCustomPropertyDeletedEventBuilder()
                .definition(from.definition())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .sender(from.sender());
    }

    public GitHubWebhookOrganizationCustomPropertyDeletedEventBuilder definition(final GitHubWebhookCustomPropertyDeletedDefinition definition) {
        this.definition = definition;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyDeletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyDeletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyDeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyDeletedEvent build() {
        return new GitHubWebhookOrganizationCustomPropertyDeletedEvent(definition, enterprise, installation, sender);
    }
}
