package io.github.piotr_janczukowicz.github.webhook.securityadvisory;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookSecurityAdvisoryWithdrawnSecurityAdvisoryTest {

    private static GitHubWebhookSecurityAdvisoryWithdrawnSecurityAdvisoryBuilder valid() {
        return GitHubWebhookSecurityAdvisoryWithdrawnSecurityAdvisoryBuilder.builder(
                SecurityAdvisoryCatalogFixtures.webhookSecurityAdvisoryWithdrawnSecurityAdvisory());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("cwes", valid().cwes(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("ghsaId", valid().ghsaId(null)),
                Arguments.of("identifiers", valid().identifiers(null)),
                Arguments.of("publishedAt", valid().publishedAt(null)),
                Arguments.of("references", valid().references(null)),
                Arguments.of("severity", valid().severity(null)),
                Arguments.of("summary", valid().summary(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("vulnerabilities", valid().vulnerabilities(null)),
                Arguments.of("withdrawnAt", valid().withdrawnAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookSecurityAdvisoryWithdrawnSecurityAdvisoryBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
