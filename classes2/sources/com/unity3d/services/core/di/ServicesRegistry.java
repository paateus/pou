package com.unity3d.services.core.di;

import defpackage.g12;
import defpackage.h31;
import defpackage.i81;
import defpackage.l61;
import defpackage.lm0;
import defpackage.vz0;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ServicesRegistry implements IServicesRegistry {
    private final ConcurrentHashMap<ServiceKey, g81> _services = new ConcurrentHashMap<>();

    public static /* synthetic */ ServiceKey factory$default(ServicesRegistry servicesRegistry, String str, lm0 lm0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        str.getClass();
        lm0Var.getClass();
        vz0.e(4, "T");
        ServiceKey serviceKey = new ServiceKey(str, g12.b(Object.class));
        servicesRegistry.updateService(serviceKey, ServiceFactoryKt.factoryOf(lm0Var));
        return serviceKey;
    }

    public static /* synthetic */ Object get$default(ServicesRegistry servicesRegistry, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        str.getClass();
        vz0.e(4, "T");
        return servicesRegistry.resolveService(new ServiceKey(str, g12.b(Object.class)));
    }

    public static /* synthetic */ Object getOrNull$default(ServicesRegistry servicesRegistry, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        str.getClass();
        vz0.e(4, "T");
        return servicesRegistry.resolveServiceOrNull(new ServiceKey(str, g12.b(Object.class)));
    }

    public static /* synthetic */ ServiceKey single$default(ServicesRegistry servicesRegistry, String str, lm0 lm0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        str.getClass();
        lm0Var.getClass();
        vz0.e(4, "T");
        ServiceKey serviceKey = new ServiceKey(str, g12.b(Object.class));
        servicesRegistry.updateService(serviceKey, i81.a(lm0Var));
        return serviceKey;
    }

    public final /* synthetic */ <T> ServiceKey factory(String str, lm0 lm0Var) {
        str.getClass();
        lm0Var.getClass();
        vz0.e(4, "T");
        ServiceKey serviceKey = new ServiceKey(str, g12.b(Object.class));
        updateService(serviceKey, ServiceFactoryKt.factoryOf(lm0Var));
        return serviceKey;
    }

    public final /* synthetic */ <T> T get(String str) {
        str.getClass();
        vz0.e(4, "T");
        return (T) resolveService(new ServiceKey(str, g12.b(Object.class)));
    }

    public final /* synthetic */ <T> T getOrNull(String str) {
        str.getClass();
        vz0.e(4, "T");
        return (T) resolveServiceOrNull(new ServiceKey(str, g12.b(Object.class)));
    }

    @Override // com.unity3d.services.core.di.IServicesRegistry
    public <T> T getService(String str, l61 l61Var) {
        str.getClass();
        l61Var.getClass();
        return (T) resolveService(new ServiceKey(str, l61Var));
    }

    @Override // com.unity3d.services.core.di.IServicesRegistry
    public Map<ServiceKey, g81> getServices() {
        return this._services;
    }

    @Override // com.unity3d.services.core.di.IServicesRegistry
    public <T> T resolveService(ServiceKey serviceKey) {
        serviceKey.getClass();
        g81 g81Var = getServices().get(serviceKey);
        if (g81Var != null) {
            return (T) g81Var.getValue();
        }
        h31.a("No service instance found for ", serviceKey);
        return null;
    }

    @Override // com.unity3d.services.core.di.IServicesRegistry
    public <T> T resolveServiceOrNull(ServiceKey serviceKey) {
        serviceKey.getClass();
        g81 g81Var = getServices().get(serviceKey);
        if (g81Var == null) {
            return null;
        }
        return (T) g81Var.getValue();
    }

    public final /* synthetic */ <T> ServiceKey single(String str, lm0 lm0Var) {
        str.getClass();
        lm0Var.getClass();
        vz0.e(4, "T");
        ServiceKey serviceKey = new ServiceKey(str, g12.b(Object.class));
        updateService(serviceKey, i81.a(lm0Var));
        return serviceKey;
    }

    @Override // com.unity3d.services.core.di.IServicesRegistry
    public <T> void updateService(ServiceKey serviceKey, g81 g81Var) {
        serviceKey.getClass();
        g81Var.getClass();
        if (getServices().containsKey(serviceKey)) {
            i62.a("Cannot have multiple identical services: ", serviceKey);
        } else {
            this._services.put(serviceKey, g81Var);
        }
    }
}
