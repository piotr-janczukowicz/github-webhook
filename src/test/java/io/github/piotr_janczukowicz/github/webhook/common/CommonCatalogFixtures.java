package io.github.piotr_janczukowicz.github.webhook.common;

import java.time.Instant;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

public final class CommonCatalogFixtures {

    private CommonCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubWebhookAdvisoryVulnerabilityFirstPatchedVersion
            webhookAdvisoryVulnerabilityFirstPatchedVersion() {
        return GitHubWebhookAdvisoryVulnerabilityFirstPatchedVersionBuilder.builder()
                .identifier("identifier")
                .build();
    }

    public static GitHubWebhookAppPermissions webhookAppPermissions() {
        return GitHubWebhookAppPermissionsBuilder.builder()
                .actions(GitHubWebhookAppPermissionsActions.READ)
                .administration(GitHubWebhookAppPermissionsActions.READ)
                .artifactMetadata(GitHubWebhookAppPermissionsActions.READ)
                .attestations(GitHubWebhookAppPermissionsActions.READ)
                .checks(GitHubWebhookAppPermissionsActions.READ)
                .codeQuality(GitHubWebhookAppPermissionsActions.READ)
                .codespaces(GitHubWebhookAppPermissionsActions.READ)
                .contents(GitHubWebhookAppPermissionsActions.READ)
                .dependabotSecrets(GitHubWebhookAppPermissionsActions.READ)
                .deployments(GitHubWebhookAppPermissionsActions.READ)
                .discussions(GitHubWebhookAppPermissionsActions.READ)
                .environments(GitHubWebhookAppPermissionsActions.READ)
                .issues(GitHubWebhookAppPermissionsActions.READ)
                .mergeQueues(GitHubWebhookAppPermissionsActions.READ)
                .metadata(GitHubWebhookAppPermissionsActions.READ)
                .packages(GitHubWebhookAppPermissionsActions.READ)
                .pages(GitHubWebhookAppPermissionsActions.READ)
                .pullRequests(GitHubWebhookAppPermissionsActions.READ)
                .repositoryCustomProperties(GitHubWebhookAppPermissionsActions.READ)
                .repositoryHooks(GitHubWebhookAppPermissionsActions.READ)
                .repositoryProjects(GitHubWebhookAppPermissionsOrganizationProjects.READ)
                .secretScanningAlerts(GitHubWebhookAppPermissionsActions.READ)
                .secrets(GitHubWebhookAppPermissionsActions.READ)
                .securityEvents(GitHubWebhookAppPermissionsActions.READ)
                .singleFile(GitHubWebhookAppPermissionsActions.READ)
                .statuses(GitHubWebhookAppPermissionsActions.READ)
                .vulnerabilityAlerts(GitHubWebhookAppPermissionsActions.READ)
                .workflows(GitHubWebhookAppPermissionsProfile.WRITE)
                .customPropertiesForOrganizations(GitHubWebhookAppPermissionsActions.READ)
                .members(GitHubWebhookAppPermissionsActions.READ)
                .organizationAdministration(GitHubWebhookAppPermissionsActions.READ)
                .organizationCustomRoles(GitHubWebhookAppPermissionsActions.READ)
                .organizationCustomOrgRoles(GitHubWebhookAppPermissionsActions.READ)
                .organizationCustomProperties(GitHubWebhookAppPermissionsOrganizationProjects.READ)
                .organizationCopilotSeatManagement(GitHubWebhookAppPermissionsActions.READ)
                .organizationCopilotAgentSettings(GitHubWebhookAppPermissionsActions.READ)
                .organizationCopilotRequests(GitHubWebhookAppPermissionsOrganizationCopilotRequests.READ)
                .organizationExternalPropertiesForRepos(GitHubWebhookAppPermissionsOrganizationProjects.READ)
                .organizationAnnouncementBanners(GitHubWebhookAppPermissionsActions.READ)
                .organizationEvents(GitHubWebhookAppPermissionsOrganizationCopilotRequests.READ)
                .organizationHooks(GitHubWebhookAppPermissionsActions.READ)
                .organizationPersonalAccessTokens(GitHubWebhookAppPermissionsActions.READ)
                .organizationPersonalAccessTokenRequests(GitHubWebhookAppPermissionsActions.READ)
                .organizationPlan(GitHubWebhookAppPermissionsOrganizationCopilotRequests.READ)
                .organizationProjects(GitHubWebhookAppPermissionsOrganizationProjects.READ)
                .organizationPackages(GitHubWebhookAppPermissionsActions.READ)
                .organizationSecrets(GitHubWebhookAppPermissionsActions.READ)
                .organizationSelfHostedRunners(GitHubWebhookAppPermissionsActions.READ)
                .organizationUserBlocking(GitHubWebhookAppPermissionsActions.READ)
                .emailAddresses(GitHubWebhookAppPermissionsActions.READ)
                .followers(GitHubWebhookAppPermissionsActions.READ)
                .gitSshKeys(GitHubWebhookAppPermissionsActions.READ)
                .gpgKeys(GitHubWebhookAppPermissionsActions.READ)
                .interactionLimits(GitHubWebhookAppPermissionsActions.READ)
                .profile(GitHubWebhookAppPermissionsProfile.WRITE)
                .starring(GitHubWebhookAppPermissionsActions.READ)
                .enterpriseCustomPropertiesForOrganizations(GitHubWebhookAppPermissionsOrganizationProjects.READ)
                .enterpriseAdministration(GitHubWebhookAppPermissionsActions.READ)
                .enterpriseOrganizationInstallations(GitHubWebhookAppPermissionsActions.READ)
                .enterpriseOrganizationInstallationRepositories(GitHubWebhookAppPermissionsActions.READ)
                .enterpriseCustomProperties(GitHubWebhookAppPermissionsActions.READ)
                .build();
    }

    public static GitHubWebhookAutoMerge webhookAutoMerge() {
        return GitHubWebhookAutoMergeBuilder.builder()
                .enabledBy(webhookSimpleUser())
                .mergeMethod(GitHubWebhookPullRequestAutoMergeMergeMethod.MERGE)
                .commitTitle("commit_title")
                .commitMessage("commit_message")
                .build();
    }

    public static GitHubWebhookCheckRunPullRequest webhookCheckRunPullRequest() {
        return GitHubWebhookCheckRunPullRequestBuilder.builder()
                .id(3_000_000_000L)
                .number(1)
                .url("url")
                .head(webhookCheckRunPullRequestBase())
                .base(webhookCheckRunPullRequestBase())
                .build();
    }

    public static GitHubWebhookCheckRunPullRequestBase webhookCheckRunPullRequestBase() {
        return GitHubWebhookCheckRunPullRequestBaseBuilder.builder()
                .ref("ref")
                .sha("sha")
                .repo(webhookRepoRef())
                .build();
    }

    public static GitHubWebhookCodeScanningAlertDismissalRequestData webhookCodeScanningAlertDismissalRequestData() {
        return GitHubWebhookCodeScanningAlertDismissalRequestDataBuilder.builder()
                .type(GitHubWebhookCodeScanningAlertDismissalRequestDataType.CODE_SCANNING_ALERT_DISMISSAL)
                .data(List.of(webhookDependabotAlertDismissalRequestDataItem()))
                .build();
    }

    public static GitHubWebhookCommitter webhookCommitter() {
        return GitHubWebhookCommitterBuilder.builder()
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .email("email")
                .name("name")
                .username("username")
                .build();
    }

    public static GitHubWebhookCustomPropertyDeletedDefinition webhookCustomPropertyDeletedDefinition() {
        return GitHubWebhookCustomPropertyDeletedDefinitionBuilder.builder()
                .propertyName("property_name")
                .build();
    }

    public static GitHubWebhookCustomPropertyValue webhookCustomPropertyValue() {
        return GitHubWebhookCustomPropertyValueBuilder.builder()
                .propertyName("property_name")
                .value(GitHubWebhookCustomPropertyValueValue.of("text"))
                .build();
    }

    public static GitHubWebhookDependabotAlertDismissalRequestData webhookDependabotAlertDismissalRequestData() {
        return GitHubWebhookDependabotAlertDismissalRequestDataBuilder.builder()
                .type(GitHubWebhookDependabotAlertDismissalRequestDataType.DEPENDABOT_ALERT_DISMISSAL)
                .data(List.of(webhookDependabotAlertDismissalRequestDataItem()))
                .build();
    }

