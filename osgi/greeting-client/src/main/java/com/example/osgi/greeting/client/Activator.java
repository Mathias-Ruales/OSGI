package com.example.osgi.greeting.client;

import com.example.osgi.greeting.api.GreetingService;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;

public class Activator implements BundleActivator {

    private ServiceReference<GreetingService> greetingRef;

    @Override
    public void start(BundleContext context) throws Exception {
        System.out.println("[GreetingClient] Iniciando bundle cliente...");

        greetingRef = context.getServiceReference(GreetingService.class);
        if (greetingRef != null) {
            GreetingService service = context.getService(greetingRef);
            String msg = service.greet("Usuario");
            System.out.println("[GreetingClient] " + msg);
        } else {
            System.out.println("[GreetingClient] WARNING: GreetingService no está disponible.");
        }

        System.out.println("[GreetingClient] Bundle cliente iniciado.");
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        System.out.println("[GreetingClient] Deteniendo bundle cliente...");

        if (greetingRef != null) {
            context.ungetService(greetingRef);
            System.out.println("[GreetingClient] Referencia a GreetingService liberada.");
        }

        System.out.println("[GreetingClient] Bundle cliente detenido.");
    }
}
