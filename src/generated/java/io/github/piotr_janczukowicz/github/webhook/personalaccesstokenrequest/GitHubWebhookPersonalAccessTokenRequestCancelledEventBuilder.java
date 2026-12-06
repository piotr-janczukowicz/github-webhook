package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder {

    private GitHubWebhookPersonalAccessTokenRequest personalAccessTokenRequest;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookSimpleInstallation installation;

    private GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder() {}

    public static GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder builder() {
        return new GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder();
    }

    public static GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder builder(final GitHubWebhookPersonalAccessTokenRequestCancelledEvent from) {
        return new GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder()
                .personalAccessTokenRequest(from.personalAccessTokenRequest())
                .enterprise(from.enterprise())
                .organization(from.organization())
                .sender(from.sender())
                .installation(from.installation());
    }

    public GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder personalAccessTokenRequest(final GitHubWebhookPersonalAccessTokenRequest personalAccessTokenRequest) {
        this.personalAccessTokenRequest = personalAccessTokenRequest;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestCancelledEvent build() {
        return new GitHubWebhookPersonalAccessTokenRequestCancelledEvent(personalAccessTokenRequest, enterprise, organization, sender, installation);
    }
}
