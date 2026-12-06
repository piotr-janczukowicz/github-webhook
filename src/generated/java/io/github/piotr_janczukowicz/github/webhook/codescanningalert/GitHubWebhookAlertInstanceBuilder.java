package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookAlertInstanceBuilder {

    private String analysisKey;
    private String category;
    private List<String> classifications;
    private String commitSha;
    private String environment;
    private GitHubWebhookAlertInstanceLocation location;
    private GitHubWebhookAlertInstanceMessage message;
    private String ref;
    private GitHubWebhookAlertInstanceState state;

    private GitHubWebhookAlertInstanceBuilder() {}

    public static GitHubWebhookAlertInstanceBuilder builder() {
        return new GitHubWebhookAlertInstanceBuilder();
    }

    public static GitHubWebhookAlertInstanceBuilder builder(final GitHubWebhookAlertInstance from) {
        return new GitHubWebhookAlertInstanceBuilder()
                .analysisKey(from.analysisKey())
                .category(from.category())
                .classifications(from.classifications())
                .commitSha(from.commitSha())
                .environment(from.environment())
                .location(from.location())
                .message(from.message())
                .ref(from.ref())
                .state(from.state());
    }

    public GitHubWebhookAlertInstanceBuilder analysisKey(final String analysisKey) {
        this.analysisKey = analysisKey;
        return this;
    }

    public GitHubWebhookAlertInstanceBuilder category(final String category) {
        this.category = category;
        return this;
    }

    public GitHubWebhookAlertInstanceBuilder classifications(final List<String> classifications) {
        this.classifications = classifications;
        return this;
    }

    public GitHubWebhookAlertInstanceBuilder commitSha(final String commitSha) {
        this.commitSha = commitSha;
        return this;
    }

    public GitHubWebhookAlertInstanceBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubWebhookAlertInstanceBuilder location(final GitHubWebhookAlertInstanceLocation location) {
        this.location = location;
        return this;
    }

    public GitHubWebhookAlertInstanceBuilder message(final GitHubWebhookAlertInstanceMessage message) {
        this.message = message;
        return this;
    }

    public GitHubWebhookAlertInstanceBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookAlertInstanceBuilder state(final GitHubWebhookAlertInstanceState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookAlertInstance build() {
        return new GitHubWebhookAlertInstance(analysisKey, category, classifications, commitSha, environment, location, message, ref, state);
    }
}
