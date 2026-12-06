package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubWebhookProjectsV2IterationSettingBuilder {

    private String id;
    private String title;
    private String titleHtml;
    private Double duration;
    private LocalDate startDate;
    private Boolean completed;

    private GitHubWebhookProjectsV2IterationSettingBuilder() {}

    public static GitHubWebhookProjectsV2IterationSettingBuilder builder() {
        return new GitHubWebhookProjectsV2IterationSettingBuilder();
    }

    public static GitHubWebhookProjectsV2IterationSettingBuilder builder(final GitHubWebhookProjectsV2IterationSetting from) {
        return new GitHubWebhookProjectsV2IterationSettingBuilder()
                .id(from.id())
                .title(from.title())
                .titleHtml(from.titleHtml())
                .duration(from.duration())
                .startDate(from.startDate())
                .completed(from.completed());
    }

    public GitHubWebhookProjectsV2IterationSettingBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookProjectsV2IterationSettingBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookProjectsV2IterationSettingBuilder titleHtml(final String titleHtml) {
        this.titleHtml = titleHtml;
        return this;
    }

    public GitHubWebhookProjectsV2IterationSettingBuilder duration(final Double duration) {
        this.duration = duration;
        return this;
    }

    public GitHubWebhookProjectsV2IterationSettingBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitHubWebhookProjectsV2IterationSettingBuilder completed(final Boolean completed) {
        this.completed = completed;
        return this;
    }

    public GitHubWebhookProjectsV2IterationSetting build() {
        return new GitHubWebhookProjectsV2IterationSetting(id, title, titleHtml, duration, startDate, completed);
    }
}
