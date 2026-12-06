package io.github.piotr_janczukowicz.github.webhook.projectsv2statusupdate;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDateBuilder {

    private LocalDate from;
    private LocalDate to;

    private GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDateBuilder() {}

    public static GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDateBuilder builder() {
        return new GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDateBuilder();
    }

    public static GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDateBuilder builder(final GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDate source) {
        return new GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDateBuilder()
                .from(source.from())
                .to(source.to());
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDateBuilder from(final LocalDate from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDateBuilder to(final LocalDate to) {
        this.to = to;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDate build() {
        return new GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDate(from, to);
    }
}
