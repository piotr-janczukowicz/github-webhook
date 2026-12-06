package io.github.piotr_janczukowicz.github.webhook.dismissalrequestsecretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionResponse;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookExemptionRequest exemptionRequest;
    private GitHubWebhookExemptionResponse exemptionResponse;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEventBuilder() {}

    public static GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEventBuilder builder() {
        return new GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEventBuilder();
    }

    public static GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEventBuilder builder(final GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEvent from) {
        return new GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .exemptionRequest(from.exemptionRequest())
                .exemptionResponse(from.exemptionResponse())
                .sender(from.sender());
    }

    public GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEventBuilder exemptionRequest(final GitHubWebhookExemptionRequest exemptionRequest) {
        this.exemptionRequest = exemptionRequest;
        return this;
    }

    public GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEventBuilder exemptionResponse(final GitHubWebhookExemptionResponse exemptionResponse) {
        this.exemptionResponse = exemptionResponse;
        return this;
    }

    public GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEvent build() {
        return new GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEvent(enterprise, installation, organization, repository, exemptionRequest, exemptionResponse, sender);
    }
}
