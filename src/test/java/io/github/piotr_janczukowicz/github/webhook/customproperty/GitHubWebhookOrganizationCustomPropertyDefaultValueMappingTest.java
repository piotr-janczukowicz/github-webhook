package io.github.piotr_janczukowicz.github.webhook.customproperty;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookOrganizationCustomPropertyDefaultValueMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookOrganizationCustomPropertyDefaultValue decoded = decode(
                "webhook-organization-custom-property-default-value-as-unknown.json",
                GitHubWebhookOrganizationCustomPropertyDefaultValue.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "webhook-organization-custom-property-default-value-as-unknown.json",
                GitHubWebhookOrganizationCustomPropertyDefaultValue.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("webhook-organization-custom-property-default-value-as-unknown.json") + "]}",
                ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("webhook-organization-custom-property-default-value-as-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookOrganizationCustomPropertyDefaultValue> items) {}
}
