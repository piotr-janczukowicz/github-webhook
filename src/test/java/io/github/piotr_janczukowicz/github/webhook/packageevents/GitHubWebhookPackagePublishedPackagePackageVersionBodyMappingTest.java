package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookPackagePublishedPackagePackageVersionBodyMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookPackagePublishedPackagePackageVersionBody decoded = decode(
                "webhook-package-published-package-package-version-body-as-unknown.json",
                GitHubWebhookPackagePublishedPackagePackageVersionBody.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "webhook-package-published-package-package-version-body-as-unknown.json",
                GitHubWebhookPackagePublishedPackagePackageVersionBody.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("webhook-package-published-package-package-version-body-as-unknown.json") + "]}",
                ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("webhook-package-published-package-package-version-body-as-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookPackagePublishedPackagePackageVersionBody> items) {}
}
