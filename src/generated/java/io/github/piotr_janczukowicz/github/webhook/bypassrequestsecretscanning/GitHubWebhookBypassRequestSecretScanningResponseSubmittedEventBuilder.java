package io.github.piotr_janczukowicz.github.webhook.bypassrequestsecretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionResponse;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookBypassRequestSecretScanningResponseSubmittedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookExemptionRequest exemptionRequest;
    private GitHubWebhookExemptionResponse exemptionResponse;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookBypassRequestSecretScanningResponseSubmittedEventBuilder() {}

    public static GitHubWebhookBypassRequestSecretScanningResponseSubmittedEventBuilder builder() {
        return new GitHubWebhookBypassRequestSecretScanningResponseSubmittedEventBuilder();
    }

    public static GitHubWebhookBypassRequestSecretScanningResponseSubmittedEventBuilder builder(final GitHubWebhookBypassRequestSecretScanningResponseSubmittedEvent from) {
        return new GitHubWebhookBypassRequestSecretScanningResponseSubmittedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .exemptionRequest(from.exemptionRequest())
                .exemptionResponse(from.exemptionResponse())
                .sender(from.sender());
    }

    public GitHubWebhookBypassRequestSecretScanningResponseSubmittedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookBypassRequestSecretScanningResponseSubmittedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookBypassRequestSecretScanningResponseSubmittedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookBypassRequestSecretScanningResponseSubmittedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookBypassRequestSecretScanningResponseSubmittedEventBuilder exemptionRequest(final GitHubWebhookExemptionRequest exemptionRequest) {
        this.exemptionRequest = exemptionRequest;
        return this;
    }

    public GitHubWebhookBypassRequestSecretScanningResponseSubmittedEventBuilder exemptionResponse(final GitHubWebhookExemptionResponse exemptionResponse) {
        this.exemptionResponse = exemptionResponse;
        return this;
    }

    public GitHubWebhookBypassRequestSecretScanningResponseSubmittedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookBypassRequestSecretScanningResponseSubmittedEvent build() {
        return new GitHubWebhookBypassRequestSecretScanningResponseSubmittedEvent(enterprise, installation, organization, repository, exemptionRequest, exemptionResponse, sender);
    }
}
