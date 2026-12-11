# Known issues

Places where the published API description is wrong or ambiguous, and what this library does about each. Every item names the Java types it affects. A response that does not decode, or a value that surprises you and is not listed here, is worth an issue.

## `bypassrequestsecretscanning`

- **Where:** `GitHubWebhookBypassRequestSecretScanningCancelledEvent` (`exemption_request.metadata`), `GitHubWebhookBypassRequestSecretScanningCompletedEvent` (`exemption_request.metadata`), `GitHubWebhookBypassRequestSecretScanningCreatedEvent` (`exemption_request.metadata`), `GitHubWebhookBypassRequestSecretScanningResponseDismissedEvent` (`exemption_request.metadata`), `GitHubWebhookBypassRequestSecretScanningResponseSubmittedEvent` (`exemption_request.metadata`)
  - **The API description:** `metadata` is one of several object shapes, and nothing in the data says which one arrived.
  - **This library:** One record with the properties of every shape; a property is required only where every shape requires it.
  - **You see:** The properties of the other shapes are `null`, and the record does not say which shape arrived.

## `codescanningalert`

- **Where:** `GitHubWebhookCodeScanningAlertReopenedAlert` (`dismissed_reason`)
  - **The API description:** `dismissed_reason` of a reopened code scanning alert is described as free text that lists `false positive`, `won't fix`, `used in tests` and `mitigated`.
  - **This library:** It is a `GitHubWebhookCodeScanningAlertReopenedAlertDismissedReason`, an enum of those values.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

## `dismissalrequestcodescanning`

- **Where:** `GitHubWebhookDismissalRequestCodeScanningCreatedEvent` (`exemption_request.metadata`), `GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEvent` (`exemption_request.metadata`)
  - **The API description:** `metadata` is one of several object shapes, and nothing in the data says which one arrived.
  - **This library:** One record with the properties of every shape; a property is required only where every shape requires it.
  - **You see:** The properties of the other shapes are `null`, and the record does not say which shape arrived.

## `dismissalrequestdependabot`

- **Where:** `GitHubWebhookDismissalRequestDependabotCancelledEvent` (`exemption_request.metadata`), `GitHubWebhookDismissalRequestDependabotCreatedEvent` (`exemption_request.metadata`), `GitHubWebhookDismissalRequestDependabotResponseSubmittedEvent` (`exemption_request.metadata`)
  - **The API description:** `metadata` is one of several object shapes, and nothing in the data says which one arrived.
  - **This library:** One record with the properties of every shape; a property is required only where every shape requires it.
  - **You see:** The properties of the other shapes are `null`, and the record does not say which shape arrived.

## `dismissalrequestlicensecompliance`

- **Where:** `GitHubWebhookDismissalRequestLicenseComplianceCancelledEvent` (`exemption_request.metadata`), `GitHubWebhookDismissalRequestLicenseComplianceCreatedEvent` (`exemption_request.metadata`), `GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEvent` (`exemption_request.metadata`)
  - **The API description:** `metadata` is one of several object shapes, and nothing in the data says which one arrived.
  - **This library:** One record with the properties of every shape; a property is required only where every shape requires it.
  - **You see:** The properties of the other shapes are `null`, and the record does not say which shape arrived.

## `dismissalrequestsecretscanning`

- **Where:** `GitHubWebhookDismissalRequestSecretScanningCancelledEvent` (`exemption_request.metadata`), `GitHubWebhookDismissalRequestSecretScanningCompletedEvent` (`exemption_request.metadata`), `GitHubWebhookDismissalRequestSecretScanningCreatedEvent` (`exemption_request.metadata`), `GitHubWebhookDismissalRequestSecretScanningResponseDismissedEvent` (`exemption_request.metadata`), `GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEvent` (`exemption_request.metadata`)
  - **The API description:** `metadata` is one of several object shapes, and nothing in the data says which one arrived.
  - **This library:** One record with the properties of every shape; a property is required only where every shape requires it.
  - **You see:** The properties of the other shapes are `null`, and the record does not say which shape arrived.

## `exemptionrequestpushruleset`

