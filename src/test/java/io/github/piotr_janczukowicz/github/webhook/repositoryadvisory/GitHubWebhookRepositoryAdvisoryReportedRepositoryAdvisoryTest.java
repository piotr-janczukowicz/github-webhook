package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryTest {

    private static GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder valid() {
        return GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder.builder(
                RepositoryAdvisoryCatalogFixtures.webhookRepositoryAdvisoryReportedRepositoryAdvisory());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("ghsaId", valid().ghsaId(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("summary", valid().summary(null)),
                Arguments.of("identifiers", valid().identifiers(null)),
                Arguments.of("state", valid().state(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
