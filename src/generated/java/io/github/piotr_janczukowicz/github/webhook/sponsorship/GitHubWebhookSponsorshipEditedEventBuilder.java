package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSponsorshipEditedEventBuilder {

    private GitHubWebhookSponsorshipEditedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookSponsorshipEditedSponsorship sponsorship;

    private GitHubWebhookSponsorshipEditedEventBuilder() {}

    public static GitHubWebhookSponsorshipEditedEventBuilder builder() {
        return new GitHubWebhookSponsorshipEditedEventBuilder();
    }

    public static GitHubWebhookSponsorshipEditedEventBuilder builder(final GitHubWebhookSponsorshipEditedEvent from) {
        return new GitHubWebhookSponsorshipEditedEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .sponsorship(from.sponsorship());
    }

    public GitHubWebhookSponsorshipEditedEventBuilder changes(final GitHubWebhookSponsorshipEditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookSponsorshipEditedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSponsorshipEditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSponsorshipEditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSponsorshipEditedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSponsorshipEditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSponsorshipEditedEventBuilder sponsorship(final GitHubWebhookSponsorshipEditedSponsorship sponsorship) {
        this.sponsorship = sponsorship;
        return this;
    }

    public GitHubWebhookSponsorshipEditedEvent build() {
        return new GitHubWebhookSponsorshipEditedEvent(changes, enterprise, installation, organization, repository, sender, sponsorship);
    }
}
