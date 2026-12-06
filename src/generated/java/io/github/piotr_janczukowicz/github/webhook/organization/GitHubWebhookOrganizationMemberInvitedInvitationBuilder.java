package io.github.piotr_janczukowicz.github.webhook.organization;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookOrganizationMemberInvitedInvitationBuilder {

    private Instant createdAt;
    private String email;
    private Instant failedAt;
    private String failedReason;
    private long id;
    private String invitationTeamsUrl;
    private GitHubWebhookUser inviter;
    private String login;
    private String nodeId;
    private String role;
    private double teamCount;
    private String invitationSource;

    private GitHubWebhookOrganizationMemberInvitedInvitationBuilder() {}

    public static GitHubWebhookOrganizationMemberInvitedInvitationBuilder builder() {
        return new GitHubWebhookOrganizationMemberInvitedInvitationBuilder();
    }

    public static GitHubWebhookOrganizationMemberInvitedInvitationBuilder builder(final GitHubWebhookOrganizationMemberInvitedInvitation from) {
        return new GitHubWebhookOrganizationMemberInvitedInvitationBuilder()
                .createdAt(from.createdAt())
                .email(from.email())
                .failedAt(from.failedAt())
                .failedReason(from.failedReason())
                .id(from.id())
                .invitationTeamsUrl(from.invitationTeamsUrl())
                .inviter(from.inviter())
                .login(from.login())
                .nodeId(from.nodeId())
                .role(from.role())
                .teamCount(from.teamCount())
                .invitationSource(from.invitationSource());
    }

    public GitHubWebhookOrganizationMemberInvitedInvitationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedInvitationBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedInvitationBuilder failedAt(final Instant failedAt) {
        this.failedAt = failedAt;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedInvitationBuilder failedReason(final String failedReason) {
        this.failedReason = failedReason;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedInvitationBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedInvitationBuilder invitationTeamsUrl(final String invitationTeamsUrl) {
        this.invitationTeamsUrl = invitationTeamsUrl;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedInvitationBuilder inviter(final GitHubWebhookUser inviter) {
        this.inviter = inviter;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedInvitationBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedInvitationBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedInvitationBuilder role(final String role) {
        this.role = role;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedInvitationBuilder teamCount(final double teamCount) {
        this.teamCount = teamCount;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedInvitationBuilder invitationSource(final String invitationSource) {
        this.invitationSource = invitationSource;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedInvitation build() {
        return new GitHubWebhookOrganizationMemberInvitedInvitation(createdAt, email, failedAt, failedReason, id, invitationTeamsUrl, inviter, login, nodeId, role, teamCount, invitationSource);
    }
}
