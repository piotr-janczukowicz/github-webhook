package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryPullRequestCreationPolicy;
import java.time.Instant;
import java.util.List;
import java.util.Map;

final class CheckRunCatalogFixtures {

    private CheckRunCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookCheckRun webhookCheckRun() {
        return GitHubWebhookCheckRunBuilder.builder()
                .app(CommonCatalogFixtures.webhookIntegration())
                .checkSuite(webhookCheckRunCheckSuite())
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .conclusion(GitHubWebhookCheckRunConclusion.WAITING)
                .deployment(webhookDeployment())
                .detailsUrl("https://example.com")
                .externalId("42")
                .headSha("009b8a3a9ccbb128af87f9b1c0f4c62e8a304f6d")
                .htmlUrl("https://github.com/github/hello-world/runs/4")
                .id(3_000_000_000L)
                .name("test-coverage")
                .nodeId("MDg6Q2hlY2tSdW40")
                .output(webhookCheckRunOutput())
                .pullRequests(List.of(CommonCatalogFixtures.webhookCheckRunPullRequest()))
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status(GitHubWebhookCheckRunStatus.QUEUED)
                .url("https://api.github.com/repos/github/hello-world/check-runs/4")
                .build();
    }

    static GitHubWebhookCheckRunCheckSuite webhookCheckRunCheckSuite() {
        return GitHubWebhookCheckRunCheckSuiteBuilder.builder()
                .after("d6fde92930d4715a2b49857d24b940956b26d2d3")
                .app(CommonCatalogFixtures.webhookIntegration())
                .before("146e867f55c26428e5f9fade55a9bbf5e95a7912")
                .conclusion(GitHubWebhookCheckRunCheckSuiteConclusion.SUCCESS)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .headBranch("master")
                .headSha("009b8a3a9ccbb128af87f9b1c0f4c62e8a304f6d")
                .id(3_000_000_000L)
                .nodeId("MDEwOkNoZWNrU3VpdGU1")
                .pullRequests(List.of(CommonCatalogFixtures.webhookCheckRunPullRequest()))
                .repository(webhookMinimalRepository())
                .status(GitHubWebhookCheckRunCheckSuiteStatus.QUEUED)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("https://api.github.com/repos/github/hello-world/check-suites/5")
                .build();
    }

