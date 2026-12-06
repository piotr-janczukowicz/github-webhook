package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookDependabotAlertFixedAlertBuilder {

    private int number;
    private GitHubWebhookDependabotAlertFixedAlertState state;
    private GitHubWebhookDependabotAlertFixedAlertDependency dependency;
    private GitHubWebhookDependabotAlertFixedAlertSecurityAdvisory securityAdvisory;
    private GitHubWebhookDependabotAlertFixedAlertSecurityVulnerability securityVulnerability;
    private String url;
    private String htmlUrl;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant dismissedAt;
    private GitHubWebhookSimpleUser dismissedBy;
    private GitHubWebhookDependabotAlertFixedAlertDismissedReason dismissedReason;
    private String dismissedComment;
    private Instant fixedAt;
    private Instant autoDismissedAt;
    private GitHubWebhookDependabotAlertDismissalRequest dismissalRequest;
    private List<GitHubWebhookSimpleUser> assignees;
    private GitHubWebhookDependabotAlertFixedAlertReachability reachability;

    private GitHubWebhookDependabotAlertFixedAlertBuilder() {}

    public static GitHubWebhookDependabotAlertFixedAlertBuilder builder() {
        return new GitHubWebhookDependabotAlertFixedAlertBuilder();
    }

    public static GitHubWebhookDependabotAlertFixedAlertBuilder builder(final GitHubWebhookDependabotAlertFixedAlert from) {
        return new GitHubWebhookDependabotAlertFixedAlertBuilder()
                .number(from.number())
                .state(from.state())
                .dependency(from.dependency())
                .securityAdvisory(from.securityAdvisory())
                .securityVulnerability(from.securityVulnerability())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .dismissedAt(from.dismissedAt())
                .dismissedBy(from.dismissedBy())
                .dismissedReason(from.dismissedReason())
                .dismissedComment(from.dismissedComment())
                .fixedAt(from.fixedAt())
                .autoDismissedAt(from.autoDismissedAt())
                .dismissalRequest(from.dismissalRequest())
                .assignees(from.assignees())
                .reachability(from.reachability());
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder state(final GitHubWebhookDependabotAlertFixedAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder dependency(final GitHubWebhookDependabotAlertFixedAlertDependency dependency) {
        this.dependency = dependency;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder securityAdvisory(final GitHubWebhookDependabotAlertFixedAlertSecurityAdvisory securityAdvisory) {
        this.securityAdvisory = securityAdvisory;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder securityVulnerability(final GitHubWebhookDependabotAlertFixedAlertSecurityVulnerability securityVulnerability) {
        this.securityVulnerability = securityVulnerability;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder dismissedAt(final Instant dismissedAt) {
        this.dismissedAt = dismissedAt;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder dismissedBy(final GitHubWebhookSimpleUser dismissedBy) {
        this.dismissedBy = dismissedBy;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder dismissedReason(final GitHubWebhookDependabotAlertFixedAlertDismissedReason dismissedReason) {
        this.dismissedReason = dismissedReason;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder dismissedComment(final String dismissedComment) {
        this.dismissedComment = dismissedComment;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder fixedAt(final Instant fixedAt) {
        this.fixedAt = fixedAt;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder autoDismissedAt(final Instant autoDismissedAt) {
        this.autoDismissedAt = autoDismissedAt;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder dismissalRequest(final GitHubWebhookDependabotAlertDismissalRequest dismissalRequest) {
        this.dismissalRequest = dismissalRequest;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder assignees(final List<GitHubWebhookSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertBuilder reachability(final GitHubWebhookDependabotAlertFixedAlertReachability reachability) {
        this.reachability = reachability;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlert build() {
        return new GitHubWebhookDependabotAlertFixedAlert(number, state, dependency, securityAdvisory, securityVulnerability, url, htmlUrl, createdAt, updatedAt, dismissedAt, dismissedBy, dismissedReason, dismissedComment, fixedAt, autoDismissedAt, dismissalRequest, assignees, reachability);
    }
}
