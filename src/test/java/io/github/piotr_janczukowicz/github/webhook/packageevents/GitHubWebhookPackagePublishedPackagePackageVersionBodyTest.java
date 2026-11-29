package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.LinkedHashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookPackagePublishedPackagePackageVersionBodyTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookPackagePublishedPackagePackageVersionBody value =
                GitHubWebhookPackagePublishedPackagePackageVersionBody.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookPackagePublishedPackagePackageVersionBody.Text("text"));
    }

    @Test
    void of_shouldGiveFields() {
        final GitHubWebhookPackagePublishedPackagePackageVersionBody value =
                GitHubWebhookPackagePublishedPackagePackageVersionBody.of(Map.of("key", "value"));

        assertThat(value)
                .isEqualTo(new GitHubWebhookPackagePublishedPackagePackageVersionBody.Fields(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookPackagePublishedPackagePackageVersionBody.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookPackagePublishedPackagePackageVersionBody.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldCopyFields_whenSourceChanges() {
        final Map<String, Object> source = new LinkedHashMap<>();
        source.put("key", null);
        final GitHubWebhookPackagePublishedPackagePackageVersionBody.Fields value =
                new GitHubWebhookPackagePublishedPackagePackageVersionBody.Fields(source);

        source.clear();

        assertThat(value.fields()).containsExactly(entry("key", null));
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubWebhookPackagePublishedPackagePackageVersionBodyUnknownValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubWebhookPackagePublishedPackagePackageVersionBodyUnknownIsGivenOne() {
        final GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown value =
                new GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }
}
