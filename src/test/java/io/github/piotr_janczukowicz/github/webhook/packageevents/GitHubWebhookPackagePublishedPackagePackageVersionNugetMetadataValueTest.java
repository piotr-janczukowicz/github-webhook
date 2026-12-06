package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueTest {

    @Test
    void of_shouldGiveFlag() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue value =
                GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue.of(true);

        assertThat(value)
                .isEqualTo(new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue.Flag(true));
    }

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue value =
                GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue.of("text");

        assertThat(value)
                .isEqualTo(new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue value =
                GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue.of(2L);

        assertThat(value)
                .isEqualTo(new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void
            constructor_shouldRefuseNull_whenGitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void
            constructor_shouldKeepTheValue_whenGitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknownIsGivenOne() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknown value =
                new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void
            toString_shouldNameNoValue_whenGitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknownHoldsAMap() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknown unknown =
                new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknown(
                        Map.of("key", "secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknown[keys=[key]]");
    }

    @Test
    void
            toString_shouldNameNoValue_whenGitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknownHoldsAList() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknown unknown =
                new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknown(
                        List.of("secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknown[type=List]");
    }

    @Test
    void
            toString_shouldNameNoValue_whenGitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknownHoldsAFlag() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknown unknown =
                new GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknown(true);

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknown[type=Boolean]");
    }
}
