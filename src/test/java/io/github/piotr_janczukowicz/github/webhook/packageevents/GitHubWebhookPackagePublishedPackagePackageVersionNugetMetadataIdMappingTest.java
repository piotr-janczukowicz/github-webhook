package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId decoded = decode(
                "webhook-package-published-package-package-version-nuget-metadata-id-as-unknown.json",
                GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId.class);

        assertThat(decoded)
                .isInstanceOf(GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "webhook-package-published-package-package-version-nuget-metadata-id-as-unknown.json",
                GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":["
                        + tree("webhook-package-published-package-package-version-nuget-metadata-id-as-unknown.json")
                        + "]}",
                ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("webhook-package-published-package-package-version-nuget-metadata-id-as-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId> items) {}
}