- **Where:** `GitHubWebhookExemptionRequestPushRulesetCancelledEvent` (`exemption_request.metadata`), `GitHubWebhookExemptionRequestPushRulesetCompletedEvent` (`exemption_request.metadata`), `GitHubWebhookExemptionRequestPushRulesetCreatedEvent` (`exemption_request.metadata`), `GitHubWebhookExemptionRequestPushRulesetResponseDismissedEvent` (`exemption_request.metadata`), `GitHubWebhookExemptionRequestPushRulesetResponseSubmittedEvent` (`exemption_request.metadata`)
  - **The API description:** `metadata` is one of several object shapes, and nothing in the data says which one arrived.
  - **This library:** One record with the properties of every shape; a property is required only where every shape requires it.
  - **You see:** The properties of the other shapes are `null`, and the record does not say which shape arrived.

## `issuedependencies`

- **Where:** `GitHubWebhookIssueDependenciesBlockedByAddedEvent` (`blocked_issue.labels[]`, `blocking_issue.labels[]`), `GitHubWebhookIssueDependenciesBlockedByRemovedEvent` (`blocked_issue.labels[]`, `blocking_issue.labels[]`), `GitHubWebhookIssueDependenciesBlockingAddedEvent` (`blocked_issue.labels[]`, `blocking_issue.labels[]`), `GitHubWebhookIssueDependenciesBlockingRemovedEvent` (`blocked_issue.labels[]`, `blocking_issue.labels[]`)
  - **The API description:** An item of `labels[]` is either a string or an object.
  - **This library:** A string is read as the object, with the string as its `name`.
  - **You see:** When a string arrived, every property but `name` is `null`.

- **Where:** `GitHubWebhookIssueDependenciesBlockedByAddedEvent` (`organization`), `GitHubWebhookIssueDependenciesBlockedByRemovedEvent` (`organization`), `GitHubWebhookIssueDependenciesBlockingAddedEvent` (`organization`), `GitHubWebhookIssueDependenciesBlockingRemovedEvent` (`organization`)
  - **The API description:** The `issue_dependencies` events are described as always carrying `organization`, but GitHub leaves it out for a repository owned by a user.
  - **This library:** `organization` is optional.
  - **You see:** `organization` is `null` for a repository owned by a user.

## `issuerelatesto`

- **Where:** `GitHubWebhookIssueRelatesToRelatesToAddedEvent` (`issue.labels[]`, `related_issue.labels[]`), `GitHubWebhookIssueRelatesToRelatesToRemovedEvent` (`issue.labels[]`, `related_issue.labels[]`)
  - **The API description:** An item of `labels[]` is either a string or an object.
  - **This library:** A string is read as the object, with the string as its `name`.
  - **You see:** When a string arrived, every property but `name` is `null`.

- **Where:** `GitHubWebhookIssueRelatesToRelatesToAddedEvent` (`organization`), `GitHubWebhookIssueRelatesToRelatesToRemovedEvent` (`organization`)
  - **The API description:** The `issue_relates_to` events are described as always carrying `organization`, but GitHub leaves it out for a repository owned by a user.
  - **This library:** `organization` is optional.
  - **You see:** `organization` is `null` for a repository owned by a user.

## `ping`

- **Where:** `GitHubWebhookPingHookConfig` (`content_type`)
  - **The API description:** `content_type` of a webhook configuration is described as free text that names `json` and `form`.
  - **This library:** It is `GitHubWebhookPingHookConfigContentType`, an enum of `json` and `form`.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

- **Where:** `GitHubWebhookPingHookConfig` (`insecure_ssl`)
  - **The API description:** `insecure_ssl` of a webhook configuration is described as text or a number, and the text names `0` for verification and `1` for none.
  - **This library:** It is a union of a number and `GitHubWebhookPingHookConfigInsecureSslText`, an enum with `VERIFIED` for `0` and `NOT_VERIFIED` for `1`.
  - **You see:** Check which kind of value you got; a number stays a number and any other text reads as `UNRECOGNIZED`.

## `subissues`

- **Where:** `GitHubWebhookSubIssuesParentIssueAddedEvent` (`parent_issue.labels[]`, `sub_issue.labels[]`), `GitHubWebhookSubIssuesParentIssueRemovedEvent` (`parent_issue.labels[]`, `sub_issue.labels[]`), `GitHubWebhookSubIssuesSubIssueAddedEvent` (`parent_issue.labels[]`, `sub_issue.labels[]`), `GitHubWebhookSubIssuesSubIssueRemovedEvent` (`parent_issue.labels[]`, `sub_issue.labels[]`)
  - **The API description:** An item of `labels[]` is either a string or an object.
  - **This library:** A string is read as the object, with the string as its `name`.
  - **You see:** When a string arrived, every property but `name` is `null`.
