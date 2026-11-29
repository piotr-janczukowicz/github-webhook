package io.github.piotr_janczukowicz.github.webhook.mergegroup;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookMergeGroupTest {

    private static GitHubWebhookMergeGroupBuilder valid() {
        return GitHubWebhookMergeGroupBuilder.builder(MergeGroupCatalogFixtures.webhookMergeGroup());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("headSha", valid().headSha(null)),
                Arguments.of("headRef", valid().headRef(null)),
                Arguments.of("baseSha", valid().baseSha(null)),
                Arguments.of("baseRef", valid().baseRef(null)),
                Arguments.of("headCommit", valid().headCommit(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookMergeGroupBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
