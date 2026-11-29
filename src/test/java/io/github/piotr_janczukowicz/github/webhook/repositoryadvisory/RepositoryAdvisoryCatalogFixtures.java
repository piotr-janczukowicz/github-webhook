package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamType;
import java.time.Instant;
import java.util.List;

final class RepositoryAdvisoryCatalogFixtures {

    private RepositoryAdvisoryCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookRepositoryAdvisoryPublishedEvent webhookRepositoryAdvisoryPublishedEvent() {
        return GitHubWebhookRepositoryAdvisoryPublishedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .repositoryAdvisory(webhookRepositoryAdvisoryReportedRepositoryAdvisory())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRepositoryAdvisoryReportedEvent webhookRepositoryAdvisoryReportedEvent() {
        return GitHubWebhookRepositoryAdvisoryReportedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .repositoryAdvisory(webhookRepositoryAdvisoryReportedRepositoryAdvisory())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisory
            webhookRepositoryAdvisoryReportedRepositoryAdvisory() {
        return GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder.builder()
                .ghsaId("ghsa_id")
                .cveId("cve_id")
                .url("url")
                .htmlUrl("html_url")
                .summary("summary")
                .description("description")
                .severity(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySeverity.CRITICAL)
                .author(CommonCatalogFixtures.webhookSimpleUser())
                .publisher(CommonCatalogFixtures.webhookSimpleUser())
                .identifiers(
                        List.of(CommonCatalogFixtures.webhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier()))
                .state(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryState.PUBLISHED)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .publishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .withdrawnAt(Instant.parse("2026-01-01T00:00:00Z"))
                .submission(webhookRepositoryAdvisoryReportedRepositoryAdvisorySubmission())
                .vulnerabilities(List.of(webhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerability()))
                .cvssSeverities(CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities())
                .cwes(List.of(CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe()))
                .cweIds(List.of("cwe_id"))
                .credits(List.of(webhookRepositoryAdvisoryReportedRepositoryAdvisoryCredit()))
                .creditsDetailed(List.of(webhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailed()))
                .collaboratingUsers(List.of(CommonCatalogFixtures.webhookSimpleUser()))
                .collaboratingTeams(List.of(webhookTeam()))
                .privateFork(webhookSimpleRepository())
                .build();
    }

    static GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCredit
            webhookRepositoryAdvisoryReportedRepositoryAdvisoryCredit() {
        return GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditBuilder.builder()
                .login("login")
                .type(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditType.ANALYST)
                .build();
    }

    static GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailed
            webhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailed() {
        return GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedBuilder.builder()
                .user(CommonCatalogFixtures.webhookSimpleUser())
                .type(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditType.ANALYST)
                .state(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState.ACCEPTED)
                .build();
    }

    static GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmission
            webhookRepositoryAdvisoryReportedRepositoryAdvisorySubmission() {
        return GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmissionBuilder.builder()
                .accepted(true)
                .build();
    }

    static GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerability
            webhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerability() {
        return GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerabilityBuilder.builder()
                .packageValue(webhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerabilityPackage())
                .vulnerableVersionRange("vulnerable_version_range")
                .patchedVersions("patched_versions")
                .vulnerableFunctions(List.of("vulnerable_function"))
                .build();
    }

    static GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerabilityPackage
            webhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerabilityPackage() {
        return GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerabilityPackageBuilder.builder()
                .ecosystem(GitHubWebhookVulnerabilityPackageEcosystem.RUBYGEMS)
                .name("name")
                .build();
    }

    static GitHubWebhookSimpleRepository webhookSimpleRepository() {
        return GitHubWebhookSimpleRepositoryBuilder.builder()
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
                .archiveUrl("https://api.github.com/repos/octocat/Hello-World/{archive_format}{/ref}")
                .assigneesUrl("https://api.github.com/repos/octocat/Hello-World/assignees{/user}")
                .blobsUrl("https://api.github.com/repos/octocat/Hello-World/git/blobs{/sha}")
                .branchesUrl("https://api.github.com/repos/octocat/Hello-World/branches{/branch}")
                .collaboratorsUrl("https://api.github.com/repos/octocat/Hello-World/collaborators{/collaborator}")
                .commentsUrl("https://api.github.com/repos/octocat/Hello-World/comments{/number}")
                .commitsUrl("https://api.github.com/repos/octocat/Hello-World/commits{/sha}")
                .compareUrl("https://api.github.com/repos/octocat/Hello-World/compare/{base}...{head}")
                .contentsUrl("https://api.github.com/repos/octocat/Hello-World/contents/{+path}")
                .contributorsUrl("https://api.github.com/repos/octocat/Hello-World/contributors")
                .deploymentsUrl("https://api.github.com/repos/octocat/Hello-World/deployments")
                .downloadsUrl("https://api.github.com/repos/octocat/Hello-World/downloads")
                .eventsUrl("https://api.github.com/repos/octocat/Hello-World/events")
                .forksUrl("https://api.github.com/repos/octocat/Hello-World/forks")
                .gitCommitsUrl("https://api.github.com/repos/octocat/Hello-World/git/commits{/sha}")
                .gitRefsUrl("https://api.github.com/repos/octocat/Hello-World/git/refs{/sha}")
                .gitTagsUrl("https://api.github.com/repos/octocat/Hello-World/git/tags{/sha}")
                .issueCommentUrl("https://api.github.com/repos/octocat/Hello-World/issues/comments{/number}")
                .issueEventsUrl("https://api.github.com/repos/octocat/Hello-World/issues/events{/number}")
                .issuesUrl("https://api.github.com/repos/octocat/Hello-World/issues{/number}")
                .keysUrl("https://api.github.com/repos/octocat/Hello-World/keys{/key_id}")
                .labelsUrl("https://api.github.com/repos/octocat/Hello-World/labels{/name}")
                .languagesUrl("https://api.github.com/repos/octocat/Hello-World/languages")
                .mergesUrl("https://api.github.com/repos/octocat/Hello-World/merges")
                .milestonesUrl("https://api.github.com/repos/octocat/Hello-World/milestones{/number}")
                .notificationsUrl(
                        "https://api.github.com/repos/octocat/Hello-World/notifications{?since,all,participating}")
                .pullsUrl("https://api.github.com/repos/octocat/Hello-World/pulls{/number}")
                .releasesUrl("https://api.github.com/repos/octocat/Hello-World/releases{/id}")
                .stargazersUrl("https://api.github.com/repos/octocat/Hello-World/stargazers")
                .statusesUrl("https://api.github.com/repos/octocat/Hello-World/statuses/{sha}")
                .subscribersUrl("https://api.github.com/repos/octocat/Hello-World/subscribers")
                .subscriptionUrl("https://api.github.com/repos/octocat/Hello-World/subscription")
                .tagsUrl("https://api.github.com/repos/octocat/Hello-World/tags")
                .teamsUrl("https://api.github.com/repos/octocat/Hello-World/teams")
                .treesUrl("https://api.github.com/repos/octocat/Hello-World/git/trees{/sha}")
                .hooksUrl("https://api.github.com/repos/octocat/Hello-World/hooks")
                .build();
    }

    static GitHubWebhookTeam webhookTeam() {
        return GitHubWebhookTeamBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .name("name")
                .slug("slug")
                .description("description")
                .privacy("privacy")
                .notificationSetting("notification_setting")
                .permission("permission")
                .permissions(webhookTeamPermissions())
                .url("url")
                .htmlUrl("https://github.com/orgs/rails/teams/core")
                .membersUrl("members_url")
                .repositoriesUrl("repositories_url")
                .type(GitHubWebhookTeamType.ENTERPRISE)
                .accessSource(GitHubWebhookTeamAccessSource.DIRECT)
                .organizationId(3_000_000_000L)
                .enterpriseId(3_000_000_000L)
                .parent(CommonCatalogFixtures.webhookTeamSimple())
                .build();
    }

    static GitHubWebhookTeamPermissions webhookTeamPermissions() {
        return GitHubWebhookTeamPermissionsBuilder.builder()
                .pull(true)
                .triage(true)
                .push(true)
                .maintain(true)
                .admin(true)
                .build();
    }
}
