package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueFieldValueValue;
import java.util.List;

@Generated
public final class GitHubWebhookIssuesFieldAddedIssueFieldValueBuilder {

    private long id;
    private GitHubWebhookIssueFieldValueValue value;
    private Long valueId;
    private GitHubWebhookIssuesFieldAddedIssueFieldValueOption option;
    private List<Long> valueIds;
    private List<GitHubWebhookIssuesFieldAddedIssueFieldValueOption> options;

    private GitHubWebhookIssuesFieldAddedIssueFieldValueBuilder() {}

    public static GitHubWebhookIssuesFieldAddedIssueFieldValueBuilder builder() {
        return new GitHubWebhookIssuesFieldAddedIssueFieldValueBuilder();
    }

    public static GitHubWebhookIssuesFieldAddedIssueFieldValueBuilder builder(final GitHubWebhookIssuesFieldAddedIssueFieldValue from) {
        return new GitHubWebhookIssuesFieldAddedIssueFieldValueBuilder()
                .id(from.id())
                .value(from.value())
                .valueId(from.valueId())
                .option(from.option())
                .valueIds(from.valueIds())
                .options(from.options());
    }

    public GitHubWebhookIssuesFieldAddedIssueFieldValueBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedIssueFieldValueBuilder value(final GitHubWebhookIssueFieldValueValue value) {
        this.value = value;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedIssueFieldValueBuilder valueId(final Long valueId) {
        this.valueId = valueId;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedIssueFieldValueBuilder option(final GitHubWebhookIssuesFieldAddedIssueFieldValueOption option) {
        this.option = option;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedIssueFieldValueBuilder valueIds(final List<Long> valueIds) {
        this.valueIds = valueIds;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedIssueFieldValueBuilder options(final List<GitHubWebhookIssuesFieldAddedIssueFieldValueOption> options) {
        this.options = options;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedIssueFieldValue build() {
        return new GitHubWebhookIssuesFieldAddedIssueFieldValue(id, value, valueId, option, valueIds, options);
    }
}
