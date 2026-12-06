package io.github.piotr_janczukowicz.github.webhook.dismissalrequestdependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionResponse;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDismissalRequestDependabotResponseSubmittedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookExemptionRequest exemptionRequest;
    private GitHubWebhookExemptionResponse exemptionResponse;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDismissalRequestDependabotResponseSubmittedEventBuilder() {}

    public static GitHubWebhookDismissalRequestDependabotResponseSubmittedEventBuilder builder() {
        return new GitHubWebhookDismissalRequestDependabotResponseSubmittedEventBuilder();
    }

    public static GitHubWebhookDismissalRequestDependabotResponseSubmittedEventBuilder builder(final GitHubWebhookDismissalRequestDependabotResponseSubmittedEvent from) {
        return new GitHubWebhookDismissalRequestDependabotResponseSubmittedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .exemptionRequest(from.exemptionRequest())
                .exemptionResponse(from.exemptionResponse())
                .sender(from.sender());
    }

    public GitHubWebhookDismissalRequestDependabotResponseSubmittedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDismissalRequestDependabotResponseSubmittedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDismissalRequestDependabotResponseSubmittedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDismissalRequestDependabotResponseSubmittedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDismissalRequestDependabotResponseSubmittedEventBuilder exemptionRequest(final GitHubWebhookExemptionRequest exemptionRequest) {
        this.exemptionRequest = exemptionRequest;
        return this;
    }

    public GitHubWebhookDismissalRequestDependabotResponseSubmittedEventBuilder exemptionResponse(final GitHubWebhookExemptionResponse exemptionResponse) {
        this.exemptionResponse = exemptionResponse;
        return this;
    }

    public GitHubWebhookDismissalRequestDependabotResponseSubmittedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDismissalRequestDependabotResponseSubmittedEvent build() {
        return new GitHubWebhookDismissalRequestDependabotResponseSubmittedEvent(enterprise, installation, organization, repository, exemptionRequest, exemptionResponse, sender);
    }
}
