# Mgnl Workspace Initializer
The responsibility of this module is to execute tasks (automations) for each workspace is created.
Easing the management of Magnolia.

# How to work
The class `MgnlWorkspaceInitializerModule` is responsible for registers a handler for the
WorkspaceInitializeEvent to listen for the creation of new JCR workspaces. And unregister at stop the module
# Deployment
## Configuration
### Logging
When the module is installed in Magnolia instance, you must configure the log4j2.xml for show the logs
```xml
<Logger name="com.myenterprise" level="INFO"/>
```
### config file
The config.yaml is in Resources Files `modules > mgnl-workspace-initializer > config.yaml`
You can create folder `mgnl-workspace-initializer/config.yaml` inside your light modules' folder.
For manage it since light modules' folder

# Business logic proposal
```yaml
userroles:
  enabled: true
  roles:
    role1:
      - permissions: read # read-only, deny, read/write
        path: /
    role2:
      - permissions: read/write
        path: /config
excludePropertiesExportCommand:
  enabled: true
  config:
    extends: ../config
    # mgnlCreated: mgnl:created
    # ...
```
This module is modulable having different tasks where is possible enable or disable it
## userroles
This module add for each role specified `role1, role2` the ACLs configured.

So each time is created a new workspace, in the roles is added the ACLs with the access permissions of workspace

with your stack of permissions and paths

Bing the permissions:
- 0: Deny
- 8: read-only
- 63: read/write

## excludePropertiesExportCommand
This module add the configuration for exclude Properties at export data in the new workspace.
In the `/modules/ui-admincentral/commands/default/export/filters` of Configuration App adds the node:
```
<workspace>
     * extends ../config
```

Or the configured in the `config.yaml` of mgnl-workspace-initializer.

For example if the `config.yaml` has:
```yaml
excludePropertiesExportCommand:
  enabled: true
  config:
    mgnlCreated: mgnl:created
    jcrUuid: jcr:uuid
```

At craete the new workspace will be added in `/modules/ui-admincentral/commands/default/export/filters` the nodes structure:
```
<workspace>
    * mgnlCreated mgnl:created
    * jcrUuid jcr:uuid
```
independently of configuration in `/modules/ui-admincentral/commands/default/export/filters/config`, so this won't applied.



For each module also could do the deleting workspaces configured non-existent. Executing it in each restart of module.