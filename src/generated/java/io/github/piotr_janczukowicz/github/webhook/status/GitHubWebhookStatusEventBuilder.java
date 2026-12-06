package io.github.piotr_janczukowicz.github.webhook.status;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookStatusEventBuilder {

    private String avatarUrl;
    private List<GitHubWebhookStatusBranch> branches;
    private GitHubWebhookStatusCommit commit;
    private String context;
    private Instant createdAt;
    private String description;
    private GitHubWebhookEnterprise enterprise;
    private long id;
    private GitHubWebhookSimpleInstallation installation;
    private String name;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private String sha;
    private GitHubWebhookStatusState state;
    private String targetUrl;
    private Instant updatedAt;

    private GitHubWebhookStatusEventBuilder() {}

    public static GitHubWebhookStatusEventBuilder builder() {
        return new GitHubWebhookStatusEventBuilder();
    }

    public static GitHubWebhookStatusEventBuilder builder(final GitHubWebhookStatusEvent from) {
        return new GitHubWebhookStatusEventBuilder()
                .avatarUrl(from.avatarUrl())
                .branches(from.branches())
                .commit(from.commit())
                .context(from.context())
                .createdAt(from.createdAt())
                .description(from.description())
                .enterprise(from.enterprise())
                .id(from.id())
                .installation(from.installation())
                .name(from.name())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .sha(from.sha())
                .state(from.state())
                .targetUrl(from.targetUrl())
                .updatedAt(from.updatedAt());
    }

    public GitHubWebhookStatusEventBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubWebhookStatusEventBuilder branches(final List<GitHubWebhookStatusBranch> branches) {
        this.branches = branches;
        return this;
    }

    public GitHubWebhookStatusEventBuilder commit(final GitHubWebhookStatusCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitHubWebhookStatusEventBuilder context(final String context) {
        this.context = context;
        return this;
    }

    public GitHubWebhookStatusEventBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookStatusEventBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookStatusEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookStatusEventBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookStatusEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookStatusEventBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookStatusEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookStatusEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookStatusEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookStatusEventBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookStatusEventBuilder state(final GitHubWebhookStatusState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookStatusEventBuilder targetUrl(final String targetUrl) {
        this.targetUrl = targetUrl;
        return this;
    }

    public GitHubWebhookStatusEventBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookStatusEvent build() {
        return new GitHubWebhookStatusEvent(avatarUrl, branches, commit, context, createdAt, description, enterprise, id, installation, name, organization, repository, sender, sha, state, targetUrl, updatedAt);
    }
}
