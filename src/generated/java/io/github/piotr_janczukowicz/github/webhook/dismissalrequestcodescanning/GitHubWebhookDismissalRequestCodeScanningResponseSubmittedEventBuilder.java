package io.github.piotr_janczukowicz.github.webhook.dismissalrequestcodescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionResponse;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookExemptionRequest exemptionRequest;
    private GitHubWebhookExemptionResponse exemptionResponse;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEventBuilder() {}

    public static GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEventBuilder builder() {
        return new GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEventBuilder();
    }

    public static GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEventBuilder builder(final GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEvent from) {
        return new GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .exemptionRequest(from.exemptionRequest())
                .exemptionResponse(from.exemptionResponse())
                .sender(from.sender());
    }

    public GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEventBuilder exemptionRequest(final GitHubWebhookExemptionRequest exemptionRequest) {
        this.exemptionRequest = exemptionRequest;
        return this;
    }

    public GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEventBuilder exemptionResponse(final GitHubWebhookExemptionResponse exemptionResponse) {
        this.exemptionResponse = exemptionResponse;
        return this;
    }

    public GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEvent build() {
        return new GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEvent(enterprise, installation, organization, repository, exemptionRequest, exemptionResponse, sender);
    }
}
