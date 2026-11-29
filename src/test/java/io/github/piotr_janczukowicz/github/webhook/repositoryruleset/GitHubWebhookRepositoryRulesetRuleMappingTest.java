package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookRepositoryRulesetRuleMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookRepositoryRulesetRule decoded =
                decode("webhook-repository-ruleset-rule-unknown.json", GitHubWebhookRepositoryRulesetRule.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookRepositoryRulesetRuleUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-repository-ruleset-rule-unknown.json", GitHubWebhookRepositoryRulesetRule.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("webhook-repository-ruleset-rule-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubWebhookRepositoryRulesetRuleUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("webhook-repository-ruleset-rule-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookRepositoryRulesetRule> items) {}
}
