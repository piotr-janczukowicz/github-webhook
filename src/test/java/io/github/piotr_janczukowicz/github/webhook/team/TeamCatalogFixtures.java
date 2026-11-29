package io.github.piotr_janczukowicz.github.webhook.team;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryVisibility;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamNotificationSetting;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamPrivacy;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamType;
import java.time.Instant;
import java.util.List;
import java.util.Map;

final class TeamCatalogFixtures {

    private TeamCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookRepository webhookRepository() {
        return GitHubWebhookRepositoryBuilder.builder()
                .allowAutoMerge(true)
                .allowForking(true)
                .allowMergeCommit(true)
                .allowRebaseMerge(true)
                .allowSquashMerge(true)
                .allowUpdateBranch(true)
                .archiveUrl("archive_url")
                .archived(true)
                .assigneesUrl("assignees_url")
                .blobsUrl("blobs_url")
                .branchesUrl("branches_url")
                .cloneUrl("clone_url")
                .collaboratorsUrl("collaborators_url")
                .commentsUrl("comments_url")
                .commitsUrl("commits_url")
                .compareUrl("compare_url")
                .contentsUrl("contents_url")
                .contributorsUrl("contributors_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .customProperties(Map.of("key", "value"))
                .defaultBranch("default_branch")
                .deleteBranchOnMerge(true)
                .deploymentsUrl("deployments_url")
                .description("description")
                .disabled(true)
                .downloadsUrl("downloads_url")
                .eventsUrl("events_url")
                .fork(true)
                .forks(1)
                .forksCount(1)
                .forksUrl("forks_url")
                .fullName("full_name")
                .gitCommitsUrl("git_commits_url")
                .gitRefsUrl("git_refs_url")
                .gitTagsUrl("git_tags_url")
                .gitUrl("git_url")
                .hasDownloads(true)
                .hasIssues(true)
                .hasPages(true)
                .hasProjects(true)
                .hasWiki(true)
                .homepage("homepage")
                .hooksUrl("hooks_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .isTemplate(true)
                .issueCommentUrl("issue_comment_url")
                .issueEventsUrl("issue_events_url")
                .issuesUrl("issues_url")
                .keysUrl("keys_url")
                .labelsUrl("labels_url")
                .language("language")
                .languagesUrl("languages_url")
                .license(CommonCatalogFixtures.webhookLicense())
                .masterBranch("master_branch")
                .mergesUrl("merges_url")
                .milestonesUrl("milestones_url")
                .mirrorUrl("mirror_url")
                .name("name")
                .nodeId("node_id")
                .notificationsUrl("notifications_url")
                .openIssues(1)
                .openIssuesCount(1)
                .organization("organization")
                .owner(CommonCatalogFixtures.webhookUser())
                .permissions(CommonCatalogFixtures.webhookRepositoryPermissions())
                .privateValue(true)
                .publicValue(true)
                .pullsUrl("pulls_url")
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .releasesUrl("releases_url")
                .roleName("role_name")
                .size(3_000_000_000L)
                .sshUrl("ssh_url")
                .stargazers(1)
                .stargazersCount(1)
                .stargazersUrl("stargazers_url")
                .statusesUrl("statuses_url")
                .subscribersUrl("subscribers_url")
                .subscriptionUrl("subscription_url")
                .svnUrl("svn_url")
                .tagsUrl("tags_url")
                .teamsUrl("teams_url")
                .topics(List.of("topic"))
                .treesUrl("trees_url")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .visibility(GitHubWebhookRepositoryVisibility.PUBLIC)
                .watchers(1)
                .watchersCount(1)
                .build();
    }

    static GitHubWebhookTeam webhookTeam() {
        return GitHubWebhookTeamBuilder.builder()
                .deleted(true)
                .description("description")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .membersUrl("members_url")
                .name("name")
                .nodeId("node_id")
                .parent(webhookTeamParent())
                .permission("permission")
                .privacy(GitHubWebhookTeamPrivacy.OPEN)
                .notificationSetting(GitHubWebhookTeamNotificationSetting.NOTIFICATIONS_ENABLED)
                .repositoriesUrl("repositories_url")
                .slug("slug")
                .url("url")
                .type(GitHubWebhookTeamType.ENTERPRISE)
                .organizationId(3_000_000_000L)
                .enterpriseId(3_000_000_000L)
                .build();
    }

    static GitHubWebhookTeamAddedToRepositoryEvent webhookTeamAddedToRepositoryEvent() {
        return GitHubWebhookTeamAddedToRepositoryEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(webhookRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .team(webhookTeam())
                .build();
    }

    static GitHubWebhookTeamCreatedEvent webhookTeamCreatedEvent() {
        return GitHubWebhookTeamCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(webhookRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .team(webhookTeam())
                .build();
    }

    static GitHubWebhookTeamDeletedEvent webhookTeamDeletedEvent() {
        return GitHubWebhookTeamDeletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(webhookRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .team(webhookTeam())
                .build();
    }

    static GitHubWebhookTeamEditedChanges webhookTeamEditedChanges() {
        return GitHubWebhookTeamEditedChangesBuilder.builder()
                .description(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .name(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .privacy(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .notificationSetting(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .repository(webhookTeamEditedChangesRepository())
                .build();
    }

    static GitHubWebhookTeamEditedChangesRepository webhookTeamEditedChangesRepository() {
        return GitHubWebhookTeamEditedChangesRepositoryBuilder.builder()
                .permissions(webhookTeamEditedChangesRepositoryPermissions())
                .build();
    }

    static GitHubWebhookTeamEditedChangesRepositoryPermissions webhookTeamEditedChangesRepositoryPermissions() {
        return GitHubWebhookTeamEditedChangesRepositoryPermissionsBuilder.builder()
                .from(webhookTeamEditedChangesRepositoryPermissionsFrom())
                .build();
    }

    static GitHubWebhookTeamEditedChangesRepositoryPermissionsFrom webhookTeamEditedChangesRepositoryPermissionsFrom() {
        return GitHubWebhookTeamEditedChangesRepositoryPermissionsFromBuilder.builder()
                .admin(true)
                .pull(true)
                .push(true)
                .build();
    }

    static GitHubWebhookTeamEditedEvent webhookTeamEditedEvent() {
        return GitHubWebhookTeamEditedEventBuilder.builder()
                .changes(webhookTeamEditedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(webhookRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .team(webhookTeam())
                .build();
    }

    static GitHubWebhookTeamParent webhookTeamParent() {
        return GitHubWebhookTeamParentBuilder.builder()
                .description("description")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .membersUrl("members_url")
                .name("name")
                .nodeId("node_id")
                .permission("permission")
                .privacy(GitHubWebhookTeamPrivacy.OPEN)
                .notificationSetting(GitHubWebhookTeamNotificationSetting.NOTIFICATIONS_ENABLED)
                .repositoriesUrl("repositories_url")
                .slug("slug")
                .url("url")
                .type(GitHubWebhookTeamType.ENTERPRISE)
                .organizationId(3_000_000_000L)
                .enterpriseId(3_000_000_000L)
                .build();
    }

    static GitHubWebhookTeamRemovedFromRepositoryEvent webhookTeamRemovedFromRepositoryEvent() {
        return GitHubWebhookTeamRemovedFromRepositoryEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(webhookRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .team(webhookTeam())
                .build();
    }
}
