package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookOrganizationCustomPropertyUpdatedEventBuilder {

    private GitHubWebhookCustomPropertyForOrganization definition;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookOrganizationCustomPropertyUpdatedEventBuilder() {}

    public static GitHubWebhookOrganizationCustomPropertyUpdatedEventBuilder builder() {
        return new GitHubWebhookOrganizationCustomPropertyUpdatedEventBuilder();
    }

    public static GitHubWebhookOrganizationCustomPropertyUpdatedEventBuilder builder(final GitHubWebhookOrganizationCustomPropertyUpdatedEvent from) {
        return new GitHubWebhookOrganizationCustomPropertyUpdatedEventBuilder()
                .definition(from.definition())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .sender(from.sender());
    }

    public GitHubWebhookOrganizationCustomPropertyUpdatedEventBuilder definition(final GitHubWebhookCustomPropertyForOrganization definition) {
        this.definition = definition;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyUpdatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyUpdatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyUpdatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyUpdatedEvent build() {
        return new GitHubWebhookOrganizationCustomPropertyUpdatedEvent(definition, enterprise, installation, sender);
    }
}
