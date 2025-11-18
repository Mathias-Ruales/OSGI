package com.example.osgi.greeting.internal;

import com.example.osgi.greeting.api.GreetingService;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class Activator implements BundleActivator {

    private ServiceRegistration<GreetingService> registration;

    @Override
    public void start(BundleContext context) throws Exception {
        System.out.println("[GreetingService] Iniciando bundle de servicio...");

        GreetingService service = new GreetingServiceImpl();
        registration = context.registerService(GreetingService.class, service, null);

        System.out.println("[GreetingService] Servicio GreetingService registrado.");
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        System.out.println("[GreetingService] Deteniendo bundle de servicio...");

        if (registration != null) {
            registration.unregister();
            System.out.println("[GreetingService] Servicio GreetingService desregistrado.");
        }
    }
}
