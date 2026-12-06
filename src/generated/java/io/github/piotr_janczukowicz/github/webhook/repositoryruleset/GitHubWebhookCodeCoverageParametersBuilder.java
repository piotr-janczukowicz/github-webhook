package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCodeCoverageParametersBuilder {

    private Double maxCoverageDrop;
    private Double minimumCoverage;

    private GitHubWebhookCodeCoverageParametersBuilder() {}

    public static GitHubWebhookCodeCoverageParametersBuilder builder() {
        return new GitHubWebhookCodeCoverageParametersBuilder();
    }

    public static GitHubWebhookCodeCoverageParametersBuilder builder(final GitHubWebhookCodeCoverageParameters from) {
        return new GitHubWebhookCodeCoverageParametersBuilder()
                .maxCoverageDrop(from.maxCoverageDrop())
                .minimumCoverage(from.minimumCoverage());
    }

    public GitHubWebhookCodeCoverageParametersBuilder maxCoverageDrop(final Double maxCoverageDrop) {
        this.maxCoverageDrop = maxCoverageDrop;
        return this;
    }

    public GitHubWebhookCodeCoverageParametersBuilder minimumCoverage(final Double minimumCoverage) {
        this.minimumCoverage = minimumCoverage;
        return this;
    }

    public GitHubWebhookCodeCoverageParameters build() {
        return new GitHubWebhookCodeCoverageParameters(maxCoverageDrop, minimumCoverage);
    }
}
