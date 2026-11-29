package io.github.piotr_janczukowicz.github.webhook.milestone;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookMilestoneOpenedMilestoneTest {

    private static GitHubWebhookMilestoneOpenedMilestoneBuilder valid() {
        return GitHubWebhookMilestoneOpenedMilestoneBuilder.builder(
                MilestoneCatalogFixtures.webhookMilestoneOpenedMilestone());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("labelsUrl", valid().labelsUrl(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("title", valid().title(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookMilestoneOpenedMilestoneBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
