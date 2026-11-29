package io.github.piotr_janczukowicz.github.webhook.deploymentprotectionrule;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import java.time.Instant;
import java.util.List;

final class DeploymentProtectionRuleCatalogFixtures {

    private DeploymentProtectionRuleCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookDeploymentProtectionRuleRequestedEvent webhookDeploymentProtectionRuleRequestedEvent() {
        return GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder.builder()
                .environment("environment")
                .event("event")
                .sha("sha")
                .ref("ref")
                .deploymentCallbackUrl("deployment_callback_url")
                .deployment(CommonCatalogFixtures.webhookDeployment())
                .pullRequests(List.of(webhookPullRequest()))
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookPullRequest webhookPullRequest() {
        return GitHubWebhookPullRequestBuilder.builder()
                .url("https://api.github.com/repos/octocat/Hello-World/pulls/1347")
                .id(3_000_000_000L)
                .nodeId("MDExOlB1bGxSZXF1ZXN0MQ==")
                .htmlUrl("https://github.com/octocat/Hello-World/pull/1347")
                .diffUrl("https://github.com/octocat/Hello-World/pull/1347.diff")
                .patchUrl("https://github.com/octocat/Hello-World/pull/1347.patch")
                .issueUrl("https://api.github.com/repos/octocat/Hello-World/issues/1347")
                .commitsUrl("https://api.github.com/repos/octocat/Hello-World/pulls/1347/commits")
                .reviewCommentsUrl("https://api.github.com/repos/octocat/Hello-World/pulls/1347/comments")
                .reviewCommentUrl("https://api.github.com/repos/octocat/Hello-World/pulls/comments{/number}")
                .commentsUrl("https://api.github.com/repos/octocat/Hello-World/issues/1347/comments")
                .statusesUrl(
                        "https://api.github.com/repos/octocat/Hello-World/statuses/6dcb09b5b57875f334f61aebed695e2e4193db5e")
                .number(1)
                .state(GitHubWebhookMilestoneState.OPEN)
                .locked(true)
                .title("Amazing new feature")
                .user(CommonCatalogFixtures.webhookSimpleUser())
                .body("Please pull these awesome changes")
                .labels(List.of(CommonCatalogFixtures.webhookPullRequestLabel()))
                .milestone(CommonCatalogFixtures.webhookPullRequestMilestone())
                .activeLockReason("too heated")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .assignees(List.of(CommonCatalogFixtures.webhookSimpleUser()))
                .requestedReviewers(List.of(CommonCatalogFixtures.webhookSimpleUser()))
                .requestedTeams(List.of(CommonCatalogFixtures.webhookTeamSimple()))
                .head(CommonCatalogFixtures.webhookPullRequestBase())
                .base(CommonCatalogFixtures.webhookPullRequestBase())
                .links(CommonCatalogFixtures.webhookPullRequestLinks())
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .autoMerge(CommonCatalogFixtures.webhookAutoMerge())
                .stack(CommonCatalogFixtures.webhookPullRequestStack())
                .draft(true)
                .merged(true)
                .mergeable(true)
                .rebaseable(true)
                .mergeableState("clean")
                .mergedBy(CommonCatalogFixtures.webhookSimpleUser())
                .comments(1)
                .reviewComments(1)
                .maintainerCanModify(true)
                .commits(1)
                .additions(1)
                .deletions(1)
                .changedFiles(1)
                .build();
    }
}
