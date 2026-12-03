package com.unity3d.services.core.di;

import defpackage.d50;
import defpackage.l61;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ServiceKey {
    private final l61 instanceClass;
    private final String named;

    public ServiceKey(String str, l61 l61Var) {
        str.getClass();
        l61Var.getClass();
        this.named = str;
        this.instanceClass = l61Var;
    }

    public static /* synthetic */ ServiceKey copy$default(ServiceKey serviceKey, String str, l61 l61Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = serviceKey.named;
        }
        if ((i & 2) != 0) {
            l61Var = serviceKey.instanceClass;
        }
        return serviceKey.copy(str, l61Var);
    }

    public final String component1() {
        return this.named;
    }

    public final l61 component2() {
        return this.instanceClass;
    }

    public final ServiceKey copy(String str, l61 l61Var) {
        str.getClass();
        l61Var.getClass();
        return new ServiceKey(str, l61Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceKey)) {
            return false;
        }
        ServiceKey serviceKey = (ServiceKey) obj;
        return vz0.a(this.named, serviceKey.named) && vz0.a(this.instanceClass, serviceKey.instanceClass);
    }

    public final l61 getInstanceClass() {
        return this.instanceClass;
    }

    public final String getNamed() {
        return this.named;
    }

    public int hashCode() {
        return (this.named.hashCode() * 31) + this.instanceClass.hashCode();
    }

    public String toString() {
        return "ServiceKey(named=" + this.named + ", instanceClass=" + this.instanceClass + ')';
    }

    public /* synthetic */ ServiceKey(String str, l61 l61Var, int i, d50 d50Var) {
        this((i & 1) != 0 ? "" : str, l61Var);
    }
}
