package io.github.piotr_janczukowicz.github.webhook.mergegroup;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookSimpleCommitTest {

    private static GitHubWebhookSimpleCommitBuilder valid() {
        return GitHubWebhookSimpleCommitBuilder.builder(MergeGroupCatalogFixtures.webhookSimpleCommit());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("id", valid().id(null)),
                Arguments.of("treeId", valid().treeId(null)),
                Arguments.of("message", valid().message(null)),
                Arguments.of("timestamp", valid().timestamp(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookSimpleCommitBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
