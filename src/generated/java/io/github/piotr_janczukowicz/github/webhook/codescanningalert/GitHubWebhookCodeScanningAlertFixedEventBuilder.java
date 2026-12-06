package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCodeScanningAlertFixedEventBuilder {

    private GitHubWebhookCodeScanningAlertFixedAlert alert;
    private String commitOid;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private String ref;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCodeScanningAlertFixedEventBuilder() {}

    public static GitHubWebhookCodeScanningAlertFixedEventBuilder builder() {
        return new GitHubWebhookCodeScanningAlertFixedEventBuilder();
    }

    public static GitHubWebhookCodeScanningAlertFixedEventBuilder builder(final GitHubWebhookCodeScanningAlertFixedEvent from) {
        return new GitHubWebhookCodeScanningAlertFixedEventBuilder()
                .alert(from.alert())
                .commitOid(from.commitOid())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .ref(from.ref())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookCodeScanningAlertFixedEventBuilder alert(final GitHubWebhookCodeScanningAlertFixedAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedEventBuilder commitOid(final String commitOid) {
        this.commitOid = commitOid;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedEvent build() {
        return new GitHubWebhookCodeScanningAlertFixedEvent(alert, commitOid, enterprise, installation, organization, ref, repository, sender);
    }
}
