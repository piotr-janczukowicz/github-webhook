package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyMappingTest
        extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody decoded = decode(
                "webhook-registry-package-published-registry-package-package-version-body-as-unknown.json",
                GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.class);

        assertThat(decoded)
                .isInstanceOf(GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "webhook-registry-package-published-registry-package-package-version-body-as-unknown.json",
                GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":["
                        + tree(
                                "webhook-registry-package-published-registry-package-package-version-body-as-unknown.json")
                        + "]}",
                ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree(
                        "webhook-registry-package-published-registry-package-package-version-body-as-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody> items) {}
}
