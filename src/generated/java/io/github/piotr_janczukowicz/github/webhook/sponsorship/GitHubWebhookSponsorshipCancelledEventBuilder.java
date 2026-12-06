package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSponsorshipCancelledEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookSponsorshipEditedSponsorship sponsorship;

    private GitHubWebhookSponsorshipCancelledEventBuilder() {}

    public static GitHubWebhookSponsorshipCancelledEventBuilder builder() {
        return new GitHubWebhookSponsorshipCancelledEventBuilder();
    }

    public static GitHubWebhookSponsorshipCancelledEventBuilder builder(final GitHubWebhookSponsorshipCancelledEvent from) {
        return new GitHubWebhookSponsorshipCancelledEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .sponsorship(from.sponsorship());
    }

    public GitHubWebhookSponsorshipCancelledEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSponsorshipCancelledEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSponsorshipCancelledEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSponsorshipCancelledEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSponsorshipCancelledEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSponsorshipCancelledEventBuilder sponsorship(final GitHubWebhookSponsorshipEditedSponsorship sponsorship) {
        this.sponsorship = sponsorship;
        return this;
    }

    public GitHubWebhookSponsorshipCancelledEvent build() {
        return new GitHubWebhookSponsorshipCancelledEvent(enterprise, installation, organization, repository, sender, sponsorship);
    }
}
