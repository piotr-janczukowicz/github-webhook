package io.github.piotr_janczukowicz.github.webhook.organizationcustompropertyvalues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCustomPropertyValue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.util.List;

@Generated
public final class GitHubWebhookOrganizationCustomPropertyValuesUpdatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookSimpleUser sender;
    private List<GitHubWebhookCustomPropertyValue> newPropertyValues;
    private List<GitHubWebhookCustomPropertyValue> oldPropertyValues;

    private GitHubWebhookOrganizationCustomPropertyValuesUpdatedEventBuilder() {}

    public static GitHubWebhookOrganizationCustomPropertyValuesUpdatedEventBuilder builder() {
        return new GitHubWebhookOrganizationCustomPropertyValuesUpdatedEventBuilder();
    }

    public static GitHubWebhookOrganizationCustomPropertyValuesUpdatedEventBuilder builder(final GitHubWebhookOrganizationCustomPropertyValuesUpdatedEvent from) {
        return new GitHubWebhookOrganizationCustomPropertyValuesUpdatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .sender(from.sender())
                .newPropertyValues(from.newPropertyValues())
                .oldPropertyValues(from.oldPropertyValues());
    }

    public GitHubWebhookOrganizationCustomPropertyValuesUpdatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyValuesUpdatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyValuesUpdatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyValuesUpdatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyValuesUpdatedEventBuilder newPropertyValues(final List<GitHubWebhookCustomPropertyValue> newPropertyValues) {
        this.newPropertyValues = newPropertyValues;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyValuesUpdatedEventBuilder oldPropertyValues(final List<GitHubWebhookCustomPropertyValue> oldPropertyValues) {
        this.oldPropertyValues = oldPropertyValues;
        return this;
    }

    public GitHubWebhookOrganizationCustomPropertyValuesUpdatedEvent build() {
        return new GitHubWebhookOrganizationCustomPropertyValuesUpdatedEvent(enterprise, installation, organization, sender, newPropertyValues, oldPropertyValues);
    }
}
