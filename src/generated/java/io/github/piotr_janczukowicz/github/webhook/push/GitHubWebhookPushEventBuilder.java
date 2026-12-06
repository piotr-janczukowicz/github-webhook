package io.github.piotr_janczukowicz.github.webhook.push;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCommitter;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.util.List;

@Generated
public final class GitHubWebhookPushEventBuilder {

    private String after;
    private String baseRef;
    private String before;
    private List<GitHubWebhookCommit> commits;
    private String compare;
    private boolean created;
    private boolean deleted;
    private GitHubWebhookEnterprise enterprise;
    private boolean forced;
    private GitHubWebhookCommit headCommit;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookCommitter pusher;
    private String ref;
    private GitHubWebhookRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPushEventBuilder() {}

    public static GitHubWebhookPushEventBuilder builder() {
        return new GitHubWebhookPushEventBuilder();
    }

    public static GitHubWebhookPushEventBuilder builder(final GitHubWebhookPushEvent from) {
        return new GitHubWebhookPushEventBuilder()
                .after(from.after())
                .baseRef(from.baseRef())
                .before(from.before())
                .commits(from.commits())
                .compare(from.compare())
                .created(from.created())
                .deleted(from.deleted())
                .enterprise(from.enterprise())
                .forced(from.forced())
                .headCommit(from.headCommit())
                .installation(from.installation())
                .organization(from.organization())
                .pusher(from.pusher())
                .ref(from.ref())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPushEventBuilder after(final String after) {
        this.after = after;
        return this;
    }

    public GitHubWebhookPushEventBuilder baseRef(final String baseRef) {
        this.baseRef = baseRef;
        return this;
    }

    public GitHubWebhookPushEventBuilder before(final String before) {
        this.before = before;
        return this;
    }

    public GitHubWebhookPushEventBuilder commits(final List<GitHubWebhookCommit> commits) {
        this.commits = commits;
        return this;
    }

    public GitHubWebhookPushEventBuilder compare(final String compare) {
        this.compare = compare;
        return this;
    }

    public GitHubWebhookPushEventBuilder created(final boolean created) {
        this.created = created;
        return this;
    }

    public GitHubWebhookPushEventBuilder deleted(final boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public GitHubWebhookPushEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPushEventBuilder forced(final boolean forced) {
        this.forced = forced;
        return this;
    }

    public GitHubWebhookPushEventBuilder headCommit(final GitHubWebhookCommit headCommit) {
        this.headCommit = headCommit;
        return this;
    }

    public GitHubWebhookPushEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPushEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPushEventBuilder pusher(final GitHubWebhookCommitter pusher) {
        this.pusher = pusher;
        return this;
    }

    public GitHubWebhookPushEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookPushEventBuilder repository(final GitHubWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPushEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPushEvent build() {
        return new GitHubWebhookPushEvent(after, baseRef, before, commits, compare, created, deleted, enterprise, forced, headCommit, installation, organization, pusher, ref, repository, sender);
    }
}
