package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookSponsorshipPendingCancellationEventBuilder {

    private Instant effectiveDate;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookSponsorshipEditedSponsorship sponsorship;

    private GitHubWebhookSponsorshipPendingCancellationEventBuilder() {}

    public static GitHubWebhookSponsorshipPendingCancellationEventBuilder builder() {
        return new GitHubWebhookSponsorshipPendingCancellationEventBuilder();
    }

    public static GitHubWebhookSponsorshipPendingCancellationEventBuilder builder(final GitHubWebhookSponsorshipPendingCancellationEvent from) {
        return new GitHubWebhookSponsorshipPendingCancellationEventBuilder()
                .effectiveDate(from.effectiveDate())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .sponsorship(from.sponsorship());
    }

    public GitHubWebhookSponsorshipPendingCancellationEventBuilder effectiveDate(final Instant effectiveDate) {
        this.effectiveDate = effectiveDate;
        return this;
    }

    public GitHubWebhookSponsorshipPendingCancellationEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSponsorshipPendingCancellationEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSponsorshipPendingCancellationEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSponsorshipPendingCancellationEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSponsorshipPendingCancellationEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSponsorshipPendingCancellationEventBuilder sponsorship(final GitHubWebhookSponsorshipEditedSponsorship sponsorship) {
        this.sponsorship = sponsorship;
        return this;
    }

    public GitHubWebhookSponsorshipPendingCancellationEvent build() {
        return new GitHubWebhookSponsorshipPendingCancellationEvent(effectiveDate, enterprise, installation, organization, repository, sender, sponsorship);
    }
}
