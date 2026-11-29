package io.github.piotr_janczukowicz.github.webhook.custompropertyvalues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookCustomPropertyValuesUpdatedEventTest {

    private static GitHubWebhookCustomPropertyValuesUpdatedEventBuilder valid() {
        return GitHubWebhookCustomPropertyValuesUpdatedEventBuilder.builder(
                CustomPropertyValuesCatalogFixtures.webhookCustomPropertyValuesUpdatedEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("repository", valid().repository(null)),
                Arguments.of("organization", valid().organization(null)),
                Arguments.of("newPropertyValues", valid().newPropertyValues(null)),
                Arguments.of("oldPropertyValues", valid().oldPropertyValues(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookCustomPropertyValuesUpdatedEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
