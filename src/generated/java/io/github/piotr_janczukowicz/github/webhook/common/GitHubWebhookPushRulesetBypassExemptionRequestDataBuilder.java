package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookPushRulesetBypassExemptionRequestDataBuilder {

    private GitHubWebhookPushRulesetBypassExemptionRequestDataType type;
    private List<GitHubWebhookPushRulesetBypassExemptionRequestDataItem> data;

    private GitHubWebhookPushRulesetBypassExemptionRequestDataBuilder() {}

    public static GitHubWebhookPushRulesetBypassExemptionRequestDataBuilder builder() {
        return new GitHubWebhookPushRulesetBypassExemptionRequestDataBuilder();
    }

    public static GitHubWebhookPushRulesetBypassExemptionRequestDataBuilder builder(final GitHubWebhookPushRulesetBypassExemptionRequestData from) {
        return new GitHubWebhookPushRulesetBypassExemptionRequestDataBuilder()
                .type(from.type())
                .data(from.data());
    }

    public GitHubWebhookPushRulesetBypassExemptionRequestDataBuilder type(final GitHubWebhookPushRulesetBypassExemptionRequestDataType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookPushRulesetBypassExemptionRequestDataBuilder data(final List<GitHubWebhookPushRulesetBypassExemptionRequestDataItem> data) {
        this.data = data;
        return this;
    }

    public GitHubWebhookPushRulesetBypassExemptionRequestData build() {
        return new GitHubWebhookPushRulesetBypassExemptionRequestData(type, data);
    }
}
