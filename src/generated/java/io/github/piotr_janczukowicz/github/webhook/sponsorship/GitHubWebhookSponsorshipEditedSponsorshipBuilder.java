package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentReviewApprovedApprover;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookSponsorshipEditedSponsorshipBuilder {

    private Instant createdAt;
    private GitHubWebhookDeploymentReviewApprovedApprover maintainer;
    private String nodeId;
    private String privacyLevel;
    private GitHubWebhookUser sponsor;
    private GitHubWebhookUser sponsorable;
    private GitHubWebhookSponsorshipTier tier;

    private GitHubWebhookSponsorshipEditedSponsorshipBuilder() {}

    public static GitHubWebhookSponsorshipEditedSponsorshipBuilder builder() {
        return new GitHubWebhookSponsorshipEditedSponsorshipBuilder();
    }

    public static GitHubWebhookSponsorshipEditedSponsorshipBuilder builder(final GitHubWebhookSponsorshipEditedSponsorship from) {
        return new GitHubWebhookSponsorshipEditedSponsorshipBuilder()
                .createdAt(from.createdAt())
                .maintainer(from.maintainer())
                .nodeId(from.nodeId())
                .privacyLevel(from.privacyLevel())
                .sponsor(from.sponsor())
                .sponsorable(from.sponsorable())
                .tier(from.tier());
    }

    public GitHubWebhookSponsorshipEditedSponsorshipBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookSponsorshipEditedSponsorshipBuilder maintainer(final GitHubWebhookDeploymentReviewApprovedApprover maintainer) {
        this.maintainer = maintainer;
        return this;
    }

    public GitHubWebhookSponsorshipEditedSponsorshipBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookSponsorshipEditedSponsorshipBuilder privacyLevel(final String privacyLevel) {
        this.privacyLevel = privacyLevel;
        return this;
    }

    public GitHubWebhookSponsorshipEditedSponsorshipBuilder sponsor(final GitHubWebhookUser sponsor) {
        this.sponsor = sponsor;
        return this;
    }

    public GitHubWebhookSponsorshipEditedSponsorshipBuilder sponsorable(final GitHubWebhookUser sponsorable) {
        this.sponsorable = sponsorable;
        return this;
    }

    public GitHubWebhookSponsorshipEditedSponsorshipBuilder tier(final GitHubWebhookSponsorshipTier tier) {
        this.tier = tier;
        return this;
    }

    public GitHubWebhookSponsorshipEditedSponsorship build() {
        return new GitHubWebhookSponsorshipEditedSponsorship(createdAt, maintainer, nodeId, privacyLevel, sponsor, sponsorable, tier);
    }
}
