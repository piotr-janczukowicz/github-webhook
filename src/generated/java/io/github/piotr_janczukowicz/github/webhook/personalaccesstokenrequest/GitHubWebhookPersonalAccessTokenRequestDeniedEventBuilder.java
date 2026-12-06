package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPersonalAccessTokenRequestDeniedEventBuilder {

    private GitHubWebhookPersonalAccessTokenRequest personalAccessTokenRequest;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookSimpleInstallation installation;

    private GitHubWebhookPersonalAccessTokenRequestDeniedEventBuilder() {}

    public static GitHubWebhookPersonalAccessTokenRequestDeniedEventBuilder builder() {
        return new GitHubWebhookPersonalAccessTokenRequestDeniedEventBuilder();
    }

    public static GitHubWebhookPersonalAccessTokenRequestDeniedEventBuilder builder(final GitHubWebhookPersonalAccessTokenRequestDeniedEvent from) {
        return new GitHubWebhookPersonalAccessTokenRequestDeniedEventBuilder()
                .personalAccessTokenRequest(from.personalAccessTokenRequest())
                .organization(from.organization())
                .enterprise(from.enterprise())
                .sender(from.sender())
                .installation(from.installation());
    }

    public GitHubWebhookPersonalAccessTokenRequestDeniedEventBuilder personalAccessTokenRequest(final GitHubWebhookPersonalAccessTokenRequest personalAccessTokenRequest) {
        this.personalAccessTokenRequest = personalAccessTokenRequest;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestDeniedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestDeniedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestDeniedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestDeniedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestDeniedEvent build() {
        return new GitHubWebhookPersonalAccessTokenRequestDeniedEvent(personalAccessTokenRequest, organization, enterprise, sender, installation);
    }
}
