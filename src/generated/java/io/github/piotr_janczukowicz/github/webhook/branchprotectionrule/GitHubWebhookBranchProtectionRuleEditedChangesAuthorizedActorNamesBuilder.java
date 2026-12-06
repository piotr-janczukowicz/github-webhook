package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNamesBuilder {

    private List<String> from;

    private GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNamesBuilder() {}

    public static GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNamesBuilder builder() {
        return new GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNamesBuilder();
    }

    public static GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNamesBuilder builder(final GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNames source) {
        return new GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNamesBuilder()
                .from(source.from());
    }

    public GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNamesBuilder from(final List<String> from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNames build() {
        return new GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNames(from);
    }
}
