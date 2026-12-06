package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPersonalAccessTokenRequestApprovedEventBuilder {

    private GitHubWebhookPersonalAccessTokenRequest personalAccessTokenRequest;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookSimpleInstallation installation;

    private GitHubWebhookPersonalAccessTokenRequestApprovedEventBuilder() {}

    public static GitHubWebhookPersonalAccessTokenRequestApprovedEventBuilder builder() {
        return new GitHubWebhookPersonalAccessTokenRequestApprovedEventBuilder();
    }

    public static GitHubWebhookPersonalAccessTokenRequestApprovedEventBuilder builder(final GitHubWebhookPersonalAccessTokenRequestApprovedEvent from) {
        return new GitHubWebhookPersonalAccessTokenRequestApprovedEventBuilder()
                .personalAccessTokenRequest(from.personalAccessTokenRequest())
                .enterprise(from.enterprise())
                .organization(from.organization())
                .sender(from.sender())
                .installation(from.installation());
    }

    public GitHubWebhookPersonalAccessTokenRequestApprovedEventBuilder personalAccessTokenRequest(final GitHubWebhookPersonalAccessTokenRequest personalAccessTokenRequest) {
        this.personalAccessTokenRequest = personalAccessTokenRequest;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestApprovedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestApprovedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestApprovedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestApprovedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestApprovedEvent build() {
        return new GitHubWebhookPersonalAccessTokenRequestApprovedEvent(personalAccessTokenRequest, enterprise, organization, sender, installation);
    }
}
