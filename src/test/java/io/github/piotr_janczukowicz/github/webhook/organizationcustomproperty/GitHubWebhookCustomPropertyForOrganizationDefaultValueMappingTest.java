package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookCustomPropertyForOrganizationDefaultValueMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookCustomPropertyForOrganizationDefaultValue decoded = decode(
                "webhook-custom-property-for-organization-default-value-as-unknown.json",
                GitHubWebhookCustomPropertyForOrganizationDefaultValue.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "webhook-custom-property-for-organization-default-value-as-unknown.json",
                GitHubWebhookCustomPropertyForOrganizationDefaultValue.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("webhook-custom-property-for-organization-default-value-as-unknown.json") + "]}",
                ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("webhook-custom-property-for-organization-default-value-as-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookCustomPropertyForOrganizationDefaultValue> items) {}
}
