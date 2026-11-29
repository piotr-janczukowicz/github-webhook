package io.github.piotr_janczukowicz.github.webhook.status;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookStatusCommitValueVerificationReason {
    EXPIRED_KEY("expired_key"),
    NOT_SIGNING_KEY("not_signing_key"),
    GPGVERIFY_ERROR("gpgverify_error"),
    GPGVERIFY_UNAVAILABLE("gpgverify_unavailable"),
    UNSIGNED("unsigned"),
    UNKNOWN_SIGNATURE_TYPE("unknown_signature_type"),
    NO_USER("no_user"),
    UNVERIFIED_EMAIL("unverified_email"),
    BAD_EMAIL("bad_email"),
    UNKNOWN_KEY("unknown_key"),
    MALFORMED_SIGNATURE("malformed_signature"),
    INVALID("invalid"),
    VALID("valid"),
    BAD_CERT("bad_cert"),
    OCSP_PENDING("ocsp_pending"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookStatusCommitValueVerificationReason> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookStatusCommitValueVerificationReason.class,
                    GitHubWebhookStatusCommitValueVerificationReason::value);

    private final String value;

    GitHubWebhookStatusCommitValueVerificationReason(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitHubWebhookStatusCommitValueVerificationReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
