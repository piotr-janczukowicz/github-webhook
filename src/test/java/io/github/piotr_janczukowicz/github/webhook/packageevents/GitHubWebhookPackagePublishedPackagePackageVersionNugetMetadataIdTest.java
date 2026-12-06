package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdTest {

    @Test
    void of_shouldGiveIntegerValue() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId value =
                GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId.of(2L);

        assertThat(value)
                .isEqualTo(new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId.IntegerValue(2L));
    }

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId value =
                GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId.Text("text"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void
            constructor_shouldRefuseNull_whenGitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void
            constructor_shouldKeepTheValue_whenGitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknownIsGivenOne() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknown value =
                new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void
            toString_shouldNameNoValue_whenGitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknownHoldsAMap() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknown unknown =
                new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknown(
                        Map.of("key", "secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknown[keys=[key]]");
    }

    @Test
    void
            toString_shouldNameNoValue_whenGitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknownHoldsAList() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknown unknown =
                new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknown(List.of("secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknown[type=List]");
    }

    @Test
    void
            toString_shouldNameNoValue_whenGitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknownHoldsAFlag() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknown unknown =
                new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknown(true);

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknown[type=Boolean]");
    }
}
