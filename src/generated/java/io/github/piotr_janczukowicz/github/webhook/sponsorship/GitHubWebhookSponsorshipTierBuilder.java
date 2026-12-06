package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookSponsorshipTierBuilder {

    private Instant createdAt;
    private String description;
    private Boolean isCustomAmmount;
    private Boolean isCustomAmount;
    private boolean isOneTime;
    private int monthlyPriceInCents;
    private int monthlyPriceInDollars;
    private String name;
    private String nodeId;

    private GitHubWebhookSponsorshipTierBuilder() {}

    public static GitHubWebhookSponsorshipTierBuilder builder() {
        return new GitHubWebhookSponsorshipTierBuilder();
    }

    public static GitHubWebhookSponsorshipTierBuilder builder(final GitHubWebhookSponsorshipTier from) {
        return new GitHubWebhookSponsorshipTierBuilder()
                .createdAt(from.createdAt())
                .description(from.description())
                .isCustomAmmount(from.isCustomAmmount())
                .isCustomAmount(from.isCustomAmount())
                .isOneTime(from.isOneTime())
                .monthlyPriceInCents(from.monthlyPriceInCents())
                .monthlyPriceInDollars(from.monthlyPriceInDollars())
                .name(from.name())
                .nodeId(from.nodeId());
    }

    public GitHubWebhookSponsorshipTierBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookSponsorshipTierBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookSponsorshipTierBuilder isCustomAmmount(final Boolean isCustomAmmount) {
        this.isCustomAmmount = isCustomAmmount;
        return this;
    }

    public GitHubWebhookSponsorshipTierBuilder isCustomAmount(final Boolean isCustomAmount) {
        this.isCustomAmount = isCustomAmount;
        return this;
    }

    public GitHubWebhookSponsorshipTierBuilder isOneTime(final boolean isOneTime) {
        this.isOneTime = isOneTime;
        return this;
    }

    public GitHubWebhookSponsorshipTierBuilder monthlyPriceInCents(final int monthlyPriceInCents) {
        this.monthlyPriceInCents = monthlyPriceInCents;
        return this;
    }

    public GitHubWebhookSponsorshipTierBuilder monthlyPriceInDollars(final int monthlyPriceInDollars) {
        this.monthlyPriceInDollars = monthlyPriceInDollars;
        return this;
    }

    public GitHubWebhookSponsorshipTierBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookSponsorshipTierBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookSponsorshipTier build() {
        return new GitHubWebhookSponsorshipTier(createdAt, description, isCustomAmmount, isCustomAmount, isOneTime, monthlyPriceInCents, monthlyPriceInDollars, name, nodeId);
    }
}
