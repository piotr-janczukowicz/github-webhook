package io.github.piotr_janczukowicz.github.webhook.json;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.github.webhook.registrypackage.GitHubWebhookNugetMetadataId;
import io.github.piotr_janczukowicz.github.webhook.registrypackage.GitHubWebhookNugetMetadataValueUnknown;
import io.github.piotr_janczukowicz.github.webhook.registrypackage.GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.lang.reflect.Constructor;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import tools.jackson.databind.exc.MismatchedInputException;

@UnitTest
class GitHubWebhookJsonMappersTest {

    record Times(Instant instant, OffsetDateTime offset) {}

    @ParameterizedTest
    @ValueSource(strings = {"\"2024-05-01T10:15:30Z\"", "1714558530"})
    void defaults_shouldReadATime_whenItIsInAnyFormOfGitHub(final String time) {
        final String json = "{\"instant\":" + time + ",\"offset\":" + time + "}";

        final Times times = GitHubWebhookJsonMappers.defaults().readValue(json, Times.class);

        assertThat(times.instant()).isEqualTo(Instant.parse("2024-05-01T10:15:30Z"));
        assertThat(times.offset().toInstant()).isEqualTo(Instant.parse("2024-05-01T10:15:30Z"));
    }

    @Test
    void defaults_shouldRefuse_whenATextIsNoTime() {
        final Throwable thrown = catchThrowable(
                () -> GitHubWebhookJsonMappers.defaults().readValue("{\"instant\":\"yesterday\"}", Times.class));

        assertThat(thrown).isInstanceOf(MismatchedInputException.class);
    }

    @Test
    void defaults_shouldReadAValueUnionByItsToken_whenTheComponentIsOne() {
        final String json = "{\"id\":7,\"name\":\"n\",\"value\":[1]}";

        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata metadata =
                GitHubWebhookJsonMappers.defaults()
                        .readValue(
                                json,
                                GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata.class);

        assertSoftly(softly -> {
            softly.assertThat(metadata.id()).isEqualTo(GitHubWebhookNugetMetadataId.of(7L));
            softly.assertThat(metadata.value()).isEqualTo(new GitHubWebhookNugetMetadataValueUnknown(List.of(1)));
        });
    }

    @Test
    void defaults_shouldReturnTheSameMapper_whenCalledTwice() {
        assertThat(GitHubWebhookJsonMappers.defaults()).isSameAs(GitHubWebhookJsonMappers.defaults());
    }

    @Test
    void constructor_shouldRefuse_whenCalledByReflection() throws ReflectiveOperationException {
        final Constructor<GitHubWebhookJsonMappers> constructor =
                GitHubWebhookJsonMappers.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        final Throwable thrown = catchThrowable(constructor::newInstance);

        assertThat(thrown).hasCauseInstanceOf(UnsupportedOperationException.class);
    }
}
