package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSponsorshipCreatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookSponsorshipEditedSponsorship sponsorship;

    private GitHubWebhookSponsorshipCreatedEventBuilder() {}

    public static GitHubWebhookSponsorshipCreatedEventBuilder builder() {
        return new GitHubWebhookSponsorshipCreatedEventBuilder();
    }

    public static GitHubWebhookSponsorshipCreatedEventBuilder builder(final GitHubWebhookSponsorshipCreatedEvent from) {
        return new GitHubWebhookSponsorshipCreatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .sponsorship(from.sponsorship());
    }

    public GitHubWebhookSponsorshipCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSponsorshipCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSponsorshipCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSponsorshipCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSponsorshipCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSponsorshipCreatedEventBuilder sponsorship(final GitHubWebhookSponsorshipEditedSponsorship sponsorship) {
        this.sponsorship = sponsorship;
        return this;
    }

    public GitHubWebhookSponsorshipCreatedEvent build() {
        return new GitHubWebhookSponsorshipCreatedEvent(enterprise, installation, organization, repository, sender, sponsorship);
    }
}
