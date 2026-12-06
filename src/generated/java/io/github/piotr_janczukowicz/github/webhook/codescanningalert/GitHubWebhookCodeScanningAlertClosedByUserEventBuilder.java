package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCodeScanningAlertClosedByUserEventBuilder {

    private GitHubWebhookCodeScanningAlertClosedByUserAlert alert;
    private String commitOid;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private String ref;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCodeScanningAlertClosedByUserEventBuilder() {}

    public static GitHubWebhookCodeScanningAlertClosedByUserEventBuilder builder() {
        return new GitHubWebhookCodeScanningAlertClosedByUserEventBuilder();
    }

    public static GitHubWebhookCodeScanningAlertClosedByUserEventBuilder builder(final GitHubWebhookCodeScanningAlertClosedByUserEvent from) {
        return new GitHubWebhookCodeScanningAlertClosedByUserEventBuilder()
                .alert(from.alert())
                .commitOid(from.commitOid())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .ref(from.ref())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookCodeScanningAlertClosedByUserEventBuilder alert(final GitHubWebhookCodeScanningAlertClosedByUserAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserEventBuilder commitOid(final String commitOid) {
        this.commitOid = commitOid;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserEvent build() {
        return new GitHubWebhookCodeScanningAlertClosedByUserEvent(alert, commitOid, enterprise, installation, organization, ref, repository, sender);
    }
}
