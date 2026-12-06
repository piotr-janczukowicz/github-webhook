package io.github.piotr_janczukowicz.github.webhook.gollum;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.util.List;

@Generated
public final class GitHubWebhookGollumEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private List<GitHubWebhookGollumPage> pages;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookGollumEventBuilder() {}

    public static GitHubWebhookGollumEventBuilder builder() {
        return new GitHubWebhookGollumEventBuilder();
    }

    public static GitHubWebhookGollumEventBuilder builder(final GitHubWebhookGollumEvent from) {
        return new GitHubWebhookGollumEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .pages(from.pages())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookGollumEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookGollumEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookGollumEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookGollumEventBuilder pages(final List<GitHubWebhookGollumPage> pages) {
        this.pages = pages;
        return this;
    }

    public GitHubWebhookGollumEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookGollumEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookGollumEvent build() {
        return new GitHubWebhookGollumEvent(enterprise, installation, organization, pages, repository, sender);
    }
}
