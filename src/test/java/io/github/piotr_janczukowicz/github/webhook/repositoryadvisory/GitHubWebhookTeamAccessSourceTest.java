package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookTeamAccessSourceTest extends AbstractOpenStringEnumTest<GitHubWebhookTeamAccessSource> {

    GitHubWebhookTeamAccessSourceTest() {
        super(
                GitHubWebhookTeamAccessSource.class,
                GitHubWebhookTeamAccessSource::of,
                GitHubWebhookTeamAccessSource::value,
                "unknown-value",
                GitHubWebhookTeamAccessSource.UNRECOGNIZED);
    }
}
