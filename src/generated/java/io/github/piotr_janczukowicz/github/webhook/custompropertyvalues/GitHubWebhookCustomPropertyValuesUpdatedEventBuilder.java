package io.github.piotr_janczukowicz.github.webhook.custompropertyvalues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCustomPropertyValue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.util.List;

@Generated
public final class GitHubWebhookCustomPropertyValuesUpdatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookSimpleUser sender;
    private List<GitHubWebhookCustomPropertyValue> newPropertyValues;
    private List<GitHubWebhookCustomPropertyValue> oldPropertyValues;

    private GitHubWebhookCustomPropertyValuesUpdatedEventBuilder() {}

    public static GitHubWebhookCustomPropertyValuesUpdatedEventBuilder builder() {
        return new GitHubWebhookCustomPropertyValuesUpdatedEventBuilder();
    }

    public static GitHubWebhookCustomPropertyValuesUpdatedEventBuilder builder(final GitHubWebhookCustomPropertyValuesUpdatedEvent from) {
        return new GitHubWebhookCustomPropertyValuesUpdatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .repository(from.repository())
                .organization(from.organization())
                .sender(from.sender())
                .newPropertyValues(from.newPropertyValues())
                .oldPropertyValues(from.oldPropertyValues());
    }

    public GitHubWebhookCustomPropertyValuesUpdatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCustomPropertyValuesUpdatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCustomPropertyValuesUpdatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCustomPropertyValuesUpdatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCustomPropertyValuesUpdatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCustomPropertyValuesUpdatedEventBuilder newPropertyValues(final List<GitHubWebhookCustomPropertyValue> newPropertyValues) {
        this.newPropertyValues = newPropertyValues;
        return this;
    }

    public GitHubWebhookCustomPropertyValuesUpdatedEventBuilder oldPropertyValues(final List<GitHubWebhookCustomPropertyValue> oldPropertyValues) {
        this.oldPropertyValues = oldPropertyValues;
        return this;
    }

    public GitHubWebhookCustomPropertyValuesUpdatedEvent build() {
        return new GitHubWebhookCustomPropertyValuesUpdatedEvent(enterprise, installation, repository, organization, sender, newPropertyValues, oldPropertyValues);
    }
}
