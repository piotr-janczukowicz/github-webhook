package io.github.piotr_janczukowicz.github.webhook.securityandanalysis;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSecurityAndAnalysisEventBuilder {

    private GitHubWebhookSecurityAndAnalysisChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookFullRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSecurityAndAnalysisEventBuilder() {}

    public static GitHubWebhookSecurityAndAnalysisEventBuilder builder() {
        return new GitHubWebhookSecurityAndAnalysisEventBuilder();
    }

    public static GitHubWebhookSecurityAndAnalysisEventBuilder builder(final GitHubWebhookSecurityAndAnalysisEvent from) {
        return new GitHubWebhookSecurityAndAnalysisEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookSecurityAndAnalysisEventBuilder changes(final GitHubWebhookSecurityAndAnalysisChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookSecurityAndAnalysisEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSecurityAndAnalysisEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSecurityAndAnalysisEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSecurityAndAnalysisEventBuilder repository(final GitHubWebhookFullRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSecurityAndAnalysisEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSecurityAndAnalysisEvent build() {
        return new GitHubWebhookSecurityAndAnalysisEvent(changes, enterprise, installation, organization, repository, sender);
    }
}
