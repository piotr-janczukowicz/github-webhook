package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;

@Generated
public final class GitHubWebhookSponsorshipEditedChangesBuilder {

    private GitHubWebhookIssuesEditedChangesBody privacyLevel;

    private GitHubWebhookSponsorshipEditedChangesBuilder() {}

    public static GitHubWebhookSponsorshipEditedChangesBuilder builder() {
        return new GitHubWebhookSponsorshipEditedChangesBuilder();
    }

    public static GitHubWebhookSponsorshipEditedChangesBuilder builder(final GitHubWebhookSponsorshipEditedChanges from) {
        return new GitHubWebhookSponsorshipEditedChangesBuilder()
                .privacyLevel(from.privacyLevel());
    }

    public GitHubWebhookSponsorshipEditedChangesBuilder privacyLevel(final GitHubWebhookIssuesEditedChangesBody privacyLevel) {
        this.privacyLevel = privacyLevel;
        return this;
    }

    public GitHubWebhookSponsorshipEditedChanges build() {
        return new GitHubWebhookSponsorshipEditedChanges(privacyLevel);
    }
}
