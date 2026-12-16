# Methods

An interface for querying information from and enacting change in a Slack workspace.

Read the [docs](https://docs.slack.dev/apis/web-api/) for explanations of concepts, or explore [reference](https://docs.slack.dev/reference/methods) pages for specific functionalities.

## Making a request

```sh
$ cd methods  # Navigate to the project root
$ slack app settings  # Create an app
$ vim src/main/java/chat/ChatPostMessage.java  # Edit arguments
$ export SLACK_TOKEN=xoxb-example  # Set if unchanged
$ mvn compile exec:java -Dexec.mainClass=chat.ChatPostMessage  # Make the request
```

## What's on call

### admin

- **[admin.analytics.channels.activity](https://docs.slack.dev/reference/methods/admin.analytics.channels.activity)**: Retrieves activity metrics for each channel of an organization or workspace for one day. Returns the same metrics as the channel analytics dashboard, sorted by channel ID. [Implementation](./src/main/java/admin/analytics/channels/AdminAnalyticsChannelsActivity.java).
- **[admin.analytics.channels.metadata](https://docs.slack.dev/reference/methods/admin.analytics.channels.metadata)**: Retrieves metadata for each channel of an organization or workspace: name, topic, purpose, sharing, and member counts as of the latest day with analytics data. Sorted by channel ID, with optional search by name. [Implementation](./src/main/java/admin/analytics/channels/AdminAnalyticsChannelsMetadata.java).
- **[admin.analytics.slackbot.skills](https://docs.slack.dev/reference/methods/admin.analytics.slackbot.skills)**: Retrieve per-user Slackbot skill usage for an Enterprise organization on a single date, returned as paginated JSON. [Implementation](./src/main/java/admin/analytics/slackbot/AdminAnalyticsSlackbotSkills.java).
- **[admin.analytics.slackbot.tools](https://docs.slack.dev/reference/methods/admin.analytics.slackbot.tools)**: Retrieve per-user Slackbot tool usage for an Enterprise organization on a single date, returned as paginated JSON. [Implementation](./src/main/java/admin/analytics/slackbot/AdminAnalyticsSlackbotTools.java).
- **[admin.apps.mcp.servers.list](https://docs.slack.dev/reference/methods/admin.apps.mcp.servers.list)**: List third-party app MCP servers approved for an organization. [Implementation](./src/main/java/admin/apps/mcp/servers/AdminAppsMcpServersList.java).
- **[admin.apps.mcp.servers.permissions.list](https://docs.slack.dev/reference/methods/admin.apps.mcp.servers.permissions.list)**: List MCP servers for an app with their access control permissions. [Implementation](./src/main/java/admin/apps/mcp/servers/permissions/AdminAppsMcpServersPermissionsList.java).
- **[admin.apps.mcp.servers.permissions.set](https://docs.slack.dev/reference/methods/admin.apps.mcp.servers.permissions.set)**: Set the access control permission for who can use an MCP server. [Implementation](./src/main/java/admin/apps/mcp/servers/permissions/AdminAppsMcpServersPermissionsSet.java).
- **[admin.conversations.createForObjects](https://docs.slack.dev/reference/methods/admin.conversations.createForObjects)**: Create a Salesforce channel for the corresponding object provided. [Implementation](./src/main/java/admin/conversations/AdminConversationsCreateForObjects.java).
- **[admin.conversations.linkObjects](https://docs.slack.dev/reference/methods/admin.conversations.linkObjects)**: Link a Salesforce record to a channel. [Implementation](./src/main/java/admin/conversations/AdminConversationsLinkObjects.java).
- **[admin.conversations.unlinkObjects](https://docs.slack.dev/reference/methods/admin.conversations.unlinkObjects)**: Unlink a Salesforce record from a channel. [Implementation](./src/main/java/admin/conversations/AdminConversationsUnlinkObjects.java).
- **[admin.slackbot.skills.list](https://docs.slack.dev/reference/methods/admin.slackbot.skills.list)**: Lists metadata for skills owned by the organization, including invite-only skills. [Implementation](./src/main/java/admin/slackbot/skills/AdminSlackbotSkillsList.java).
- **[admin.slackbot.skills.publish](https://docs.slack.dev/reference/methods/admin.slackbot.skills.publish)**: Publishes Slackbot skills to an organization's catalog. [Implementation](./src/main/java/admin/slackbot/skills/AdminSlackbotSkillsPublish.java).
- **[admin.slackbot.skills.setAutoEnabled](https://docs.slack.dev/reference/methods/admin.slackbot.skills.setAutoEnabled)**: Sets who a Slackbot skill is automatically turned on for. [Implementation](./src/main/java/admin/slackbot/skills/AdminSlackbotSkillsSetAutoEnabled.java).
- **[admin.slackbot.skills.unpublish](https://docs.slack.dev/reference/methods/admin.slackbot.skills.unpublish)**: Removes Slackbot skills from the org catalog, preserving access, libraries, and deployments. [Implementation](./src/main/java/admin/slackbot/skills/AdminSlackbotSkillsUnpublish.java).

### agents

- **[agents.conversations.archive](https://docs.slack.dev/reference/methods/agents.conversations.archive)**: Archive a code channel. [Implementation](./src/main/java/agents/conversations/AgentsConversationsArchive.java).
- **[agents.conversations.create](https://docs.slack.dev/reference/methods/agents.conversations.create)**: Create a dedicated code channel for an agent session. [Implementation](./src/main/java/agents/conversations/AgentsConversationsCreate.java).
- **[agents.conversations.getCanvas](https://docs.slack.dev/reference/methods/agents.conversations.getCanvas)**: Fetch a canvas attached to a code channel. [Implementation](./src/main/java/agents/conversations/AgentsConversationsGetCanvas.java).
- **[agents.conversations.listViews](https://docs.slack.dev/reference/methods/agents.conversations.listViews)**: List the views currently attached to a code channel. [Implementation](./src/main/java/agents/conversations/AgentsConversationsListViews.java).
- **[agents.conversations.removeView](https://docs.slack.dev/reference/methods/agents.conversations.removeView)**: Remove a view from a code channel. [Implementation](./src/main/java/agents/conversations/AgentsConversationsRemoveView.java).
- **[agents.conversations.setCanvasContent](https://docs.slack.dev/reference/methods/agents.conversations.setCanvasContent)**: Replace the full markdown content of a plan canvas attached to a code channel. [Implementation](./src/main/java/agents/conversations/AgentsConversationsSetCanvasContent.java).
- **[agents.conversations.setCommands](https://docs.slack.dev/reference/methods/agents.conversations.setCommands)**: Register the set of agent-defined slash commands for the calling agent in a code channel. [Implementation](./src/main/java/agents/conversations/AgentsConversationsSetCommands.java).
- **[agents.conversations.setProperties](https://docs.slack.dev/reference/methods/agents.conversations.setProperties)**: Set properties on a code channel. [Implementation](./src/main/java/agents/conversations/AgentsConversationsSetProperties.java).
- **[agents.conversations.setView](https://docs.slack.dev/reference/methods/agents.conversations.setView)**: Create or update a view in a code channel. [Implementation](./src/main/java/agents/conversations/AgentsConversationsSetView.java).
- **[agents.sessions.rename](https://docs.slack.dev/reference/methods/agents.sessions.rename)**: Rename an agent session. [Implementation](./src/main/java/agents/sessions/AgentsSessionsRename.java).
- **[agents.sessions.setStatus](https://docs.slack.dev/reference/methods/agents.sessions.setStatus)**: Set an agent session's lifecycle status, creating the session if needed. [Implementation](./src/main/java/agents/sessions/AgentsSessionsSetStatus.java).

### apps

- **[apps.auth.external.delete](https://docs.slack.dev/reference/methods/apps.auth.external.delete)**: Delete external auth tokens only on the Slack side. [Implementation](./src/main/java/apps/auth/external/AppsAuthExternalDelete.java).
- **[apps.auth.external.get](https://docs.slack.dev/reference/methods/apps.auth.external.get)**: Get the access token for the provided token ID. [Implementation](./src/main/java/apps/auth/external/AppsAuthExternalGet.java).
- **[apps.collaborators.add](https://docs.slack.dev/reference/methods/apps.collaborators.add)**: Add a collaborator to a managed app. [Implementation](./src/main/java/apps/collaborators/AppsCollaboratorsAdd.java).
- **[apps.collaborators.list](https://docs.slack.dev/reference/methods/apps.collaborators.list)**: List collaborators for a managed app. [Implementation](./src/main/java/apps/collaborators/AppsCollaboratorsList.java).
- **[apps.collaborators.remove](https://docs.slack.dev/reference/methods/apps.collaborators.remove)**: Remove a collaborator from a managed app. [Implementation](./src/main/java/apps/collaborators/AppsCollaboratorsRemove.java).
- **[apps.connectManager](https://docs.slack.dev/reference/methods/apps.connectManager)**: Connect an existing app to the calling manager app so the manager app can configure it. The calling user must be an owner of the app being connected. [Implementation](./src/main/java/apps/AppsConnectManager.java).
- **[apps.disconnectManager](https://docs.slack.dev/reference/methods/apps.disconnectManager)**: Disconnect the manager app from a managed app so it is no longer managed. The managed app's developer regains full control. [Implementation](./src/main/java/apps/AppsDisconnectManager.java).
- **[apps.icon.set](https://docs.slack.dev/reference/methods/apps.icon.set)**: Sets the app icon. [Implementation](./src/main/java/apps/icon/AppsIconSet.java).
- **[apps.managed.permissions.set](https://docs.slack.dev/reference/methods/apps.managed.permissions.set)**: Set who can interact with a managed app. Lets the builder who created a managed app on a partner platform configure the app's permissions, using a user token or bot token from the manager app. Permissions can only be set before the app is installed: if the app is already installed, this method makes no change and returns the app's current permissions. [Implementation](./src/main/java/apps/managed/permissions/AppsManagedPermissionsSet.java).
- **[apps.managed.teamAccess.revoke](https://docs.slack.dev/reference/methods/apps.managed.teamAccess.revoke)**: Revoke a managed app's access to workspaces in an org. The app stays installed on the org, and only the workspace grants named in `team_ids` are removed. [Implementation](./src/main/java/apps/managed/teamAccess/AppsManagedTeamAccessRevoke.java).
- **[apps.managedInstall](https://docs.slack.dev/reference/methods/apps.managedInstall)**: Install a managed app on behalf of a manager app. [Implementation](./src/main/java/apps/AppsManagedInstall.java).

### assistant

- **[assistant.search.context](https://docs.slack.dev/reference/methods/assistant.search.context)**: Searches messages, files, channels and users across your Slack organization. [Implementation](./src/main/java/assistant/search/AssistantSearchContext.java).
- **[assistant.search.info](https://docs.slack.dev/reference/methods/assistant.search.info)**: Returns search capabilities on a given team. [Implementation](./src/main/java/assistant/search/AssistantSearchInfo.java).
- **[assistant.threads.setStatus](https://docs.slack.dev/reference/methods/assistant.threads.setStatus)**: Set the status for an AI assistant thread. [Implementation](./src/main/java/assistant/threads/AssistantThreadsSetStatus.java).
- **[assistant.threads.setTitle](https://docs.slack.dev/reference/methods/assistant.threads.setTitle)**: Set the title for the given assistant thread. [Implementation](./src/main/java/assistant/threads/AssistantThreadsSetTitle.java).

### blocks

- **[blocks.validate](https://docs.slack.dev/reference/methods/blocks.validate)**: Validates blocks, messages, and views Block Kit JSON payloads. [Implementation](./src/main/java/blocks/BlocksValidate.java).

### bookmarks

- **[bookmarks.add](https://docs.slack.dev/reference/methods/bookmarks.add)**: Add bookmark to a channel. [Implementation](./src/main/java/bookmarks/BookmarksAdd.java).
- **[bookmarks.edit](https://docs.slack.dev/reference/methods/bookmarks.edit)**: Edit bookmark. [Implementation](./src/main/java/bookmarks/BookmarksEdit.java).
- **[bookmarks.list](https://docs.slack.dev/reference/methods/bookmarks.list)**: List bookmark for the channel. [Implementation](./src/main/java/bookmarks/BookmarksList.java).
- **[bookmarks.remove](https://docs.slack.dev/reference/methods/bookmarks.remove)**: Remove bookmark from the channel. [Implementation](./src/main/java/bookmarks/BookmarksRemove.java).

### canvases

- **[canvases.create](https://docs.slack.dev/reference/methods/canvases.create)**: Create canvas for a user. [Implementation](./src/main/java/canvases/CanvasesCreate.java).
- **[canvases.getContent](https://docs.slack.dev/reference/methods/canvases.getContent)**: Get the content of a canvas as markdown (default) or HTML. [Implementation](./src/main/java/canvases/CanvasesGetContent.java).

### chat

- **[chat.appendStream](https://docs.slack.dev/reference/methods/chat.appendStream)**: Appends text to an existing streaming conversation. [Implementation](./src/main/java/chat/ChatAppendStream.java).
- **[chat.postMessage](https://docs.slack.dev/reference/methods/chat.postmessage)**: Sends a message to a channel. [Implementation](./src/main/java/chat/ChatPostMessage.java).
- **[chat.startStream](https://docs.slack.dev/reference/methods/chat.startStream)**: Starts a new streaming conversation. [Implementation](./src/main/java/chat/ChatStartStream.java).
- **[chat.stopStream](https://docs.slack.dev/reference/methods/chat.stopStream)**: Stops a streaming conversation. [Implementation](./src/main/java/chat/ChatStopStream.java).

### entity

- **[entity.acknowledgeCommentAction](https://docs.slack.dev/reference/methods/entity.acknowledgeCommentAction)**: Acknowledge a comment mutation (edit, delete, or post) on a work object entity. Apps call this endpoint to confirm they have processed a comment action, and the backend emits a dedicated RTM event to the user. [Implementation](./src/main/java/entity/EntityAcknowledgeCommentAction.java).
- **[entity.presentComments](https://docs.slack.dev/reference/methods/entity.presentComments)**: Provide comments for work objects. Apps call this endpoint to send per-user flexpane comment data to the client. [Implementation](./src/main/java/entity/EntityPresentComments.java).

### functions

- **[functions.distributions.permissions.add](https://docs.slack.dev/reference/methods/functions.distributions.permissions.add)**: Grant users access to a custom slack function if its permission_type is set to named_entities. [Implementation](./src/main/java/functions/distributions/permissions/FunctionsDistributionsPermissionsAdd.java).
- **[functions.distributions.permissions.list](https://docs.slack.dev/reference/methods/functions.distributions.permissions.list)**: List the access type of a custom slack function and include the users, team or org ids with access if its permission_type is set to named_entities. [Implementation](./src/main/java/functions/distributions/permissions/FunctionsDistributionsPermissionsList.java).
- **[functions.distributions.permissions.remove](https://docs.slack.dev/reference/methods/functions.distributions.permissions.remove)**: Revoke user access to a custom slack function if permission_type set to named_entities. [Implementation](./src/main/java/functions/distributions/permissions/FunctionsDistributionsPermissionsRemove.java).
- **[functions.distributions.permissions.set](https://docs.slack.dev/reference/methods/functions.distributions.permissions.set)**: Set the access type of a custom slack function and define the users, team or org ids to be granted access if permission_type is set to named_entities. [Implementation](./src/main/java/functions/distributions/permissions/FunctionsDistributionsPermissionsSet.java).
- **[functions.workflows.steps.list](https://docs.slack.dev/reference/methods/functions.workflows.steps.list)**: List the steps of a specific function of a workflow's versions. [Implementation](./src/main/java/functions/workflows/steps/FunctionsWorkflowsStepsList.java).
- **[functions.workflows.steps.responses.export](https://docs.slack.dev/reference/methods/functions.workflows.steps.responses.export)**: Download form responses of a workflow. [Implementation](./src/main/java/functions/workflows/steps/responses/FunctionsWorkflowsStepsResponsesExport.java).

### oauth

- **[oauth.v2.access](https://docs.slack.dev/reference/methods/oauth.v2.access)**: Exchanges a temporary OAuth verifier code for an access token. [Implementation](./src/main/java/oauth/v2/OAuthV2Access.java).
- **[oauth.v2.beginShortTokenRotation](https://docs.slack.dev/reference/methods/oauth.v2.beginShortTokenRotation)**: Call this to rotate the secret on an old API token with a short secret. Must be paired with a call to oauth.v2.completeShortTokenRotation to confirm the change. [Implementation](./src/main/java/oauth/v2/OAuthV2BeginShortTokenRotation.java).
- **[oauth.v2.completeShortTokenRotation](https://docs.slack.dev/reference/methods/oauth.v2.completeShortTokenRotation)**: Call this to finish rotating the secret on an old API token with a short secret. Must be paired with a call to oauth.v2.beginShortTokenRotation to start the process. [Implementation](./src/main/java/oauth/v2/OAuthV2CompleteShortTokenRotation.java).
- **[oauth.v2.user.access](https://docs.slack.dev/reference/methods/oauth.v2.user.access)**: Exchanges a temporary OAuth verifier code for a user access token. [Implementation](./src/main/java/oauth/v2/user/OAuthV2UserAccess.java).

### slackbot

- **[slackbot.feedback.list](https://docs.slack.dev/reference/methods/slackbot.feedback.list)**: List the feedback people gave Slackbot in this org, newest first. Only the last 30 days are kept. [Implementation](./src/main/java/slackbot/feedback/SlackbotFeedbackList.java).
- **[slackbot.skillSets.create](https://docs.slack.dev/reference/methods/slackbot.skillSets.create)**: Creates an empty, private Slackbot skill set and attempts to add it to the caller's library. [Implementation](./src/main/java/slackbot/skillSets/SlackbotSkillSetsCreate.java).
- **[slackbot.skillSets.delete](https://docs.slack.dev/reference/methods/slackbot.skillSets.delete)**: Deletes a Slackbot skill set. The skills in it, and their library entries, are kept. [Implementation](./src/main/java/slackbot/skillSets/SlackbotSkillSetsDelete.java).
- **[slackbot.skillSets.info](https://docs.slack.dev/reference/methods/slackbot.skillSets.info)**: Returns one Slackbot skill set and the skills in it, in display order. [Implementation](./src/main/java/slackbot/skillSets/SlackbotSkillSetsInfo.java).
- **[slackbot.skillSets.items.add](https://docs.slack.dev/reference/methods/slackbot.skillSets.items.add)**: Adds skills to a Slackbot skill set. [Implementation](./src/main/java/slackbot/skillSets/items/SlackbotSkillSetsItemsAdd.java).
- **[slackbot.skillSets.items.remove](https://docs.slack.dev/reference/methods/slackbot.skillSets.items.remove)**: Removes skills from a Slackbot skill set. [Implementation](./src/main/java/slackbot/skillSets/items/SlackbotSkillSetsItemsRemove.java).
- **[slackbot.skillSets.library.add](https://docs.slack.dev/reference/methods/slackbot.skillSets.library.add)**: Adds a Slackbot skill set to the caller's library. [Implementation](./src/main/java/slackbot/skillSets/library/SlackbotSkillSetsLibraryAdd.java).
- **[slackbot.skillSets.library.remove](https://docs.slack.dev/reference/methods/slackbot.skillSets.library.remove)**: Removes a Slackbot skill set from the caller's library. [Implementation](./src/main/java/slackbot/skillSets/library/SlackbotSkillSetsLibraryRemove.java).
- **[slackbot.skillSets.list](https://docs.slack.dev/reference/methods/slackbot.skillSets.list)**: Lists Slackbot skill sets from the caller's point of view. The skills in each set are not included. [Implementation](./src/main/java/slackbot/skillSets/SlackbotSkillSetsList.java).
- **[slackbot.skillSets.update](https://docs.slack.dev/reference/methods/slackbot.skillSets.update)**: Changes a Slackbot skill set's display name or description. [Implementation](./src/main/java/slackbot/skillSets/SlackbotSkillSetsUpdate.java).
- **[slackbot.skills.create](https://docs.slack.dev/reference/methods/slackbot.skills.create)**: Creates a skill from markdown instructions, or turns an existing canvas the caller owns into a skill. [Implementation](./src/main/java/slackbot/skills/SlackbotSkillsCreate.java).
- **[slackbot.skills.delete](https://docs.slack.dev/reference/methods/slackbot.skills.delete)**: Deletes a Slackbot skill and its canvas, and removes it from every library, skill set, and the org catalog. [Implementation](./src/main/java/slackbot/skills/SlackbotSkillsDelete.java).
- **[slackbot.skills.info](https://docs.slack.dev/reference/methods/slackbot.skills.info)**: Returns one Slackbot skill, including its instructions. [Implementation](./src/main/java/slackbot/skills/SlackbotSkillsInfo.java).
- **[slackbot.skills.library.add](https://docs.slack.dev/reference/methods/slackbot.skills.library.add)**: Turns a skill on in the caller's personal library. [Implementation](./src/main/java/slackbot/skills/library/SlackbotSkillsLibraryAdd.java).
- **[slackbot.skills.library.remove](https://docs.slack.dev/reference/methods/slackbot.skills.library.remove)**: Turns a skill off in the caller's personal library. [Implementation](./src/main/java/slackbot/skills/library/SlackbotSkillsLibraryRemove.java).
- **[slackbot.skills.list](https://docs.slack.dev/reference/methods/slackbot.skills.list)**: Lists Slackbot skills from the caller's point of view. Instructions are not included. [Implementation](./src/main/java/slackbot/skills/SlackbotSkillsList.java).
- **[slackbot.skills.update](https://docs.slack.dev/reference/methods/slackbot.skills.update)**: Changes a Slackbot skill's instructions or metadata. Only the inputs you send are changed; a call that changes nothing succeeds without writing. [Implementation](./src/main/java/slackbot/skills/SlackbotSkillsUpdate.java).
- **[slackbot.traces.list](https://docs.slack.dev/reference/methods/slackbot.traces.list)**: List Slackbot traces in this org as OTLP JSON, oldest first. Only the last 30 days are kept. Traces are loaded once a day, so a trace can take up to a day to show up. When pulling on a schedule, leave a gap of a day or more between `until` and now. [Implementation](./src/main/java/slackbot/traces/SlackbotTracesList.java).

### todos

- **[todos.create](https://docs.slack.dev/reference/methods/todos.create)**: Creates a to-do for the calling user, either a free-text to-do or one sourced from a Slack message. [Implementation](./src/main/java/todos/TodosCreate.java).
- **[todos.list](https://docs.slack.dev/reference/methods/todos.list)**: Returns the user's to-dos, including messages and files they've saved to act on, manually created to-dos, and Salesforce task to-dos. [Implementation](./src/main/java/todos/TodosList.java).
- **[todos.update](https://docs.slack.dev/reference/methods/todos.update)**: Updates one of the user's to-dos: mark it complete, reschedule it, snooze it, or retitle a manual to-do. A Salesforce task to-do can only be snoozed or woken with this method. [Implementation](./src/main/java/todos/TodosUpdate.java).

### workflows

- **[workflows.triggers.permissions.add](https://docs.slack.dev/reference/methods/workflows.triggers.permissions.add)**: Allows users to run a trigger that has its permission type set to named_entities. [Implementation](./src/main/java/workflows/triggers/permissions/WorkflowsTriggersPermissionsAdd.java).
- **[workflows.triggers.permissions.list](https://docs.slack.dev/reference/methods/workflows.triggers.permissions.list)**: Returns the permission type of a trigger and if applicable, includes the entities that have been granted access. [Implementation](./src/main/java/workflows/triggers/permissions/WorkflowsTriggersPermissionsList.java).
- **[workflows.triggers.permissions.remove](https://docs.slack.dev/reference/methods/workflows.triggers.permissions.remove)**: Revoke an entity's access to a trigger that has its permission type set to named_entities. [Implementation](./src/main/java/workflows/triggers/permissions/WorkflowsTriggersPermissionsRemove.java).
- **[workflows.triggers.permissions.set](https://docs.slack.dev/reference/methods/workflows.triggers.permissions.set)**: Set the permission type for who can run a trigger. [Implementation](./src/main/java/workflows/triggers/permissions/WorkflowsTriggersPermissionsSet.java).

