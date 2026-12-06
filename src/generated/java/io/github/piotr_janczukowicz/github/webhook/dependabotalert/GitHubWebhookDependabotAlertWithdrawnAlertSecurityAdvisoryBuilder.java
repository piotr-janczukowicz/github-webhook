package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisoryBuilder {

    private String ghsaId;
    private String cveId;

    private GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisoryBuilder() {}

    public static GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisoryBuilder builder() {
        return new GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisoryBuilder();
    }

    public static GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisoryBuilder builder(final GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisory from) {
        return new GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisoryBuilder()
                .ghsaId(from.ghsaId())
                .cveId(from.cveId());
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisoryBuilder ghsaId(final String ghsaId) {
        this.ghsaId = ghsaId;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisoryBuilder cveId(final String cveId) {
        this.cveId = cveId;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisory build() {
        return new GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisory(ghsaId, cveId);
    }
}
