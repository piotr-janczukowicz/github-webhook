package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCodeScanningAlertCreatedEventBuilder {

    private GitHubWebhookCodeScanningAlertCreatedAlert alert;
    private String commitOid;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private String ref;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCodeScanningAlertCreatedEventBuilder() {}

    public static GitHubWebhookCodeScanningAlertCreatedEventBuilder builder() {
        return new GitHubWebhookCodeScanningAlertCreatedEventBuilder();
    }

    public static GitHubWebhookCodeScanningAlertCreatedEventBuilder builder(final GitHubWebhookCodeScanningAlertCreatedEvent from) {
        return new GitHubWebhookCodeScanningAlertCreatedEventBuilder()
                .alert(from.alert())
                .commitOid(from.commitOid())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .ref(from.ref())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookCodeScanningAlertCreatedEventBuilder alert(final GitHubWebhookCodeScanningAlertCreatedAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedEventBuilder commitOid(final String commitOid) {
        this.commitOid = commitOid;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedEvent build() {
        return new GitHubWebhookCodeScanningAlertCreatedEvent(alert, commitOid, enterprise, installation, organization, ref, repository, sender);
    }
}
