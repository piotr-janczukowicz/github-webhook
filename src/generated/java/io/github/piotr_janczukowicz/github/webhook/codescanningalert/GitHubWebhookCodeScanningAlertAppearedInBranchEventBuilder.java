package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder {

    private GitHubWebhookCodeScanningAlertAppearedInBranchAlert alert;
    private String commitOid;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private String ref;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder() {}

    public static GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder builder() {
        return new GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder();
    }

    public static GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder builder(final GitHubWebhookCodeScanningAlertAppearedInBranchEvent from) {
        return new GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder()
                .alert(from.alert())
                .commitOid(from.commitOid())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .ref(from.ref())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder alert(final GitHubWebhookCodeScanningAlertAppearedInBranchAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder commitOid(final String commitOid) {
        this.commitOid = commitOid;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchEvent build() {
        return new GitHubWebhookCodeScanningAlertAppearedInBranchEvent(alert, commitOid, enterprise, installation, organization, ref, repository, sender);
    }
}
