package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookBranchNamePatternTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookBranchNamePatternType> {

    GitHubWebhookBranchNamePatternTypeTest() {
        super(
                GitHubWebhookBranchNamePatternType.class,
                GitHubWebhookBranchNamePatternType::of,
                GitHubWebhookBranchNamePatternType::value,
                "unknown-value",
                GitHubWebhookBranchNamePatternType.UNRECOGNIZED);
    }
}
