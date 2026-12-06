package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesBuilder {

    private GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3 cvssV3;
    private GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3 cvssV4;

    private GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesBuilder() {}

    public static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesBuilder builder() {
        return new GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesBuilder();
    }

    public static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesBuilder builder(final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities from) {
        return new GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesBuilder()
                .cvssV3(from.cvssV3())
                .cvssV4(from.cvssV4());
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesBuilder cvssV3(final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3 cvssV3) {
        this.cvssV3 = cvssV3;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesBuilder cvssV4(final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3 cvssV4) {
        this.cvssV4 = cvssV4;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities build() {
        return new GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities(cvssV3, cvssV4);
    }
}
