package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookProjectsV2ItemTest {

    private static GitHubWebhookProjectsV2ItemBuilder valid() {
        return GitHubWebhookProjectsV2ItemBuilder.builder(ProjectsV2ItemCatalogFixtures.webhookProjectsV2Item());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("contentNodeId", valid().contentNodeId(null)),
                Arguments.of("contentType", valid().contentType(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookProjectsV2ItemBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
