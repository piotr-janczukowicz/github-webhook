package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookCustomPropertyValueValueTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookCustomPropertyValueValue value = GitHubWebhookCustomPropertyValueValue.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookCustomPropertyValueValue.Text("text"));
    }

    @Test
    void of_shouldGiveTexts() {
        final GitHubWebhookCustomPropertyValueValue value = GitHubWebhookCustomPropertyValueValue.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitHubWebhookCustomPropertyValueValue.Texts(List.of("a", "b")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookCustomPropertyValueValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenTextsValuesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookCustomPropertyValueValue.Texts(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenATextsItemIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookCustomPropertyValueValue.Texts(Arrays.asList("a", null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyTexts_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("a", "b"));
        final GitHubWebhookCustomPropertyValueValue.Texts value =
                new GitHubWebhookCustomPropertyValueValue.Texts(source);

        source.clear();

        assertThat(value.values()).isEqualTo(List.of("a", "b"));
    }

    @Test
    void values_shouldGiveTheTextAsTheOnlyItem() {
        assertThat(GitHubWebhookCustomPropertyValueValue.of("text").values()).isEqualTo(List.of("text"));
    }

    @Test
    void values_shouldGiveTheTexts() {
        assertThat(GitHubWebhookCustomPropertyValueValue.of(List.of("a", "b")).values())
                .isEqualTo(List.of("a", "b"));
    }

    @Test
    void values_shouldBeEmpty_whenGitHubWebhookCustomPropertyValueValueUnknown() {
        assertThat(new GitHubWebhookCustomPropertyValueValueUnknown(true).values())
                .isEmpty();
    }

    @Test
    void values_shouldRefuseChanges() {
        final Throwable thrown = catchThrowable(
                () -> GitHubWebhookCustomPropertyValueValue.of("text").values().add("other"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubWebhookCustomPropertyValueValueUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookCustomPropertyValueValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubWebhookCustomPropertyValueValueUnknownIsGivenOne() {
        final GitHubWebhookCustomPropertyValueValueUnknown value =
                new GitHubWebhookCustomPropertyValueValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookCustomPropertyValueValueUnknownHoldsAMap() {
        final GitHubWebhookCustomPropertyValueValueUnknown unknown =
                new GitHubWebhookCustomPropertyValueValueUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookCustomPropertyValueValueUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookCustomPropertyValueValueUnknownHoldsAList() {
        final GitHubWebhookCustomPropertyValueValueUnknown unknown =
                new GitHubWebhookCustomPropertyValueValueUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookCustomPropertyValueValueUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookCustomPropertyValueValueUnknownHoldsAFlag() {
        final GitHubWebhookCustomPropertyValueValueUnknown unknown =
                new GitHubWebhookCustomPropertyValueValueUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookCustomPropertyValueValueUnknown[type=Boolean]");
    }
}
