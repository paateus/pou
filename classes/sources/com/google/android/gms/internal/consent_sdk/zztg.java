package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zztg implements zztk {
    public static final Object c = new Object();
    public volatile zztk a;
    public volatile Object b = c;

    public zztg(zztk zztkVar) {
        this.a = zztkVar;
    }

    public static zztk a(zztk zztkVar) {
        return zztkVar instanceof zztg ? zztkVar : new zztg(zztkVar);
    }

    public final synchronized Object b() {
        try {
            Object obj = this.b;
            Object obj2 = c;
            if (obj != obj2) {
                return obj;
            }
            Object objL = this.a.l();
            Object obj3 = this.b;
            if (obj3 != obj2 && obj3 != objL) {
                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objL + ". This is likely due to a circular dependency.");
            }
            this.b = objL;
            this.a = null;
            return objL;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm
    public final Object l() {
        Object obj = this.b;
        return obj == c ? b() : obj;
    }
}
