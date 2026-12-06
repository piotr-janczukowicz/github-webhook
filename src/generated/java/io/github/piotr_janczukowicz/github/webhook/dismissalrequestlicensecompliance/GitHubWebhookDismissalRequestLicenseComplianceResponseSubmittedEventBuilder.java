package io.github.piotr_janczukowicz.github.webhook.dismissalrequestlicensecompliance;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionResponse;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookExemptionRequest exemptionRequest;
    private GitHubWebhookExemptionResponse exemptionResponse;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder() {}

    public static GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder builder() {
        return new GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder();
    }

    public static GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder builder(final GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEvent from) {
        return new GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .exemptionRequest(from.exemptionRequest())
                .exemptionResponse(from.exemptionResponse())
                .sender(from.sender());
    }

    public GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder exemptionRequest(final GitHubWebhookExemptionRequest exemptionRequest) {
        this.exemptionRequest = exemptionRequest;
        return this;
    }

    public GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder exemptionResponse(final GitHubWebhookExemptionResponse exemptionResponse) {
        this.exemptionResponse = exemptionResponse;
        return this;
    }

    public GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEvent build() {
        return new GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEvent(enterprise, installation, organization, repository, exemptionRequest, exemptionResponse, sender);
    }
}
