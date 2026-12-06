package io.github.piotr_janczukowicz.github.webhook.exemptionrequestpushruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookExemptionRequestPushRulesetCancelledEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookExemptionRequest exemptionRequest;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookExemptionRequestPushRulesetCancelledEventBuilder() {}

    public static GitHubWebhookExemptionRequestPushRulesetCancelledEventBuilder builder() {
        return new GitHubWebhookExemptionRequestPushRulesetCancelledEventBuilder();
    }

    public static GitHubWebhookExemptionRequestPushRulesetCancelledEventBuilder builder(final GitHubWebhookExemptionRequestPushRulesetCancelledEvent from) {
        return new GitHubWebhookExemptionRequestPushRulesetCancelledEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .exemptionRequest(from.exemptionRequest())
                .sender(from.sender());
    }

    public GitHubWebhookExemptionRequestPushRulesetCancelledEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookExemptionRequestPushRulesetCancelledEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookExemptionRequestPushRulesetCancelledEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookExemptionRequestPushRulesetCancelledEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookExemptionRequestPushRulesetCancelledEventBuilder exemptionRequest(final GitHubWebhookExemptionRequest exemptionRequest) {
        this.exemptionRequest = exemptionRequest;
        return this;
    }

    public GitHubWebhookExemptionRequestPushRulesetCancelledEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookExemptionRequestPushRulesetCancelledEvent build() {
        return new GitHubWebhookExemptionRequestPushRulesetCancelledEvent(enterprise, installation, organization, repository, exemptionRequest, sender);
    }
}
