package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder {

    private GitHubWebhookCodeScanningAlertReopenedByUserAlert alert;
    private String commitOid;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private String ref;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder() {}

    public static GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder builder() {
        return new GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder();
    }

    public static GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder builder(final GitHubWebhookCodeScanningAlertReopenedByUserEvent from) {
        return new GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder()
                .alert(from.alert())
                .commitOid(from.commitOid())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .ref(from.ref())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder alert(final GitHubWebhookCodeScanningAlertReopenedByUserAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder commitOid(final String commitOid) {
        this.commitOid = commitOid;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserEvent build() {
        return new GitHubWebhookCodeScanningAlertReopenedByUserEvent(alert, commitOid, enterprise, installation, organization, ref, repository, sender);
    }
}
