package com.unity3d.services.core.di;

import defpackage.l61;
import defpackage.nk;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface IServicesRegistry {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getService$default(IServicesRegistry iServicesRegistry, String str, l61 l61Var, int i, Object obj) {
            if (obj != null) {
                nk.a("Super calls with default arguments not supported in this target, function: getService");
                return null;
            }
            if ((i & 1) != 0) {
                str = "";
            }
            return iServicesRegistry.getService(str, l61Var);
        }
    }

    <T> T getService(String str, l61 l61Var);

    Map<ServiceKey, g81> getServices();

    <T> T resolveService(ServiceKey serviceKey);

    <T> T resolveServiceOrNull(ServiceKey serviceKey);

    <T> void updateService(ServiceKey serviceKey, g81 g81Var);
}
