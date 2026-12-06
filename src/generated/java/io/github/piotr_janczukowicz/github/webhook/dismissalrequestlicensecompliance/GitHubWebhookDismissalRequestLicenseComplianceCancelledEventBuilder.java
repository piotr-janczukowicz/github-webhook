package io.github.piotr_janczukowicz.github.webhook.dismissalrequestlicensecompliance;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDismissalRequestLicenseComplianceCancelledEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookExemptionRequest exemptionRequest;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDismissalRequestLicenseComplianceCancelledEventBuilder() {}

    public static GitHubWebhookDismissalRequestLicenseComplianceCancelledEventBuilder builder() {
        return new GitHubWebhookDismissalRequestLicenseComplianceCancelledEventBuilder();
    }

    public static GitHubWebhookDismissalRequestLicenseComplianceCancelledEventBuilder builder(final GitHubWebhookDismissalRequestLicenseComplianceCancelledEvent from) {
        return new GitHubWebhookDismissalRequestLicenseComplianceCancelledEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .exemptionRequest(from.exemptionRequest())
                .sender(from.sender());
    }

    public GitHubWebhookDismissalRequestLicenseComplianceCancelledEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDismissalRequestLicenseComplianceCancelledEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDismissalRequestLicenseComplianceCancelledEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDismissalRequestLicenseComplianceCancelledEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDismissalRequestLicenseComplianceCancelledEventBuilder exemptionRequest(final GitHubWebhookExemptionRequest exemptionRequest) {
        this.exemptionRequest = exemptionRequest;
        return this;
    }

    public GitHubWebhookDismissalRequestLicenseComplianceCancelledEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDismissalRequestLicenseComplianceCancelledEvent build() {
        return new GitHubWebhookDismissalRequestLicenseComplianceCancelledEvent(enterprise, installation, organization, repository, exemptionRequest, sender);
    }
}
