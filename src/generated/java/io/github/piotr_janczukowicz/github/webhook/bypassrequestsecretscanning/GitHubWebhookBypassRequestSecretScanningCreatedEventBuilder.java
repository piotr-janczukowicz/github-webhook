package io.github.piotr_janczukowicz.github.webhook.bypassrequestsecretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookBypassRequestSecretScanningCreatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookExemptionRequest exemptionRequest;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookBypassRequestSecretScanningCreatedEventBuilder() {}

    public static GitHubWebhookBypassRequestSecretScanningCreatedEventBuilder builder() {
        return new GitHubWebhookBypassRequestSecretScanningCreatedEventBuilder();
    }

    public static GitHubWebhookBypassRequestSecretScanningCreatedEventBuilder builder(final GitHubWebhookBypassRequestSecretScanningCreatedEvent from) {
        return new GitHubWebhookBypassRequestSecretScanningCreatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .exemptionRequest(from.exemptionRequest())
                .sender(from.sender());
    }

    public GitHubWebhookBypassRequestSecretScanningCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookBypassRequestSecretScanningCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookBypassRequestSecretScanningCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookBypassRequestSecretScanningCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookBypassRequestSecretScanningCreatedEventBuilder exemptionRequest(final GitHubWebhookExemptionRequest exemptionRequest) {
        this.exemptionRequest = exemptionRequest;
        return this;
    }

    public GitHubWebhookBypassRequestSecretScanningCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookBypassRequestSecretScanningCreatedEvent build() {
        return new GitHubWebhookBypassRequestSecretScanningCreatedEvent(enterprise, installation, organization, repository, exemptionRequest, sender);
    }
}
