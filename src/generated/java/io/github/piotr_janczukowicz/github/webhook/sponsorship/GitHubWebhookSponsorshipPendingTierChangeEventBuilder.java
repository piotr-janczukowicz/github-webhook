package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookSponsorshipPendingTierChangeEventBuilder {

    private GitHubWebhookSponsorshipTierChangedChanges changes;
    private Instant effectiveDate;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookSponsorshipEditedSponsorship sponsorship;

    private GitHubWebhookSponsorshipPendingTierChangeEventBuilder() {}

    public static GitHubWebhookSponsorshipPendingTierChangeEventBuilder builder() {
        return new GitHubWebhookSponsorshipPendingTierChangeEventBuilder();
    }

    public static GitHubWebhookSponsorshipPendingTierChangeEventBuilder builder(final GitHubWebhookSponsorshipPendingTierChangeEvent from) {
        return new GitHubWebhookSponsorshipPendingTierChangeEventBuilder()
                .changes(from.changes())
                .effectiveDate(from.effectiveDate())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .sponsorship(from.sponsorship());
    }

    public GitHubWebhookSponsorshipPendingTierChangeEventBuilder changes(final GitHubWebhookSponsorshipTierChangedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookSponsorshipPendingTierChangeEventBuilder effectiveDate(final Instant effectiveDate) {
        this.effectiveDate = effectiveDate;
        return this;
    }

    public GitHubWebhookSponsorshipPendingTierChangeEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSponsorshipPendingTierChangeEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSponsorshipPendingTierChangeEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSponsorshipPendingTierChangeEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSponsorshipPendingTierChangeEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSponsorshipPendingTierChangeEventBuilder sponsorship(final GitHubWebhookSponsorshipEditedSponsorship sponsorship) {
        this.sponsorship = sponsorship;
        return this;
    }

    public GitHubWebhookSponsorshipPendingTierChangeEvent build() {
        return new GitHubWebhookSponsorshipPendingTierChangeEvent(changes, effectiveDate, enterprise, installation, organization, repository, sender, sponsorship);
    }
}
