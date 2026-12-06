package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPushRulesetBypassExemptionRequestDataItemBuilder {

    private Long rulesetId;
    private String rulesetName;
    private Integer totalViolations;
    private String ruleType;

    private GitHubWebhookPushRulesetBypassExemptionRequestDataItemBuilder() {}

    public static GitHubWebhookPushRulesetBypassExemptionRequestDataItemBuilder builder() {
        return new GitHubWebhookPushRulesetBypassExemptionRequestDataItemBuilder();
    }

    public static GitHubWebhookPushRulesetBypassExemptionRequestDataItemBuilder builder(final GitHubWebhookPushRulesetBypassExemptionRequestDataItem from) {
        return new GitHubWebhookPushRulesetBypassExemptionRequestDataItemBuilder()
                .rulesetId(from.rulesetId())
                .rulesetName(from.rulesetName())
                .totalViolations(from.totalViolations())
                .ruleType(from.ruleType());
    }

    public GitHubWebhookPushRulesetBypassExemptionRequestDataItemBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubWebhookPushRulesetBypassExemptionRequestDataItemBuilder rulesetName(final String rulesetName) {
        this.rulesetName = rulesetName;
        return this;
    }

    public GitHubWebhookPushRulesetBypassExemptionRequestDataItemBuilder totalViolations(final Integer totalViolations) {
        this.totalViolations = totalViolations;
        return this;
    }

    public GitHubWebhookPushRulesetBypassExemptionRequestDataItemBuilder ruleType(final String ruleType) {
        this.ruleType = ruleType;
        return this;
    }

    public GitHubWebhookPushRulesetBypassExemptionRequestDataItem build() {
        return new GitHubWebhookPushRulesetBypassExemptionRequestDataItem(rulesetId, rulesetName, totalViolations, ruleType);
    }
}
