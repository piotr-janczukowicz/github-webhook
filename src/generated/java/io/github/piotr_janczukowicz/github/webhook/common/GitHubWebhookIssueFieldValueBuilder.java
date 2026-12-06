package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookIssueFieldValueBuilder {

    private long issueFieldId;
    private String issueFieldName;
    private String nodeId;
    private GitHubWebhookIssueFieldValueDataType dataType;
    private GitHubWebhookIssueFieldValueValue value;
    private GitHubWebhookIssueFieldValueMultiSelectOption singleSelectOption;
    private List<GitHubWebhookIssueFieldValueMultiSelectOption> multiSelectOptions;

    private GitHubWebhookIssueFieldValueBuilder() {}

    public static GitHubWebhookIssueFieldValueBuilder builder() {
        return new GitHubWebhookIssueFieldValueBuilder();
    }

    public static GitHubWebhookIssueFieldValueBuilder builder(final GitHubWebhookIssueFieldValue from) {
        return new GitHubWebhookIssueFieldValueBuilder()
                .issueFieldId(from.issueFieldId())
                .issueFieldName(from.issueFieldName())
                .nodeId(from.nodeId())
                .dataType(from.dataType())
                .value(from.value())
                .singleSelectOption(from.singleSelectOption())
                .multiSelectOptions(from.multiSelectOptions());
    }

    public GitHubWebhookIssueFieldValueBuilder issueFieldId(final long issueFieldId) {
        this.issueFieldId = issueFieldId;
        return this;
    }

    public GitHubWebhookIssueFieldValueBuilder issueFieldName(final String issueFieldName) {
        this.issueFieldName = issueFieldName;
        return this;
    }

    public GitHubWebhookIssueFieldValueBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssueFieldValueBuilder dataType(final GitHubWebhookIssueFieldValueDataType dataType) {
        this.dataType = dataType;
        return this;
    }

    public GitHubWebhookIssueFieldValueBuilder value(final GitHubWebhookIssueFieldValueValue value) {
        this.value = value;
        return this;
    }

    public GitHubWebhookIssueFieldValueBuilder singleSelectOption(final GitHubWebhookIssueFieldValueMultiSelectOption singleSelectOption) {
        this.singleSelectOption = singleSelectOption;
        return this;
    }

    public GitHubWebhookIssueFieldValueBuilder multiSelectOptions(final List<GitHubWebhookIssueFieldValueMultiSelectOption> multiSelectOptions) {
        this.multiSelectOptions = multiSelectOptions;
        return this;
    }

    public GitHubWebhookIssueFieldValue build() {
        return new GitHubWebhookIssueFieldValue(issueFieldId, issueFieldName, nodeId, dataType, value, singleSelectOption, multiSelectOptions);
    }
}