    public static GitHubWebhookDependabotAlertDismissalRequestDataItem
            webhookDependabotAlertDismissalRequestDataItem() {
        return GitHubWebhookDependabotAlertDismissalRequestDataItemBuilder.builder()
                .alertNumber("alert_number")
                .build();
    }

    public static GitHubWebhookDependabotAlertFixedAlertDependencyPackage
            webhookDependabotAlertFixedAlertDependencyPackage() {
        return GitHubWebhookDependabotAlertFixedAlertDependencyPackageBuilder.builder()
                .ecosystem("ecosystem")
                .name("name")
                .build();
    }

    public static GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier
            webhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier() {
        return GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierBuilder.builder()
                .type(GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierType.CVE)
                .value("value")
                .build();
    }

    public static GitHubWebhookDeployment webhookDeployment() {
        return GitHubWebhookDeploymentBuilder.builder()
                .url("https://api.github.com/repos/octocat/example/deployments/1")
                .id(3_000_000_000L)
                .nodeId("MDEwOkRlcGxveW1lbnQx")
                .sha("a84d88e7554fc1fa21bcbc4efae3c782a70d2b9d")
                .ref("topic-branch")
                .task("deploy")
                .payload(GitHubWebhookDeploymentPayload.of(Map.of("key", "value")))
                .originalEnvironment("staging")
                .environment("production")
                .description("Deploy request from hubot")
                .creator(webhookSimpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .statusesUrl("https://api.github.com/repos/octocat/example/deployments/1/statuses")
                .repositoryUrl("https://api.github.com/repos/octocat/example")
                .transientEnvironment(true)
                .productionEnvironment(true)
                .performedViaGithubApp(webhookGitHubApp())
                .build();
    }

    public static GitHubWebhookDeploymentReviewApprovedApprover webhookDeploymentReviewApprovedApprover() {
        return GitHubWebhookDeploymentReviewApprovedApproverBuilder.builder()
                .avatarUrl("avatar_url")
                .eventsUrl("events_url")
                .followersUrl("followers_url")
                .followingUrl("following_url")
                .gistsUrl("gists_url")
                .gravatarId("gravatar_id")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .login("login")
                .nodeId("node_id")
                .organizationsUrl("organizations_url")
                .receivedEventsUrl("received_events_url")
                .reposUrl("repos_url")
                .siteAdmin(true)
                .starredUrl("starred_url")
                .subscriptionsUrl("subscriptions_url")
                .type("type")
                .url("url")
                .userViewType("user_view_type")
                .build();
    }

    public static GitHubWebhookDeploymentWorkflowRunHeadRepository webhookDeploymentWorkflowRunHeadRepository() {
        return GitHubWebhookDeploymentWorkflowRunHeadRepositoryBuilder.builder()
                .archiveUrl("archive_url")
                .assigneesUrl("assignees_url")
                .blobsUrl("blobs_url")
                .branchesUrl("branches_url")
                .collaboratorsUrl("collaborators_url")
                .commentsUrl("comments_url")
                .commitsUrl("commits_url")
                .compareUrl("compare_url")
                .contentsUrl("contents_url")
                .contributorsUrl("contributors_url")
                .deploymentsUrl("deployments_url")
                .downloadsUrl("downloads_url")
                .eventsUrl("events_url")
                .fork(true)
                .forksUrl("forks_url")
                .fullName("full_name")
                .gitCommitsUrl("git_commits_url")
                .gitRefsUrl("git_refs_url")
                .gitTagsUrl("git_tags_url")
                .hooksUrl("hooks_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .issueCommentUrl("issue_comment_url")
                .issueEventsUrl("issue_events_url")
                .issuesUrl("issues_url")
                .keysUrl("keys_url")
                .labelsUrl("labels_url")
                .languagesUrl("languages_url")
                .mergesUrl("merges_url")
                .milestonesUrl("milestones_url")
                .name("name")
                .nodeId("node_id")
                .notificationsUrl("notifications_url")
                .owner(webhookRepositoryTemplateRepositoryOwner())
                .privateValue(true)
                .pullsUrl("pulls_url")
                .releasesUrl("releases_url")
                .stargazersUrl("stargazers_url")
                .statusesUrl("statuses_url")
                .subscribersUrl("subscribers_url")
                .subscriptionUrl("subscription_url")
                .tagsUrl("tags_url")
                .teamsUrl("teams_url")
                .treesUrl("trees_url")
                .url("url")
                .build();
    }

    public static GitHubWebhookDeploymentWorkflowRunReferencedWorkflow
            webhookDeploymentWorkflowRunReferencedWorkflow() {
        return GitHubWebhookDeploymentWorkflowRunReferencedWorkflowBuilder.builder()
                .path("path")
                .ref("ref")
                .sha("sha")
                .build();
    }

    public static GitHubWebhookDiscussion webhookDiscussion() {
        return GitHubWebhookDiscussionBuilder.builder()
                .activeLockReason("active_lock_reason")
                .answerChosenAt(Instant.parse("2026-01-01T00:00:00Z"))
                .answerChosenBy(webhookUser())
                .answerHtmlUrl("answer_html_url")
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .body("body")
                .category(webhookDiscussionCategory())
                .comments(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .locked(true)
                .nodeId("node_id")
                .number(1)
                .reactions(webhookReactions())
                .repositoryUrl("repository_url")
                .state(GitHubWebhookDiscussionState.OPEN)
                .stateReason(GitHubWebhookDiscussionStateReason.RESOLVED)
                .timelineUrl("timeline_url")
                .title("title")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .user(webhookUser())
                .labels(List.of(webhookPullRequestLabeledLabel()))
                .build();
    }

    public static GitHubWebhookDiscussionCategory webhookDiscussionCategory() {
        return GitHubWebhookDiscussionCategoryBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .emoji("emoji")
                .id(3_000_000_000L)
                .isAnswerable(true)
                .name("name")
                .nodeId("node_id")
                .repositoryId(3_000_000_000L)
                .slug("slug")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubWebhookEnterprise webhookEnterprise() {
        return GitHubWebhookEnterpriseBuilder.builder()
                .description("description")
                .htmlUrl("https://github.com/enterprises/octo-business")
                .websiteUrl("website_url")
                .id(3_000_000_000L)
                .nodeId("MDEwOlJlcG9zaXRvcnkxMjk2MjY5")
                .name("Octo Business")
                .slug("octo-business")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .avatarUrl("avatar_url")
                .build();
    }

    public static GitHubWebhookExemptionRequest webhookExemptionRequest() {
        return GitHubWebhookExemptionRequestBuilder.builder()
                .id(3_000_000_000L)
                .number(1)
                .repositoryId(3_000_000_000L)
                .requesterId(3_000_000_000L)
                .requesterLogin("requester_login")
                .requestType(GitHubWebhookExemptionRequestRequestType.PUSH_RULESET_BYPASS)
                .exemptionRequestData(webhookPushRulesetBypassExemptionRequestData())
                .resourceIdentifier("827efc6d56897b048c772eb4087f854f46256132")
                .status(GitHubWebhookExemptionRequestStatus.PENDING)
                .requesterComment("requester_comment")
                .metadata(webhookExemptionRequestMetadata())
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .responses(List.of(webhookExemptionResponse()))
                .htmlUrl("https://github.com/monalisa/smile/exemptions/1")
                .build();
    }

    public static GitHubWebhookExemptionRequestMetadata webhookExemptionRequestMetadata() {
        return GitHubWebhookExemptionRequestMetadataBuilder.builder()
                .label("label")
                .reason(GitHubWebhookExemptionRequestMetadataReason.FIXED_LATER)
                .build();
    }

    public static GitHubWebhookExemptionResponse webhookExemptionResponse() {
        return GitHubWebhookExemptionResponseBuilder.builder()
                .id(3_000_000_000L)
                .reviewerId(3_000_000_000L)
                .reviewerLogin("reviewer_login")
                .status(GitHubWebhookExemptionResponseStatus.APPROVED)
                .reviewerComment("reviewer_comment")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubWebhookForkRepository webhookForkRepository() {
        return GitHubWebhookForkRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDEwOlJlcG9zaXRvcnkxMjk2MjY5")
                .name("Team Environment")
                .fullName("octocat/Hello-World")
                .license(webhookLicenseSimple())
                .organization(webhookSimpleUser())
                .forks(1)
                .permissions(webhookRepositoryPermissions())
                .owner(webhookSimpleUser())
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
                .customProperties(Map.of("key", "value"))
                .hasIssues(true)
                .hasProjects(true)
                .hasWiki(true)
                .hasPages(true)
                .hasDownloads(true)
                .hasDiscussions(true)
                .hasPullRequests(true)
                .pullRequestCreationPolicy(GitHubWebhookRepositoryPullRequestCreationPolicy.ALL)
                .archived(true)
                .disabled(true)
                .visibility("visibility")
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .allowRebaseMerge(true)
                .templateRepository(webhookRepositoryTemplateRepository())
                .tempCloneToken("temp_clone_token")
                .allowSquashMerge(true)
                .allowAutoMerge(true)
                .deleteBranchOnMerge(true)
                .allowUpdateBranch(true)
                .squashMergeCommitTitle(GitHubWebhookRepositorySquashMergeCommitTitle.PR_TITLE)
                .squashMergeCommitMessage(GitHubWebhookRepositorySquashMergeCommitMessage.PR_BODY)
                .mergeCommitTitle(GitHubWebhookRepositoryMergeCommitTitle.PR_TITLE)
                .mergeCommitMessage(GitHubWebhookRepositoryMergeCommitMessage.PR_BODY)
                .allowMergeCommit(true)
                .allowForking(true)
                .webCommitSignoffRequired(true)
                .subscribersCount(1)
                .networkCount(1)
                .openIssues(1)
                .watchers(1)
                .starredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .anonymousAccessEnabled(true)
                .build();
    }

    public static GitHubWebhookFullRepositorySecurityAndAnalysis webhookFullRepositorySecurityAndAnalysis() {
        return GitHubWebhookFullRepositorySecurityAndAnalysisBuilder.builder()
                .advancedSecurity(webhookFullRepositorySecurityAndAnalysisAdvancedSecurity())
                .codeSecurity(webhookFullRepositorySecurityAndAnalysisAdvancedSecurity())
                .dependabotSecurityUpdates(webhookFullRepositorySecurityAndAnalysisAdvancedSecurity())
                .secretScanning(webhookFullRepositorySecurityAndAnalysisAdvancedSecurity())
                .secretScanningPushProtection(webhookFullRepositorySecurityAndAnalysisAdvancedSecurity())
                .secretScanningNonProviderPatterns(webhookFullRepositorySecurityAndAnalysisAdvancedSecurity())
                .secretScanningAiDetection(webhookFullRepositorySecurityAndAnalysisAdvancedSecurity())
                .secretScanningDelegatedAlertDismissal(webhookFullRepositorySecurityAndAnalysisAdvancedSecurity())
                .secretScanningDelegatedBypass(webhookFullRepositorySecurityAndAnalysisAdvancedSecurity())
                .secretScanningDelegatedBypassOptions(webhookSecurityAndAnalysisSecretScanningDelegatedBypassOptions())
                .secretScanningValidityChecks(webhookFullRepositorySecurityAndAnalysisAdvancedSecurity())
                .build();
    }

    public static GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity
            webhookFullRepositorySecurityAndAnalysisAdvancedSecurity() {
        return GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityBuilder.builder()
                .status(GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityStatus.ENABLED)
                .build();
    }

    public static GitHubWebhookGitHubApp webhookGitHubApp() {
        return GitHubWebhookGitHubAppBuilder.builder()
                .id(3_000_000_000L)
                .slug("probot-owners")
                .nodeId("MDExOkludGVncmF0aW9uMQ==")
                .clientId("\"Iv1.25b5d1e65ffc4022\"")
                .owner(webhookSimpleUser())
                .name("Probot Owners")
                .description("The description of the app.")
                .externalUrl("https://example.com")
                .htmlUrl("https://github.com/apps/super-ci")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .permissions(webhookGitHubAppPermissions())
                .events(List.of("event"))
                .installationsCount(1)
                .build();
    }

    public static GitHubWebhookGitHubAppPermissions webhookGitHubAppPermissions() {
        return GitHubWebhookGitHubAppPermissionsBuilder.builder()
                .issues("issues")
                .checks("checks")
                .metadata("metadata")
                .contents("contents")
                .deployments("deployments")
                .additionalProperties(Map.of())
                .build();
    }

    public static GitHubWebhookInstallation webhookInstallation() {
        return GitHubWebhookInstallationBuilder.builder()
                .id(3_000_000_000L)
                .account(webhookSimpleUser())
                .repositorySelection(GitHubWebhookInstallationRepositorySelection.ALL)
                .accessTokensUrl("https://api.github.com/app/installations/1/access_tokens")
                .repositoriesUrl("https://api.github.com/installation/repositories")
                .htmlUrl("https://github.com/organizations/github/settings/installations/1")
                .appId(3_000_000_000L)
                .clientId("Iv1.ab1112223334445c")
                .targetId(3_000_000_000L)
                .targetType("Organization")
                .permissions(webhookAppPermissions())
                .events(List.of("event"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .singleFileName("config.yaml")
                .hasMultipleSingleFiles(true)
                .singleFilePaths(List.of("single_file_path"))
                .appSlug("github-actions")
                .suspendedBy(webhookSimpleUser())
                .suspendedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .contactEmail("\"test_13f1e99741e3e004@d7e1eb0bc0a1ba12.com\"")
                .build();
    }

    public static GitHubWebhookInstallationCreatedRepository webhookInstallationCreatedRepository() {
        return GitHubWebhookInstallationCreatedRepositoryBuilder.builder()
                .fullName("full_name")
                .id(3_000_000_000L)
                .name("name")
                .nodeId("node_id")
                .privateValue(true)
                .build();
    }

    public static GitHubWebhookIssue webhookIssue() {
        return GitHubWebhookIssueBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("https://api.github.com/repositories/42/issues/1")
                .repositoryUrl("repository_url")
                .labelsUrl("labels_url")
                .commentsUrl("comments_url")
                .eventsUrl("events_url")
                .htmlUrl("html_url")
                .number(1)
                .state("open")
                .status(webhookIssueStatus())
                .stateReason(GitHubWebhookIssueStateReason.COMPLETED)
                .title("Widget creation fails in Safari on OS X 10.8")
                .body(
                        "It looks like the new widget form is broken on Safari. When I try and create the widget, Safari crashes. This is reproducible on 10.8, but not 10.9. Maybe a browser bug?")
                .user(webhookSimpleUser())
                .labels(List.of(webhookIssueLabel()))
                .assignees(List.of(webhookSimpleUser()))
                .milestone(webhookPullRequestMilestone())
                .locked(true)
                .activeLockReason("active_lock_reason")
                .comments(1)
                .pullRequest(webhookIssuePullRequest())
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .draft(true)
                .closedBy(webhookSimpleUser())
                .bodyHtml("body_html")
                .bodyText("body_text")
                .timelineUrl("timeline_url")
                .type(webhookIssueType())
                .repository(webhookRepository())
                .performedViaGithubApp(webhookGitHubApp())
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .reactions(webhookReactions())
                .subIssuesSummary(webhookSubIssuesSummary())
                .parentIssueUrl("parent_issue_url")
                .pinnedComment(webhookIssueComment())
                .issueDependenciesSummary(webhookIssueDependenciesSummary())
                .issueFieldValues(List.of(webhookIssueFieldValue()))
                .build();
    }

    public static GitHubWebhookIssueAssignee webhookIssueAssignee() {
        return GitHubWebhookIssueAssigneeBuilder.builder()
                .avatarUrl("avatar_url")
                .deleted(true)
                .email("email")
                .eventsUrl("events_url")
                .followersUrl("followers_url")
                .followingUrl("following_url")
                .gistsUrl("gists_url")
                .gravatarId("gravatar_id")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .login("login")
                .name("name")
                .nodeId("node_id")
                .organizationsUrl("organizations_url")
                .receivedEventsUrl("received_events_url")
                .reposUrl("repos_url")
                .siteAdmin(true)
                .starredUrl("starred_url")
                .subscriptionsUrl("subscriptions_url")
                .type(GitHubWebhookIssueAssigneeType.BOT)
                .url("url")
                .userViewType("user_view_type")
                .build();
    }

    public static GitHubWebhookIssueComment webhookIssueComment() {
        return GitHubWebhookIssueCommentBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("https://api.github.com/repositories/42/issues/comments/1")
                .body("What version of Safari were you using when you observed this bug?")
                .bodyText("body_text")
                .bodyHtml("body_html")
                .htmlUrl("html_url")
                .user(webhookSimpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .issueUrl("issue_url")
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .performedViaGithubApp(webhookGitHubApp())
                .reactions(webhookReactions())
                .pin(webhookPinnedIssueComment())
                .minimized(webhookMinimizedIssueComment())
                .build();
    }

    public static GitHubWebhookIssueCommentEditedChanges webhookIssueCommentEditedChanges() {
        return GitHubWebhookIssueCommentEditedChangesBuilder.builder()
                .body(webhookIssuesEditedChangesBody())
                .build();
    }

    public static GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissions
            webhookIssueCommentEditedIssuePerformedViaGithubAppPermissions() {
        return GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder.builder()
                .actions(GitHubWebhookAppPermissionsActions.READ)
                .administration(GitHubWebhookAppPermissionsActions.READ)
                .checks(GitHubWebhookAppPermissionsActions.READ)
                .contentReferences(GitHubWebhookAppPermissionsActions.READ)
                .contents(GitHubWebhookAppPermissionsActions.READ)
                .deployments(GitHubWebhookAppPermissionsActions.READ)
                .discussions(GitHubWebhookAppPermissionsActions.READ)
                .emails(GitHubWebhookAppPermissionsActions.READ)
                .environments(GitHubWebhookAppPermissionsActions.READ)
                .issues(GitHubWebhookAppPermissionsActions.READ)
                .keys(GitHubWebhookAppPermissionsActions.READ)
                .members(GitHubWebhookAppPermissionsActions.READ)
                .metadata(GitHubWebhookAppPermissionsActions.READ)
                .organizationAdministration(GitHubWebhookAppPermissionsActions.READ)
                .organizationHooks(GitHubWebhookAppPermissionsActions.READ)
                .organizationPackages(GitHubWebhookAppPermissionsActions.READ)
                .organizationPlan(GitHubWebhookAppPermissionsActions.READ)
                .organizationProjects(GitHubWebhookAppPermissionsOrganizationProjects.READ)
                .organizationSecrets(GitHubWebhookAppPermissionsActions.READ)
                .organizationSelfHostedRunners(GitHubWebhookAppPermissionsActions.READ)
                .organizationUserBlocking(GitHubWebhookAppPermissionsActions.READ)
                .packages(GitHubWebhookAppPermissionsActions.READ)
                .pages(GitHubWebhookAppPermissionsActions.READ)
                .pullRequests(GitHubWebhookAppPermissionsActions.READ)
                .repositoryHooks(GitHubWebhookAppPermissionsActions.READ)
                .repositoryProjects(GitHubWebhookAppPermissionsActions.READ)
                .secretScanningAlerts(GitHubWebhookAppPermissionsActions.READ)
                .secrets(GitHubWebhookAppPermissionsActions.READ)
                .securityEvents(GitHubWebhookAppPermissionsActions.READ)
                .securityScanningAlert(GitHubWebhookAppPermissionsActions.READ)
                .singleFile(GitHubWebhookAppPermissionsActions.READ)
                .statuses(GitHubWebhookAppPermissionsActions.READ)
                .vulnerabilityAlerts(GitHubWebhookAppPermissionsActions.READ)
                .workflows(GitHubWebhookAppPermissionsActions.READ)
                .build();
    }

    public static GitHubWebhookIssueDependenciesSummary webhookIssueDependenciesSummary() {
        return GitHubWebhookIssueDependenciesSummaryBuilder.builder()
                .blockedBy(1)
                .blocking(1)
                .totalBlockedBy(1)
                .totalBlocking(1)
                .build();
    }

    public static GitHubWebhookIssueFieldValue webhookIssueFieldValue() {
        return GitHubWebhookIssueFieldValueBuilder.builder()
                .issueFieldId(3_000_000_000L)
                .issueFieldName("Priority")
                .nodeId("IFT_GDKND")
                .dataType(GitHubWebhookIssueFieldValueDataType.TEXT)
                .value(GitHubWebhookIssueFieldValueValue.of("text"))
                .singleSelectOption(webhookIssueFieldValueMultiSelectOption())
                .multiSelectOptions(List.of(webhookIssueFieldValueMultiSelectOption()))
                .build();
    }

    public static GitHubWebhookIssueFieldValueMultiSelectOption webhookIssueFieldValueMultiSelectOption() {
        return GitHubWebhookIssueFieldValueMultiSelectOptionBuilder.builder()
                .id(3_000_000_000L)
                .name("High")
                .color("red")
                .build();
    }

    public static GitHubWebhookIssueLabel webhookIssueLabel() {
        return GitHubWebhookIssueLabelBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("url")
                .name("name")
                .description("description")
                .color("color")
                .defaultValue(true)
                .archivedBy(webhookSimpleUser())
                .build();
    }

    public static GitHubWebhookIssuePerformedViaGithubApp webhookIssuePerformedViaGithubApp() {
        return GitHubWebhookIssuePerformedViaGithubAppBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .events(List.of(GitHubWebhookAppEvent.BRANCH_PROTECTION_RULE))
                .externalUrl("external_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .nodeId("node_id")
                .owner(webhookUser())
                .permissions(webhookIssuesLockedIssuePerformedViaGithubAppPermissions())
                .slug("slug")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubWebhookIssuePullRequest webhookIssuePullRequest() {
        return GitHubWebhookIssuePullRequestBuilder.builder()
                .diffUrl("diff_url")
                .htmlUrl("html_url")
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .patchUrl("patch_url")
                .url("url")
                .build();
    }

    public static GitHubWebhookIssueReactions webhookIssueReactions() {
        return GitHubWebhookIssueReactionsBuilder.builder()
                .plusOne(1)
                .minusOne(1)
                .confused(1)
                .eyes(1)
                .heart(1)
                .hooray(1)
                .laugh(1)
                .rocket(1)
                .totalCount(1)
                .url("url")
                .build();
    }

    public static GitHubWebhookIssueStatus webhookIssueStatus() {
        return GitHubWebhookIssueStatusBuilder.builder()
                .id(3_000_000_000L)
                .name("In progress")
                .category("started")
                .build();
    }

    public static GitHubWebhookIssueType webhookIssueType() {
        return GitHubWebhookIssueTypeBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .name("name")
                .description("description")
                .color(GitHubWebhookIssueTypeColor.GRAY)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .isEnabled(true)
                .build();
    }

    public static GitHubWebhookIssuesEditedChanges webhookIssuesEditedChanges() {
        return GitHubWebhookIssuesEditedChangesBuilder.builder()
                .body(webhookIssuesEditedChangesBody())
                .title(webhookIssuesEditedChangesBody())
                .build();
    }

    public static GitHubWebhookIssuesEditedChangesBody webhookIssuesEditedChangesBody() {
        return GitHubWebhookIssuesEditedChangesBodyBuilder.builder()
                .from("from")
                .build();
    }

    public static GitHubWebhookIssuesEditedIssueAssignee webhookIssuesEditedIssueAssignee() {
        return GitHubWebhookIssuesEditedIssueAssigneeBuilder.builder()
                .avatarUrl("avatar_url")
                .deleted(true)
                .email("email")
                .eventsUrl("events_url")
                .followersUrl("followers_url")
                .followingUrl("following_url")
                .gistsUrl("gists_url")
                .gravatarId("gravatar_id")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .login("login")
                .name("name")
                .nodeId("node_id")
                .organizationsUrl("organizations_url")
                .receivedEventsUrl("received_events_url")
                .reposUrl("repos_url")
                .siteAdmin(true)
                .starredUrl("starred_url")
                .subscriptionsUrl("subscriptions_url")
                .type(GitHubWebhookIssueAssigneeType.BOT)
                .url("url")
                .build();
    }

    public static GitHubWebhookIssuesLockedIssuePerformedViaGithubAppPermissions
            webhookIssuesLockedIssuePerformedViaGithubAppPermissions() {
        return GitHubWebhookIssuesLockedIssuePerformedViaGithubAppPermissionsBuilder.builder()
                .actions(GitHubWebhookAppPermissionsActions.READ)
                .administration(GitHubWebhookAppPermissionsActions.READ)
                .checks(GitHubWebhookAppPermissionsActions.READ)
                .contentReferences(GitHubWebhookAppPermissionsActions.READ)
                .contents(GitHubWebhookAppPermissionsActions.READ)
                .deployments(GitHubWebhookAppPermissionsActions.READ)
                .discussions(GitHubWebhookAppPermissionsActions.READ)
                .emails(GitHubWebhookAppPermissionsActions.READ)
                .environments(GitHubWebhookAppPermissionsActions.READ)
                .issues(GitHubWebhookAppPermissionsActions.READ)
                .keys(GitHubWebhookAppPermissionsActions.READ)
                .members(GitHubWebhookAppPermissionsActions.READ)
                .metadata(GitHubWebhookAppPermissionsActions.READ)
                .organizationAdministration(GitHubWebhookAppPermissionsActions.READ)
                .organizationHooks(GitHubWebhookAppPermissionsActions.READ)
                .organizationPackages(GitHubWebhookAppPermissionsActions.READ)
                .organizationPlan(GitHubWebhookAppPermissionsActions.READ)
                .organizationProjects(GitHubWebhookAppPermissionsActions.READ)
                .organizationSecrets(GitHubWebhookAppPermissionsActions.READ)
                .organizationSelfHostedRunners(GitHubWebhookAppPermissionsActions.READ)
                .organizationUserBlocking(GitHubWebhookAppPermissionsActions.READ)
                .packages(GitHubWebhookAppPermissionsActions.READ)
                .pages(GitHubWebhookAppPermissionsActions.READ)
                .pullRequests(GitHubWebhookAppPermissionsActions.READ)
                .repositoryHooks(GitHubWebhookAppPermissionsActions.READ)
                .repositoryProjects(GitHubWebhookAppPermissionsActions.READ)
                .secretScanningAlerts(GitHubWebhookAppPermissionsActions.READ)
                .secrets(GitHubWebhookAppPermissionsActions.READ)
                .securityEvents(GitHubWebhookAppPermissionsActions.READ)
                .securityScanningAlert(GitHubWebhookAppPermissionsActions.READ)
                .singleFile(GitHubWebhookAppPermissionsActions.READ)
                .statuses(GitHubWebhookAppPermissionsActions.READ)
                .vulnerabilityAlerts(GitHubWebhookAppPermissionsActions.READ)
                .workflows(GitHubWebhookAppPermissionsActions.READ)
                .build();
    }

    public static GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissions
            webhookIssuesReopenedIssuePerformedViaGithubAppPermissions() {
        return GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder.builder()
                .actions(GitHubWebhookAppPermissionsActions.READ)
                .administration(GitHubWebhookAppPermissionsActions.READ)
                .checks(GitHubWebhookAppPermissionsActions.READ)
                .contentReferences(GitHubWebhookAppPermissionsActions.READ)
                .contents(GitHubWebhookAppPermissionsActions.READ)
                .deployments(GitHubWebhookAppPermissionsActions.READ)
                .discussions(GitHubWebhookAppPermissionsActions.READ)
                .emails(GitHubWebhookAppPermissionsActions.READ)
                .environments(GitHubWebhookAppPermissionsActions.READ)
                .issues(GitHubWebhookAppPermissionsActions.READ)
                .keys(GitHubWebhookAppPermissionsActions.READ)
                .members(GitHubWebhookAppPermissionsActions.READ)
                .metadata(GitHubWebhookAppPermissionsActions.READ)
                .organizationAdministration(GitHubWebhookAppPermissionsActions.READ)
                .organizationHooks(GitHubWebhookAppPermissionsActions.READ)
                .organizationPackages(GitHubWebhookAppPermissionsActions.READ)
                .organizationPlan(GitHubWebhookAppPermissionsActions.READ)
                .organizationProjects(GitHubWebhookAppPermissionsOrganizationProjects.READ)
                .organizationSecrets(GitHubWebhookAppPermissionsActions.READ)
                .organizationSelfHostedRunners(GitHubWebhookAppPermissionsActions.READ)
                .organizationUserBlocking(GitHubWebhookAppPermissionsActions.READ)
                .packages(GitHubWebhookAppPermissionsActions.READ)
                .pages(GitHubWebhookAppPermissionsActions.READ)
                .pullRequests(GitHubWebhookAppPermissionsActions.READ)
                .repositoryHooks(GitHubWebhookAppPermissionsActions.READ)
                .repositoryProjects(GitHubWebhookAppPermissionsOrganizationProjects.READ)
                .secretScanningAlerts(GitHubWebhookAppPermissionsActions.READ)
                .secrets(GitHubWebhookAppPermissionsActions.READ)
                .securityEvents(GitHubWebhookAppPermissionsActions.READ)
                .securityScanningAlert(GitHubWebhookAppPermissionsActions.READ)
                .singleFile(GitHubWebhookAppPermissionsActions.READ)
                .statuses(GitHubWebhookAppPermissionsActions.READ)
                .vulnerabilityAlerts(GitHubWebhookAppPermissionsActions.READ)
                .workflows(GitHubWebhookAppPermissionsActions.READ)
                .build();
    }

    public static GitHubWebhookLabel webhookLabel() {
        return GitHubWebhookLabelBuilder.builder()
                .color("color")
                .defaultValue(true)
                .description("description")
                .id(3_000_000_000L)
                .name("name")
                .nodeId("node_id")
                .url("url")
                .build();
    }

    public static GitHubWebhookLicense webhookLicense() {
        return GitHubWebhookLicenseBuilder.builder()
                .key("key")
                .name("name")
                .nodeId("node_id")
                .spdxId("spdx_id")
                .url("url")
                .build();
    }

    public static GitHubWebhookLicenseComplianceAlertClosureRequestData
            webhookLicenseComplianceAlertClosureRequestData() {
        return GitHubWebhookLicenseComplianceAlertClosureRequestDataBuilder.builder()
                .type(GitHubWebhookLicenseComplianceAlertClosureRequestDataType.LICENSE_COMPLIANCE_DISMISSAL)
                .data(List.of(webhookDependabotAlertDismissalRequestDataItem()))
                .build();
    }

    public static GitHubWebhookLicenseSimple webhookLicenseSimple() {
        return GitHubWebhookLicenseSimpleBuilder.builder()
                .key("mit")
                .name("MIT License")
                .url("https://api.github.com/licenses/mit")
                .spdxId("MIT")
                .nodeId("MDc6TGljZW5zZW1pdA==")
                .htmlUrl("html_url")
                .build();
    }

    public static GitHubWebhookLink webhookLink() {
        return GitHubWebhookLinkBuilder.builder().href("href").build();
    }

    public static GitHubWebhookMemberEditedChangesPermission webhookMemberEditedChangesPermission() {
        return GitHubWebhookMemberEditedChangesPermissionBuilder.builder()
                .from("from")
                .to("to")
                .build();
    }

    public static GitHubWebhookMilestone webhookMilestone() {
        return GitHubWebhookMilestoneBuilder.builder()
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedIssues(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .creator(webhookIssueAssignee())
                .description("description")
                .dueOn(Instant.parse("2026-01-01T00:00:00Z"))
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .labelsUrl("labels_url")
                .nodeId("node_id")
                .number(1)
                .openIssues(1)
                .state(GitHubWebhookMilestoneState.OPEN)
                .title("title")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }

    public static GitHubWebhookMinimizedIssueComment webhookMinimizedIssueComment() {
        return GitHubWebhookMinimizedIssueCommentBuilder.builder()
                .reason("low-quality")
                .build();
    }

    public static GitHubWebhookOrganizationSimple webhookOrganizationSimple() {
        return GitHubWebhookOrganizationSimpleBuilder.builder()
                .login("github")
                .id(3_000_000_000L)
                .nodeId("MDEyOk9yZ2FuaXphdGlvbjE=")
                .url("https://api.github.com/orgs/github")
                .reposUrl("https://api.github.com/orgs/github/repos")
                .eventsUrl("https://api.github.com/orgs/github/events")
                .hooksUrl("https://api.github.com/orgs/github/hooks")
                .issuesUrl("https://api.github.com/orgs/github/issues")
                .membersUrl("https://api.github.com/orgs/github/members{/member}")
                .publicMembersUrl("https://api.github.com/orgs/github/public_members{/member}")
                .avatarUrl("https://github.com/images/error/octocat_happy.gif")
                .description("A great organization")
                .build();
    }

    public static GitHubWebhookPackagePublishedPackagePackageVersionPackageFile
            webhookPackagePublishedPackagePackageVersionPackageFile() {
        return GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder.builder()
                .contentType("content_type")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .downloadUrl("download_url")
                .id(3_000_000_000L)
                .md5("md5")
                .name("name")
                .sha1("sha1")
                .sha256("sha256")
                .size(3_000_000_000L)
                .state("state")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata
            webhookPackageUpdatedPackagePackageVersionDockerMetadata() {
        return GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadataBuilder.builder()
                .tags(List.of("tag"))
                .build();
    }

    public static GitHubWebhookPackageVersionContainerMetadata webhookPackageVersionContainerMetadata() {
        return GitHubWebhookPackageVersionContainerMetadataBuilder.builder()
                .labels(Map.of("key", "value"))
                .manifest(Map.of("key", "value"))
                .tag(webhookPackageVersionContainerMetadataTag())
                .build();
    }

    public static GitHubWebhookPackageVersionContainerMetadataTag webhookPackageVersionContainerMetadataTag() {
        return GitHubWebhookPackageVersionContainerMetadataTagBuilder.builder()
                .digest("digest")
                .name("name")
                .build();
    }

    public static GitHubWebhookPinnedIssueComment webhookPinnedIssueComment() {
        return GitHubWebhookPinnedIssueCommentBuilder.builder()
                .pinnedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .pinnedBy(webhookSimpleUser())
                .build();
    }

    public static GitHubWebhookProjectCardEditedChangesNote webhookProjectCardEditedChangesNote() {
        return GitHubWebhookProjectCardEditedChangesNoteBuilder.builder()
                .from("from")
                .build();
    }

    public static GitHubWebhookProjectsV2StatusUpdate webhookProjectsV2StatusUpdate() {
        return GitHubWebhookProjectsV2StatusUpdateBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .projectNodeId("project_node_id")
                .creator(webhookSimpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status(GitHubWebhookProjectsV2StatusUpdateStatus.INACTIVE)
                .startDate(LocalDate.parse("2026-01-01"))
                .targetDate(LocalDate.parse("2026-01-01"))
                .body("The project is off to a great start!")
                .build();
    }

    public static GitHubWebhookPullRequestAutoMerge webhookPullRequestAutoMerge() {
        return GitHubWebhookPullRequestAutoMergeBuilder.builder()
                .commitMessage("commit_message")
                .commitTitle("commit_title")
                .enabledBy(webhookUser())
                .mergeMethod(GitHubWebhookPullRequestAutoMergeMergeMethod.MERGE)
                .build();
    }

    public static GitHubWebhookPullRequestBase webhookPullRequestBase() {
        return GitHubWebhookPullRequestBaseBuilder.builder()
                .label("label")
                .ref("ref")
                .repo(webhookRepository())
                .sha("sha")
                .user(webhookSimpleUser())
                .build();
    }

    public static GitHubWebhookPullRequestLabel webhookPullRequestLabel() {
        return GitHubWebhookPullRequestLabelBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("url")
                .name("name")
                .description("description")
                .color("color")
                .defaultValue(true)
                .archivedBy(webhookSimpleUser())
                .build();
    }

    public static GitHubWebhookPullRequestLabeledLabel webhookPullRequestLabeledLabel() {
        return GitHubWebhookPullRequestLabeledLabelBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDU6TGFiZWwyMDgwNDU5NDY=")
                .url("https://api.github.com/repositories/42/labels/bug")
                .name("bug")
                .description("Something isn't working")
                .color("FFFFFF")
                .defaultValue(true)
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .archivedBy(webhookSimpleUser())
                .build();
    }

    public static GitHubWebhookPullRequestLinks webhookPullRequestLinks() {
        return GitHubWebhookPullRequestLinksBuilder.builder()
                .comments(webhookLink())
                .commits(webhookLink())
                .statuses(webhookLink())
                .html(webhookLink())
                .issue(webhookLink())
                .reviewComments(webhookLink())
                .reviewComment(webhookLink())
                .self(webhookLink())
                .build();
    }

    public static GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeam
            webhookPullRequestLockedPullRequestRequestedReviewersTeam() {
        return GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder.builder()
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
                .repositoriesUrl("repositories_url")
                .slug("slug")
                .url("url")
                .build();
    }

    public static GitHubWebhookPullRequestMilestone webhookPullRequestMilestone() {
        return GitHubWebhookPullRequestMilestoneBuilder.builder()
                .url("https://api.github.com/repos/octocat/Hello-World/milestones/1")
                .htmlUrl("https://github.com/octocat/Hello-World/milestones/v1.0")
                .labelsUrl("https://api.github.com/repos/octocat/Hello-World/milestones/1/labels")
                .id(3_000_000_000L)
                .nodeId("MDk6TWlsZXN0b25lMTAwMjYwNA==")
                .number(1)
                .state(GitHubWebhookMilestoneState.OPEN)
                .title("v1.0")
                .description("Tracking milestone for version 1.0")
                .creator(webhookSimpleUser())
                .openIssues(1)
                .closedIssues(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dueOn(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeam
            webhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeam() {
        return GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder.builder()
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
                .repositoriesUrl("repositories_url")
                .slug("slug")
                .url("url")
                .build();
    }

    public static GitHubWebhookPullRequestReviewCommentLinks webhookPullRequestReviewCommentLinks() {
        return GitHubWebhookPullRequestReviewCommentLinksBuilder.builder()
                .html(webhookLink())
                .pullRequest(webhookLink())
                .self(webhookLink())
                .build();
    }

    public static GitHubWebhookPullRequestStack webhookPullRequestStack() {
        return GitHubWebhookPullRequestStackBuilder.builder()
                .base(webhookPullRequestStackBase())
                .size(3_000_000_000L)
                .position(1)
                .id(3_000_000_000L)
                .number(1)
                .build();
    }

    public static GitHubWebhookPullRequestStackBase webhookPullRequestStackBase() {
        return GitHubWebhookPullRequestStackBaseBuilder.builder()
                .ref("ref")
                .sha("sha")
                .build();
    }

    public static GitHubWebhookPushRulesetBypassExemptionRequestData webhookPushRulesetBypassExemptionRequestData() {
        return GitHubWebhookPushRulesetBypassExemptionRequestDataBuilder.builder()
                .type(GitHubWebhookPushRulesetBypassExemptionRequestDataType.PUSH_RULESET_BYPASS)
                .data(List.of(webhookPushRulesetBypassExemptionRequestDataItem()))
                .build();
    }

    public static GitHubWebhookPushRulesetBypassExemptionRequestDataItem
            webhookPushRulesetBypassExemptionRequestDataItem() {
        return GitHubWebhookPushRulesetBypassExemptionRequestDataItemBuilder.builder()
                .rulesetId(3_000_000_000L)
                .rulesetName("ruleset_name")
                .totalViolations(1)
                .ruleType("rule_type")
                .build();
    }

    public static GitHubWebhookReactions webhookReactions() {
        return GitHubWebhookReactionsBuilder.builder()
                .plusOne(1)
                .minusOne(1)
                .confused(1)
                .eyes(1)
                .heart(1)
                .hooray(1)
                .laugh(1)
                .rocket(1)
                .totalCount(1)
                .url("url")
                .build();
    }

    public static GitHubWebhookRepoRef webhookRepoRef() {
        return GitHubWebhookRepoRefBuilder.builder()
                .id(3_000_000_000L)
                .url("url")
                .name("name")
                .build();
    }

    public static GitHubWebhookRepository webhookRepository() {
        return GitHubWebhookRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDEwOlJlcG9zaXRvcnkxMjk2MjY5")
                .name("Team Environment")
                .fullName("octocat/Hello-World")
                .license(webhookLicenseSimple())
                .forks(1)
                .permissions(webhookRepositoryPermissions())
                .owner(webhookSimpleUser())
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
                .visibility("visibility")
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .allowRebaseMerge(true)
                .tempCloneToken("temp_clone_token")
                .allowSquashMerge(true)
                .allowAutoMerge(true)
                .deleteBranchOnMerge(true)
                .allowUpdateBranch(true)
                .squashMergeCommitTitle(GitHubWebhookRepositorySquashMergeCommitTitle.PR_TITLE)
                .squashMergeCommitMessage(GitHubWebhookRepositorySquashMergeCommitMessage.PR_BODY)
                .mergeCommitTitle(GitHubWebhookRepositoryMergeCommitTitle.PR_TITLE)
                .mergeCommitMessage(GitHubWebhookRepositoryMergeCommitMessage.PR_BODY)
                .allowMergeCommit(true)
                .allowForking(true)
                .webCommitSignoffRequired(true)
                .openIssues(1)
                .watchers(1)
                .starredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .anonymousAccessEnabled(true)
                .codeSearchIndexStatus(webhookRepositoryCodeSearchIndexStatus())
                .build();
    }

    public static GitHubWebhookRepositoryCodeSearchIndexStatus webhookRepositoryCodeSearchIndexStatus() {
        return GitHubWebhookRepositoryCodeSearchIndexStatusBuilder.builder()
                .lexicalSearchOk(true)
                .lexicalCommitSha("lexical_commit_sha")
                .build();
    }

    public static GitHubWebhookRepositoryEditedChangesTopics webhookRepositoryEditedChangesTopics() {
        return GitHubWebhookRepositoryEditedChangesTopicsBuilder.builder()
                .from(List.of("from"))
                .build();
    }

    public static GitHubWebhookRepositoryPermissions webhookRepositoryPermissions() {
        return GitHubWebhookRepositoryPermissionsBuilder.builder()
                .admin(true)
                .pull(true)
                .triage(true)
                .push(true)
                .maintain(true)
                .build();
    }

    public static GitHubWebhookRepositoryTemplateRepository webhookRepositoryTemplateRepository() {
        return GitHubWebhookRepositoryTemplateRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .name("name")
                .fullName("full_name")
                .owner(webhookRepositoryTemplateRepositoryOwner())
                .privateValue(true)
                .htmlUrl("html_url")
                .description("description")
                .fork(true)
                .url("url")
                .archiveUrl("archive_url")
                .assigneesUrl("assignees_url")
                .blobsUrl("blobs_url")
                .branchesUrl("branches_url")
                .collaboratorsUrl("collaborators_url")
                .commentsUrl("comments_url")
                .commitsUrl("commits_url")
                .compareUrl("compare_url")
                .contentsUrl("contents_url")
                .contributorsUrl("contributors_url")
                .deploymentsUrl("deployments_url")
                .downloadsUrl("downloads_url")
                .eventsUrl("events_url")
                .forksUrl("forks_url")
                .gitCommitsUrl("git_commits_url")
                .gitRefsUrl("git_refs_url")
                .gitTagsUrl("git_tags_url")
                .gitUrl("git_url")
                .issueCommentUrl("issue_comment_url")
                .issueEventsUrl("issue_events_url")
                .issuesUrl("issues_url")
                .keysUrl("keys_url")
                .labelsUrl("labels_url")
                .languagesUrl("languages_url")
                .mergesUrl("merges_url")
                .milestonesUrl("milestones_url")
                .notificationsUrl("notifications_url")
                .pullsUrl("pulls_url")
                .releasesUrl("releases_url")
                .sshUrl("ssh_url")
                .stargazersUrl("stargazers_url")
                .statusesUrl("statuses_url")
                .subscribersUrl("subscribers_url")
                .subscriptionUrl("subscription_url")
                .tagsUrl("tags_url")
                .teamsUrl("teams_url")
                .treesUrl("trees_url")
                .cloneUrl("clone_url")
                .mirrorUrl("mirror_url")
                .hooksUrl("hooks_url")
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
                .hasDownloads(true)
                .archived(true)
                .disabled(true)
                .visibility("visibility")
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .permissions(webhookRepositoryTemplateRepositoryPermissions())
                .allowRebaseMerge(true)
                .tempCloneToken("temp_clone_token")
                .allowSquashMerge(true)
                .allowAutoMerge(true)
                .deleteBranchOnMerge(true)
                .allowUpdateBranch(true)
                .squashMergeCommitTitle(GitHubWebhookRepositorySquashMergeCommitTitle.PR_TITLE)
                .squashMergeCommitMessage(GitHubWebhookRepositorySquashMergeCommitMessage.PR_BODY)
                .mergeCommitTitle(GitHubWebhookRepositoryMergeCommitTitle.PR_TITLE)
                .mergeCommitMessage(GitHubWebhookRepositoryMergeCommitMessage.PR_BODY)
                .allowMergeCommit(true)
                .subscribersCount(1)
                .networkCount(1)
                .build();
    }

    public static GitHubWebhookRepositoryTemplateRepositoryOwner webhookRepositoryTemplateRepositoryOwner() {
        return GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder.builder()
                .login("login")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .avatarUrl("avatar_url")
                .gravatarId("gravatar_id")
                .url("url")
                .htmlUrl("html_url")
                .followersUrl("followers_url")
                .followingUrl("following_url")
                .gistsUrl("gists_url")
                .starredUrl("starred_url")
                .subscriptionsUrl("subscriptions_url")
                .organizationsUrl("organizations_url")
                .reposUrl("repos_url")
                .eventsUrl("events_url")
                .receivedEventsUrl("received_events_url")
                .type("type")
                .siteAdmin(true)
                .build();
    }

    public static GitHubWebhookRepositoryTemplateRepositoryPermissions
            webhookRepositoryTemplateRepositoryPermissions() {
        return GitHubWebhookRepositoryTemplateRepositoryPermissionsBuilder.builder()
                .admin(true)
                .maintain(true)
                .push(true)
                .triage(true)
                .pull(true)
                .build();
    }

    public static GitHubWebhookReviewComment webhookReviewComment() {
        return GitHubWebhookReviewCommentBuilder.builder()
                .links(webhookPullRequestReviewCommentLinks())
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .body("body")
                .commitId("commit_id")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .diffHunk("diff_hunk")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .inReplyToId(3_000_000_000L)
                .line(1)
                .nodeId("node_id")
                .originalCommitId("original_commit_id")
                .originalLine(1)
                .originalPosition(1)
                .originalStartLine(1)
                .path("path")
                .position(1)
                .pullRequestReviewId(3_000_000_000L)
                .pullRequestUrl("pull_request_url")
                .reactions(webhookReactions())
                .side(GitHubWebhookPullRequestReviewCommentSide.LEFT)
                .startLine(1)
                .startSide(GitHubWebhookPullRequestReviewCommentSide.LEFT)
                .subjectType(GitHubWebhookPullRequestReviewCommentSubjectType.LINE)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .user(webhookUser())
                .build();
    }

    public static GitHubWebhookRubyGemsMetadata webhookRubyGemsMetadata() {
        return GitHubWebhookRubyGemsMetadataBuilder.builder()
                .name("name")
                .description("description")
                .readme("readme")
                .homepage("homepage")
                .versionInfo(webhookRubyGemsMetadataVersionInfo())
                .platform("platform")
                .metadata(Map.of("key", "value"))
                .repo("repo")
                .dependencies(List.of(Map.of("key", "value")))
                .commitOid("commit_oid")
                .build();
    }

    public static GitHubWebhookRubyGemsMetadataVersionInfo webhookRubyGemsMetadataVersionInfo() {
        return GitHubWebhookRubyGemsMetadataVersionInfoBuilder.builder()
                .version("version")
                .build();
    }

    public static GitHubWebhookSecretScanningAlertCreatedAlert webhookSecretScanningAlertCreatedAlert() {
        return GitHubWebhookSecretScanningAlertCreatedAlertBuilder.builder()
                .number(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .htmlUrl("html_url")
                .locationsUrl("locations_url")
                .resolution(GitHubWebhookSecretScanningAlertCreatedAlertResolution.FALSE_POSITIVE)
                .resolvedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .resolvedBy(webhookSimpleUser())
                .resolutionComment("resolution_comment")
                .secretType("secret_type")
                .secretTypeDisplayName("secret_type_display_name")
                .provider("provider")
                .providerSlug("provider_slug")
                .secretCategory(GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory.DEFAULT)
                .validity(GitHubWebhookPublicMonitoringAlertWebhookValidity.ACTIVE)
                .pushProtectionBypassed(true)
                .pushProtectionBypassedBy(webhookSimpleUser())
                .pushProtectionBypassedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .pushProtectionBypassRequestReviewer(webhookSimpleUser())
                .pushProtectionBypassRequestReviewerComment("push_protection_bypass_request_reviewer_comment")
                .pushProtectionBypassRequestComment("push_protection_bypass_request_comment")
                .pushProtectionBypassRequestHtmlUrl("push_protection_bypass_request_html_url")
                .publiclyLeaked(true)
                .multiRepo(true)
                .assignedTo(webhookSimpleUser())
                .closureRequestComment("closure_request_comment")
                .closureRequestReviewerComment("closure_request_reviewer_comment")
                .closureRequestReviewer(webhookSimpleUser())
                .metadata(List.of(webhookSecretScanningAlertCreatedAlertMetadata()))
                .build();
    }

    public static GitHubWebhookSecretScanningAlertCreatedAlertMetadata
            webhookSecretScanningAlertCreatedAlertMetadata() {
        return GitHubWebhookSecretScanningAlertCreatedAlertMetadataBuilder.builder()
                .key("key")
                .value("value")
                .build();
    }

    public static GitHubWebhookSecretScanningAlertDismissalRequestData
            webhookSecretScanningAlertDismissalRequestData() {
        return GitHubWebhookSecretScanningAlertDismissalRequestDataBuilder.builder()
                .type(GitHubWebhookSecretScanningAlertDismissalRequestDataType.SECRET_SCANNING_CLOSURE)
                .data(List.of(webhookSecretScanningAlertDismissalRequestDataItem()))
                .build();
    }

    public static GitHubWebhookSecretScanningAlertDismissalRequestDataItem
            webhookSecretScanningAlertDismissalRequestDataItem() {
        return GitHubWebhookSecretScanningAlertDismissalRequestDataItemBuilder.builder()
                .reason(GitHubWebhookSecretScanningAlertDismissalRequestDataItemReason.FIXED_LATER)
                .secretType("secret_type")
                .alertNumber("alert_number")
                .build();
    }

    public static GitHubWebhookSecretScanningPushProtectionExemptionRequestData
            webhookSecretScanningPushProtectionExemptionRequestData() {
        return GitHubWebhookSecretScanningPushProtectionExemptionRequestDataBuilder.builder()
                .type(GitHubWebhookSecretScanningPushProtectionExemptionRequestDataType.SECRET_SCANNING)
                .data(List.of(webhookSecretScanningPushProtectionExemptionRequestDataItem()))
                .build();
    }

    public static GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItem
            webhookSecretScanningPushProtectionExemptionRequestDataItem() {
        return GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemBuilder.builder()
                .secretType("secret_type")
                .locations(List.of(webhookSecretScanningPushProtectionExemptionRequestDataItemLocation()))
                .build();
    }

    public static GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocation
            webhookSecretScanningPushProtectionExemptionRequestDataItemLocation() {
        return GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocationBuilder.builder()
                .commit("commit")
                .branch("branch")
                .path("path")
                .build();
    }

    public static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities
            webhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities() {
        return GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesBuilder.builder()
                .cvssV3(webhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3())
                .cvssV4(webhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3())
                .build();
    }

    public static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3
            webhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3() {
        return GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3Builder.builder()
                .vectorString("vector_string")
                .score(1.5)
                .build();
    }

    public static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe
            webhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe() {
        return GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweBuilder.builder()
                .cweId("cwe_id")
                .name("name")
                .build();
    }

    public static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReference
            webhookSecurityAdvisoryUpdatedSecurityAdvisoryReference() {
        return GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReferenceBuilder.builder()
                .url("url")
                .build();
    }

    public static GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptions
            webhookSecurityAndAnalysisSecretScanningDelegatedBypassOptions() {
        return GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsBuilder.builder()
                .reviewers(List.of(webhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewer()))
                .build();
    }

    public static GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewer
            webhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewer() {
        return GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerBuilder.builder()
                .reviewerId(3_000_000_000L)
                .reviewerType(GitHubWebhookOptionsReviewerReviewerType.TEAM)
                .mode(GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerMode.ALWAYS)
                .build();
    }

    public static GitHubWebhookSimpleCommit webhookSimpleCommit() {
        return GitHubWebhookSimpleCommitBuilder.builder()
                .author(webhookCommitter())
                .committer(webhookCommitter())
                .id("id")
                .message("message")
                .timestamp(OffsetDateTime.parse("2026-01-01T00:00:00Z"))
                .treeId("tree_id")
                .build();
    }

    public static GitHubWebhookSimpleInstallation webhookSimpleInstallation() {
        return GitHubWebhookSimpleInstallationBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDQ6VXNlcjU4MzIzMQ==")
                .build();
    }

    public static GitHubWebhookSimplePullRequestRequestedReviewersTeam
            webhookSimplePullRequestRequestedReviewersTeam() {
        return GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder.builder()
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
                .repositoriesUrl("repositories_url")
                .slug("slug")
                .url("url")
                .build();
    }

    public static GitHubWebhookSimpleUser webhookSimpleUser() {
        return GitHubWebhookSimpleUserBuilder.builder()
                .name("name")
                .email("email")
                .login("octocat")
                .id(3_000_000_000L)
                .nodeId("MDQ6VXNlcjE=")
                .avatarUrl("https://github.com/images/error/octocat_happy.gif")
                .gravatarId("41d064eb2195891e12d0413f63227ea7")
                .url("https://api.github.com/users/octocat")
                .htmlUrl("https://github.com/octocat")
                .followersUrl("https://api.github.com/users/octocat/followers")
                .followingUrl("https://api.github.com/users/octocat/following{/other_user}")
                .gistsUrl("https://api.github.com/users/octocat/gists{/gist_id}")
                .starredUrl("https://api.github.com/users/octocat/starred{/owner}{/repo}")
                .subscriptionsUrl("https://api.github.com/users/octocat/subscriptions")
                .organizationsUrl("https://api.github.com/users/octocat/orgs")
                .reposUrl("https://api.github.com/users/octocat/repos")
                .eventsUrl("https://api.github.com/users/octocat/events{/privacy}")
                .receivedEventsUrl("https://api.github.com/users/octocat/received_events")
                .type("User")
                .siteAdmin(true)
                .starredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .userViewType("public")
                .build();
    }

    public static GitHubWebhookSubIssuesSummary webhookSubIssuesSummary() {
        return GitHubWebhookSubIssuesSummaryBuilder.builder()
                .total(1)
                .completed(1)
                .percentCompleted(1)
                .build();
    }

    public static GitHubWebhookTeam webhookTeam() {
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
                .repositoriesUrl("repositories_url")
                .slug("slug")
                .url("url")
                .build();
    }

    public static GitHubWebhookTeamParent webhookTeamParent() {
        return GitHubWebhookTeamParentBuilder.builder()
                .description("description")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .membersUrl("members_url")
                .name("name")
                .nodeId("node_id")
                .permission("permission")
                .privacy(GitHubWebhookTeamPrivacy.OPEN)
                .repositoriesUrl("repositories_url")
                .slug("slug")
                .url("url")
                .build();
    }

    public static GitHubWebhookTeamSimple webhookTeamSimple() {
        return GitHubWebhookTeamSimpleBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDQ6VGVhbTE=")
                .url("https://api.github.com/organizations/1/team/1")
                .membersUrl("https://api.github.com/organizations/1/team/1/members{/member}")
                .name("Justice League")
                .description("A great team.")
                .permission("admin")
                .privacy("closed")
                .notificationSetting("notifications_enabled")
                .htmlUrl("https://github.com/orgs/rails/teams/core")
                .repositoriesUrl("https://api.github.com/organizations/1/team/1/repos")
                .slug("justice-league")
                .ldapDn("uid=example,ou=users,dc=github,dc=com")
                .type(GitHubWebhookTeamType.ENTERPRISE)
                .organizationId(3_000_000_000L)
                .enterpriseId(3_000_000_000L)
                .build();
    }

    public static GitHubWebhookUser webhookUser() {
        return GitHubWebhookUserBuilder.builder()
                .avatarUrl("avatar_url")
                .deleted(true)
                .email("email")
                .eventsUrl("events_url")
                .followersUrl("followers_url")
                .followingUrl("following_url")
                .gistsUrl("gists_url")
                .gravatarId("gravatar_id")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .login("login")
                .name("name")
                .nodeId("node_id")
                .organizationsUrl("organizations_url")
                .receivedEventsUrl("received_events_url")
                .reposUrl("repos_url")
                .siteAdmin(true)
                .starredUrl("starred_url")
                .subscriptionsUrl("subscriptions_url")
                .type(GitHubWebhookUserType.BOT)
                .url("url")
                .userViewType("user_view_type")
                .build();
    }

    public static GitHubWebhookUserWithoutViewType webhookUserWithoutViewType() {
        return GitHubWebhookUserWithoutViewTypeBuilder.builder()
                .avatarUrl("avatar_url")
                .deleted(true)
                .email("email")
                .eventsUrl("events_url")
                .followersUrl("followers_url")
                .followingUrl("following_url")
                .gistsUrl("gists_url")
                .gravatarId("gravatar_id")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .login("login")
                .name("name")
                .nodeId("node_id")
                .organizationsUrl("organizations_url")
                .receivedEventsUrl("received_events_url")
                .reposUrl("repos_url")
                .siteAdmin(true)
                .starredUrl("starred_url")
                .subscriptionsUrl("subscriptions_url")
                .type(GitHubWebhookUserType.BOT)
                .url("url")
                .build();
    }

    public static GitHubWebhookWorkflow webhookWorkflow() {
        return GitHubWebhookWorkflowBuilder.builder()
                .badgeUrl("badge_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .nodeId("node_id")
                .path("path")
                .state("state")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }
}