    static GitHubWebhookCheckRunCompletedEvent webhookCheckRunCompletedEvent() {
        return GitHubWebhookCheckRunCompletedEventBuilder.builder()
                .checkRun(webhookCheckRun())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookCheckRunCreatedEvent webhookCheckRunCreatedEvent() {
        return GitHubWebhookCheckRunCreatedEventBuilder.builder()
                .checkRun(webhookCheckRun())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookCheckRunOutput webhookCheckRunOutput() {
        return GitHubWebhookCheckRunOutputBuilder.builder()
                .annotationsCount(1)
                .annotationsUrl("annotations_url")
                .summary("summary")
                .text("text")
                .title("title")
                .build();
    }

    static GitHubWebhookCheckRunRequestedActionEvent webhookCheckRunRequestedActionEvent() {
        return GitHubWebhookCheckRunRequestedActionEventBuilder.builder()
                .checkRun(webhookCheckRun())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .requestedAction(webhookCheckRunRequestedActionValue())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookCheckRunRequestedActionValue webhookCheckRunRequestedActionValue() {
        return GitHubWebhookCheckRunRequestedActionValueBuilder.builder()
                .identifier("identifier")
                .build();
    }

    static GitHubWebhookCheckRunRerequestedEvent webhookCheckRunRerequestedEvent() {
        return GitHubWebhookCheckRunRerequestedEventBuilder.builder()
                .checkRun(webhookCheckRun())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookCodeOfConduct webhookCodeOfConduct() {
        return GitHubWebhookCodeOfConductBuilder.builder()
                .key("contributor_covenant")
                .name("Contributor Covenant")
                .url("https://api.github.com/codes_of_conduct/contributor_covenant")
                .body(
                        "# Contributor Covenant Code of Conduct\n\n## Our Pledge\n\nIn the interest of fostering an open and welcoming environment, we as contributors and maintainers pledge to making participation in our project and our community a harassment-free experience for everyone, regardless of age, body size, disability, ethnicity, gender identity and expression, level of experience, nationality, personal appearance, race, religion, or sexual identity and orientation.\n\n## Our Standards\n\nExamples of behavior that contributes to creating a positive environment include:\n\n* Using welcoming and inclusive language\n* Being respectful of differing viewpoints and experiences\n* Gracefully accepting constructive criticism\n* Focusing on what is best for the community\n* Showing empathy towards other community members\n\nExamples of unacceptable behavior by participants include:\n\n* The use of sexualized language or imagery and unwelcome sexual attention or advances\n* Trolling, insulting/derogatory comments, and personal or political attacks\n* Public or private harassment\n* Publishing others' private information, such as a physical or electronic address, without explicit permission\n* Other conduct which could reasonably be considered inappropriate in a professional setting\n\n## Our Responsibilities\n\nProject maintainers are responsible for clarifying the standards of acceptable behavior and are expected to take appropriate and fair corrective action in response\n                  to any instances of unacceptable behavior.\n\nProject maintainers have the right and responsibility to remove, edit, or reject comments, commits, code, wiki edits, issues, and other contributions that are not aligned to this Code of Conduct, or to ban temporarily or permanently any contributor for other behaviors that they deem inappropriate, threatening, offensive, or harmful.\n\n## Scope\n\nThis Code of Conduct applies both within project spaces and in public spaces when an individual is representing the project or its community. Examples of representing a project or community include using an official project e-mail address,\n                  posting via an official social media account, or acting as an appointed representative at an online or offline event. Representation of a project may be further defined and clarified by project maintainers.\n\n## Enforcement\n\nInstances of abusive, harassing, or otherwise unacceptable behavior may be reported by contacting the project team at [EMAIL]. The project team will review and investigate all complaints, and will respond in a way that it deems appropriate to the circumstances. The project team is obligated to maintain confidentiality with regard to the reporter of an incident. Further details of specific enforcement policies may be posted separately.\n\nProject maintainers who do not follow or enforce the Code of Conduct in good faith may face temporary or permanent repercussions as determined by other members of the project's leadership.\n\n## Attribution\n\nThis Code of Conduct is adapted from the [Contributor Covenant](http://contributor-covenant.org), version 1.4, available at [http://contributor-covenant.org/version/1/4](http://contributor-covenant.org/version/1/4/).\n")
                .htmlUrl("html_url")
                .build();
    }

    static GitHubWebhookDeployment webhookDeployment() {
        return GitHubWebhookDeploymentBuilder.builder()
                .url("https://api.github.com/repos/octocat/example/deployments/1")
                .id(3_000_000_000L)
                .nodeId("MDEwOkRlcGxveW1lbnQx")
                .task("deploy")
                .originalEnvironment("staging")
                .environment("production")
                .description("Deploy request from hubot")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .statusesUrl("https://api.github.com/repos/octocat/example/deployments/1/statuses")
                .repositoryUrl("https://api.github.com/repos/octocat/example")
                .transientEnvironment(true)
                .productionEnvironment(true)
                .performedViaGithubApp(CommonCatalogFixtures.webhookIntegration())
                .build();
    }

    static GitHubWebhookMinimalRepository webhookMinimalRepository() {
        return GitHubWebhookMinimalRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDEwOlJlcG9zaXRvcnkxMjk2MjY5")
                .name("Hello-World")
                .fullName("octocat/Hello-World")
                .owner(CommonCatalogFixtures.webhookSimpleUser())
                .isPrivate(true)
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
                .gitUrl("git_url")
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
                .sshUrl("ssh_url")
                .stargazersUrl("http://api.github.com/repos/octocat/Hello-World/stargazers")
                .statusesUrl("http://api.github.com/repos/octocat/Hello-World/statuses/{sha}")
                .subscribersUrl("http://api.github.com/repos/octocat/Hello-World/subscribers")
                .subscriptionUrl("http://api.github.com/repos/octocat/Hello-World/subscription")
                .tagsUrl("http://api.github.com/repos/octocat/Hello-World/tags")
                .teamsUrl("http://api.github.com/repos/octocat/Hello-World/teams")
                .treesUrl("http://api.github.com/repos/octocat/Hello-World/git/trees{/sha}")
                .cloneUrl("clone_url")
                .mirrorUrl("mirror_url")
                .hooksUrl("http://api.github.com/repos/octocat/Hello-World/hooks")
                .svnUrl("svn_url")
                .homepage("homepage")
                .language("language")
                .forksCount(1)
                .stargazersCount(1)
                .watchersCount(1)
                .size(3_000_000_000L)
                .defaultBranch("default_branch")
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
                .visibility("visibility")
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .permissions(CommonCatalogFixtures.webhookRepositoryTemplateRepositoryPermissions())
                .roleName("admin")
                .tempCloneToken("temp_clone_token")
                .deleteBranchOnMerge(true)
                .subscribersCount(1)
                .networkCount(1)
                .codeOfConduct(webhookCodeOfConduct())
                .license(webhookMinimalRepositoryLicense())
                .forks(1)
                .openIssues(1)
                .watchers(1)
                .allowForking(true)
                .webCommitSignoffRequired(true)
                .securityAndAnalysis(CommonCatalogFixtures.webhookFullRepositorySecurityAndAnalysis())
                .customProperties(Map.of("key", "value"))
                .build();
    }

    static GitHubWebhookMinimalRepositoryLicense webhookMinimalRepositoryLicense() {
        return GitHubWebhookMinimalRepositoryLicenseBuilder.builder()
                .key("key")
                .name("name")
                .spdxId("spdx_id")
                .url("url")
                .nodeId("node_id")
                .build();
    }
}
