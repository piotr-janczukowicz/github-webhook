package io.github.piotr_janczukowicz.github.webhook.securityandanalysis;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryMergeCommitMessage;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryMergeCommitTitle;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositorySquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositorySquashMergeCommitTitle;
import java.time.Instant;
import java.util.List;
import java.util.Map;

final class SecurityAndAnalysisCatalogFixtures {

    private SecurityAndAnalysisCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookCodeOfConductSimple webhookCodeOfConductSimple() {
        return GitHubWebhookCodeOfConductSimpleBuilder.builder()
                .url("https://api.github.com/repos/github/docs/community/code_of_conduct")
                .key("citizen_code_of_conduct")
                .name("Citizen Code of Conduct")
                .htmlUrl("https://github.com/github/docs/blob/main/CODE_OF_CONDUCT.md")
                .build();
    }

    static GitHubWebhookFullRepository webhookFullRepository() {
        return GitHubWebhookFullRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDEwOlJlcG9zaXRvcnkxMjk2MjY5")
                .name("Hello-World")
                .fullName("octocat/Hello-World")
                .owner(CommonCatalogFixtures.webhookSimpleUser())
                .privateValue(true)
                .htmlUrl("https://github.com/octocat/Hello-World")
                .description("This your first repo!")
                .fork(true)
                .url("https://api.github.com/repos/octocat/Hello-World")
                .archiveUrl("http://api.github.com/repos/octocat/Hello-World/{archive_format}{/ref}")
                .assigneesUrl("http://api.github.com/repos/octocat/Hello-World/assignees{/user}")
                .blobsUrl("http://api.github.com/repos/octocat/Hello-World/git/blobs{/sha}")
                .branchesUrl("http://api.github.com/repos/octocat/Hello-World/branches{/branch}")
                .collaboratorsUrl("http://api.github.com/repos/octocat/Hello-World/collaborators{/collaborator}")
                .commentsUrl("http://api.github.com/repos/octocat/Hello-World/comments{/number}")
                .commitsUrl("http://api.github.com/repos/octocat/Hello-World/commits{/sha}")
                .compareUrl("http://api.github.com/repos/octocat/Hello-World/compare/{base}...{head}")
                .contentsUrl("http://api.github.com/repos/octocat/Hello-World/contents/{+path}")
                .contributorsUrl("http://api.github.com/repos/octocat/Hello-World/contributors")
                .deploymentsUrl("http://api.github.com/repos/octocat/Hello-World/deployments")
                .downloadsUrl("http://api.github.com/repos/octocat/Hello-World/downloads")
                .eventsUrl("http://api.github.com/repos/octocat/Hello-World/events")
                .forksUrl("http://api.github.com/repos/octocat/Hello-World/forks")
                .gitCommitsUrl("http://api.github.com/repos/octocat/Hello-World/git/commits{/sha}")
                .gitRefsUrl("http://api.github.com/repos/octocat/Hello-World/git/refs{/sha}")
                .gitTagsUrl("http://api.github.com/repos/octocat/Hello-World/git/tags{/sha}")
                .gitUrl("git:github.com/octocat/Hello-World.git")
                .issueCommentUrl("http://api.github.com/repos/octocat/Hello-World/issues/comments{/number}")
                .issueEventsUrl("http://api.github.com/repos/octocat/Hello-World/issues/events{/number}")
                .issuesUrl("http://api.github.com/repos/octocat/Hello-World/issues{/number}")
                .keysUrl("http://api.github.com/repos/octocat/Hello-World/keys{/key_id}")
                .labelsUrl("http://api.github.com/repos/octocat/Hello-World/labels{/name}")
                .languagesUrl("http://api.github.com/repos/octocat/Hello-World/languages")
                .mergesUrl("http://api.github.com/repos/octocat/Hello-World/merges")
                .milestonesUrl("http://api.github.com/repos/octocat/Hello-World/milestones{/number}")
                .notificationsUrl(
                        "http://api.github.com/repos/octocat/Hello-World/notifications{?since,all,participating}")
                .pullsUrl("http://api.github.com/repos/octocat/Hello-World/pulls{/number}")
                .releasesUrl("http://api.github.com/repos/octocat/Hello-World/releases{/id}")
                .sshUrl("git@github.com:octocat/Hello-World.git")
                .stargazersUrl("http://api.github.com/repos/octocat/Hello-World/stargazers")
                .statusesUrl("http://api.github.com/repos/octocat/Hello-World/statuses/{sha}")
                .subscribersUrl("http://api.github.com/repos/octocat/Hello-World/subscribers")
                .subscriptionUrl("http://api.github.com/repos/octocat/Hello-World/subscription")
                .tagsUrl("http://api.github.com/repos/octocat/Hello-World/tags")
                .teamsUrl("http://api.github.com/repos/octocat/Hello-World/teams")
                .treesUrl("http://api.github.com/repos/octocat/Hello-World/git/trees{/sha}")
                .cloneUrl("https://github.com/octocat/Hello-World.git")
                .mirrorUrl("git:git.example.com/octocat/Hello-World")
                .hooksUrl("http://api.github.com/repos/octocat/Hello-World/hooks")
                .svnUrl("https://svn.github.com/octocat/Hello-World")
                .homepage("https://github.com")
                .language("language")
                .forksCount(1)
                .stargazersCount(1)
                .watchersCount(1)
                .size(3_000_000_000L)
                .defaultBranch("master")
                .openIssuesCount(1)
                .isTemplate(true)
                .topics(List.of("topic"))
                .hasIssues(true)
                .hasProjects(true)
                .hasWiki(true)
                .hasPages(true)
                .hasDiscussions(true)
                .hasPullRequests(true)
                .pullRequestCreationPolicy(GitHubWebhookRepositoryPullRequestCreationPolicy.ALL)
                .archived(true)
                .disabled(true)
                .visibility("public")
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .permissions(CommonCatalogFixtures.webhookRepositoryPermissions())
                .allowRebaseMerge(true)
                .templateRepository(CommonCatalogFixtures.webhookRepository())
                .tempCloneToken("temp_clone_token")
                .allowSquashMerge(true)
                .allowAutoMerge(true)
                .deleteBranchOnMerge(true)
                .allowMergeCommit(true)
                .allowUpdateBranch(true)
                .squashMergeCommitTitle(GitHubWebhookRepositorySquashMergeCommitTitle.PR_TITLE)
                .squashMergeCommitMessage(GitHubWebhookRepositorySquashMergeCommitMessage.PR_BODY)
                .mergeCommitTitle(GitHubWebhookRepositoryMergeCommitTitle.PR_TITLE)
                .mergeCommitMessage(GitHubWebhookRepositoryMergeCommitMessage.PR_BODY)
                .allowForking(true)
                .webCommitSignoffRequired(true)
                .subscribersCount(1)
                .networkCount(1)
                .license(CommonCatalogFixtures.webhookLicenseSimple())
                .organization(CommonCatalogFixtures.webhookSimpleUser())
                .parent(CommonCatalogFixtures.webhookRepository())
                .source(CommonCatalogFixtures.webhookRepository())
                .forks(1)
                .masterBranch("master_branch")
                .openIssues(1)
                .watchers(1)
                .anonymousAccessEnabled(true)
                .codeOfConduct(webhookCodeOfConductSimple())
                .securityAndAnalysis(CommonCatalogFixtures.webhookFullRepositorySecurityAndAnalysis())
                .customProperties(Map.of("key", "value"))
                .build();
    }

    static GitHubWebhookSecurityAndAnalysisChanges webhookSecurityAndAnalysisChanges() {
        return GitHubWebhookSecurityAndAnalysisChangesBuilder.builder()
                .from(webhookSecurityAndAnalysisChangesFrom())
                .build();
    }

    static GitHubWebhookSecurityAndAnalysisChangesFrom webhookSecurityAndAnalysisChangesFrom() {
        return GitHubWebhookSecurityAndAnalysisChangesFromBuilder.builder()
                .securityAndAnalysis(CommonCatalogFixtures.webhookFullRepositorySecurityAndAnalysis())
                .build();
    }

    static GitHubWebhookSecurityAndAnalysisEvent webhookSecurityAndAnalysisEvent() {
        return GitHubWebhookSecurityAndAnalysisEventBuilder.builder()
                .changes(webhookSecurityAndAnalysisChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(webhookFullRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
