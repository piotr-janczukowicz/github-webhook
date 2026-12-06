package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPersonalAccessTokenRequestCreatedEventBuilder {

    private GitHubWebhookPersonalAccessTokenRequest personalAccessTokenRequest;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookSimpleInstallation installation;

    private GitHubWebhookPersonalAccessTokenRequestCreatedEventBuilder() {}

    public static GitHubWebhookPersonalAccessTokenRequestCreatedEventBuilder builder() {
        return new GitHubWebhookPersonalAccessTokenRequestCreatedEventBuilder();
    }

    public static GitHubWebhookPersonalAccessTokenRequestCreatedEventBuilder builder(final GitHubWebhookPersonalAccessTokenRequestCreatedEvent from) {
        return new GitHubWebhookPersonalAccessTokenRequestCreatedEventBuilder()
                .personalAccessTokenRequest(from.personalAccessTokenRequest())
                .enterprise(from.enterprise())
                .organization(from.organization())
                .sender(from.sender())
                .installation(from.installation());
    }

    public GitHubWebhookPersonalAccessTokenRequestCreatedEventBuilder personalAccessTokenRequest(final GitHubWebhookPersonalAccessTokenRequest personalAccessTokenRequest) {
        this.personalAccessTokenRequest = personalAccessTokenRequest;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestCreatedEvent build() {
        return new GitHubWebhookPersonalAccessTokenRequestCreatedEvent(personalAccessTokenRequest, enterprise, organization, sender, installation);
    }
}
