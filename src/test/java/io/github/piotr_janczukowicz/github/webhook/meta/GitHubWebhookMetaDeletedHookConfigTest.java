package io.github.piotr_janczukowicz.github.webhook.meta;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookMetaDeletedHookConfigTest {

    private static GitHubWebhookMetaDeletedHookConfigBuilder valid() {
        return GitHubWebhookMetaDeletedHookConfigBuilder.builder(MetaCatalogFixtures.webhookMetaDeletedHookConfig());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("contentType", valid().contentType(null)),
                Arguments.of("insecureSsl", valid().insecureSsl(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookMetaDeletedHookConfigBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretIsACredential() {
        final GitHubWebhookMetaDeletedHookConfig value = GitHubWebhookMetaDeletedHookConfigBuilder.builder(
                        MetaCatalogFixtures.webhookMetaDeletedHookConfig())
                .secret("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secret()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
