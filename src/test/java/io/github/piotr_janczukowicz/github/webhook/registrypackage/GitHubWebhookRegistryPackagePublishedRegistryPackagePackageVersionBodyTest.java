package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.LinkedHashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody value =
                GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.of("text");

        assertThat(value)
                .isEqualTo(new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.Text("text"));
    }

    @Test
    void of_shouldGiveFields() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody value =
                GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.of(Map.of("key", "value"));

        assertThat(value)
                .isEqualTo(new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.Fields(
                        Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldCopyFields_whenSourceChanges() {
        final Map<String, Object> source = new LinkedHashMap<>();
        source.put("key", null);
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.Fields value =
                new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.Fields(source);

        source.clear();

        assertThat(value.fields()).containsExactly(entry("key", null));
    }

    @Test
    void
            constructor_shouldRefuseNull_whenGitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void
            constructor_shouldKeepTheValue_whenGitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknownIsGivenOne() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown value =
                new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }
}
