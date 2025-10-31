package com.myenterprise;

import info.magnolia.event.EventBus;
import info.magnolia.event.HandlerRegistration;
import info.magnolia.event.SystemEventBus;
import info.magnolia.module.ModuleLifecycle;
import info.magnolia.module.ModuleLifecycleContext;
import info.magnolia.types.datasource.jcr.WorkspaceInitializeEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.inject.Inject;
import javax.inject.Named;

/**
 * Magnolia module lifecycle class responsible for listening to workspace initialization events.
 * When a new workspace is initialized, it triggers a handler to perform specific actions.
 */
public class MgnlWorkspaceInitializerModule implements ModuleLifecycle {

    /**
     * SLF4J logger instance for this class.
     */
    private static final Logger log = LoggerFactory.getLogger(MgnlWorkspaceInitializerModule.class);

    /**
     * The system-level event bus, injected to manage event handling.
     */
    private final EventBus eventBus;

    /**
     * The registration handler for the workspace initialization event listener.
     * This is used to unregister the handler when the module stops.
     */
    private HandlerRegistration handler;

    /**
     * Constructs a new instance and injects the system event bus.
     *
     * @param eventBus The system event bus provided by Magnolia's DI container.
     */
    @Inject
    MgnlWorkspaceInitializerModule(@Named(SystemEventBus.NAME) EventBus eventBus) {
        this.eventBus = eventBus;
    }

    /**
     * Called when the module is started.
     * It registers a handler for the {@link WorkspaceInitializeEvent} to listen for
     * the creation of new JCR workspaces.
     *
     * @param moduleLifecycleContext The context for the module lifecycle.
     */
    @Override
    public void start(ModuleLifecycleContext moduleLifecycleContext) {
        try{
            log.info("Listening for workspace initialization events...");
            this.handler = eventBus.addHandler(WorkspaceInitializeEvent.class, new MgnlWorkspaceInitializeHandler());
        } catch (Exception error){
            log.error("Unexpected error at start the listener of new workspaces: {}", error.toString());
        }
    }

    /**
     * Called when the module is stopped.
     * It removes the previously registered event handler to prevent memory leaks and
     * stop listening for events.
     *
     * @param moduleLifecycleContext The context for the module lifecycle.
     */
    @Override
    public void stop(ModuleLifecycleContext moduleLifecycleContext) {
        try{
            log.info("Stopping listener for workspace initialization events...");
            this.handler.removeHandler();
        } catch (Exception error){
            log.error("Unexpected error at stop the listener of new workspaces: {}", error.toString());
        }
    }
}