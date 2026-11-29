# Known issues

Places where the published API description is wrong or ambiguous, and what this library does about each. Every item names the Java types it affects. A response that does not decode, or a value that surprises you and is not listed here, is worth an issue.

## `bypassrequestsecretscanning`

- **Where:** `GitHubWebhookBypassRequestSecretScanningCancelledEvent` (`exemption_request.metadata`), `GitHubWebhookBypassRequestSecretScanningCompletedEvent` (`exemption_request.metadata`), `GitHubWebhookBypassRequestSecretScanningCreatedEvent` (`exemption_request.metadata`), `GitHubWebhookBypassRequestSecretScanningResponseDismissedEvent` (`exemption_request.metadata`), `GitHubWebhookBypassRequestSecretScanningResponseSubmittedEvent` (`exemption_request.metadata`)
  - **The API description:** `metadata` is one of several object shapes, and nothing in the data says which one arrived.
  - **This library:** One record with the properties of every shape; a property is required only where every shape requires it.
  - **You see:** The properties of the other shapes are `null`, and the record does not say which shape arrived.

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

## `issuerelatesto`

- **Where:** `GitHubWebhookIssueRelatesToRelatesToAddedEvent` (`issue.labels[]`, `related_issue.labels[]`), `GitHubWebhookIssueRelatesToRelatesToRemovedEvent` (`issue.labels[]`, `related_issue.labels[]`)
  - **The API description:** An item of `labels[]` is either a string or an object.
  - **This library:** A string is read as the object, with the string as its `name`.
  - **You see:** When a string arrived, every property but `name` is `null`.

## `subissues`

- **Where:** `GitHubWebhookSubIssuesParentIssueAddedEvent` (`parent_issue.labels[]`, `sub_issue.labels[]`), `GitHubWebhookSubIssuesParentIssueRemovedEvent` (`parent_issue.labels[]`, `sub_issue.labels[]`), `GitHubWebhookSubIssuesSubIssueAddedEvent` (`parent_issue.labels[]`, `sub_issue.labels[]`), `GitHubWebhookSubIssuesSubIssueRemovedEvent` (`parent_issue.labels[]`, `sub_issue.labels[]`)
  - **The API description:** An item of `labels[]` is either a string or an object.
  - **This library:** A string is read as the object, with the string as its `name`.
  - **You see:** When a string arrived, every property but `name` is `null`.
