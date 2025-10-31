package com.myenterprise;

import info.magnolia.types.datasource.jcr.WorkspaceInitializeEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Event handler for the {@link WorkspaceInitializeEvent}.
 * <p>
 * This handler is triggered when a new JCR workspace is initialized in Magnolia.
 * Its primary purpose is to log the event and can be extended to perform
 * additional setup tasks, such as applying default Access Control Lists (ACLs),
 * on the newly created workspace.
 */
public class MgnlWorkspaceInitializeHandler implements WorkspaceInitializeEvent.Handler {

    /**
     * SLF4J logger for this class.
     */
    private static final Logger log = LoggerFactory.getLogger(MgnlWorkspaceInitializeHandler.class);

    /**
     * Stores the name of the workspace that triggered the initialization event.
     */
    private String workspace;

    /**
     * Callback method executed when a {@link WorkspaceInitializeEvent} is fired.
     * It captures the workspace name and logs the initialization.
     *
     * @param workspaceInitializeEvent The event containing details about the
     * initialized workspace.
     */
    @Override
    public void workspaceInitialized(WorkspaceInitializeEvent workspaceInitializeEvent) {
        try {
            this.workspace = workspaceInitializeEvent.getWorkspace();
            log.info("The workspace {} was initialized.", this.workspace);
        } catch (Exception error){
            // Unexpected error during the implementation of ACLs in the new workspace
            log.error("Unexpected error while handling the initialization of workspace {}", this.workspace);
        }
    }
}