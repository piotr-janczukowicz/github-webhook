package io.github.piotr_janczukowicz.github.webhook.dismissalrequestsecretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDismissalRequestSecretScanningCreatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookExemptionRequest exemptionRequest;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDismissalRequestSecretScanningCreatedEventBuilder() {}

    public static GitHubWebhookDismissalRequestSecretScanningCreatedEventBuilder builder() {
        return new GitHubWebhookDismissalRequestSecretScanningCreatedEventBuilder();
    }

    public static GitHubWebhookDismissalRequestSecretScanningCreatedEventBuilder builder(final GitHubWebhookDismissalRequestSecretScanningCreatedEvent from) {
        return new GitHubWebhookDismissalRequestSecretScanningCreatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .exemptionRequest(from.exemptionRequest())
                .sender(from.sender());
    }

    public GitHubWebhookDismissalRequestSecretScanningCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDismissalRequestSecretScanningCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDismissalRequestSecretScanningCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDismissalRequestSecretScanningCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDismissalRequestSecretScanningCreatedEventBuilder exemptionRequest(final GitHubWebhookExemptionRequest exemptionRequest) {
        this.exemptionRequest = exemptionRequest;
        return this;
    }

    public GitHubWebhookDismissalRequestSecretScanningCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDismissalRequestSecretScanningCreatedEvent build() {
        return new GitHubWebhookDismissalRequestSecretScanningCreatedEvent(enterprise, installation, organization, repository, exemptionRequest, sender);
    }
}
