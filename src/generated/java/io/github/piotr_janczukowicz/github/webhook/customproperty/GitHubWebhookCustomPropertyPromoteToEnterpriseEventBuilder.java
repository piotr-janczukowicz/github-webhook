package io.github.piotr_janczukowicz.github.webhook.customproperty;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCustomPropertyPromoteToEnterpriseEventBuilder {

    private GitHubWebhookOrganizationCustomProperty definition;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCustomPropertyPromoteToEnterpriseEventBuilder() {}

    public static GitHubWebhookCustomPropertyPromoteToEnterpriseEventBuilder builder() {
        return new GitHubWebhookCustomPropertyPromoteToEnterpriseEventBuilder();
    }

    public static GitHubWebhookCustomPropertyPromoteToEnterpriseEventBuilder builder(final GitHubWebhookCustomPropertyPromoteToEnterpriseEvent from) {
        return new GitHubWebhookCustomPropertyPromoteToEnterpriseEventBuilder()
                .definition(from.definition())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .sender(from.sender());
    }

    public GitHubWebhookCustomPropertyPromoteToEnterpriseEventBuilder definition(final GitHubWebhookOrganizationCustomProperty definition) {
        this.definition = definition;
        return this;
    }

    public GitHubWebhookCustomPropertyPromoteToEnterpriseEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCustomPropertyPromoteToEnterpriseEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCustomPropertyPromoteToEnterpriseEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCustomPropertyPromoteToEnterpriseEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCustomPropertyPromoteToEnterpriseEvent build() {
        return new GitHubWebhookCustomPropertyPromoteToEnterpriseEvent(definition, enterprise, installation, organization, sender);
    }
}
