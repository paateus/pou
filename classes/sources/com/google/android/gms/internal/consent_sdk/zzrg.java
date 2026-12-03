package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzrg implements zzro {
    public final zzro[] a;

    public zzrg(zzro... zzroVarArr) {
        this.a = zzroVarArr;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzro
    public final zzrn a(Class cls) {
        for (int i = 0; i < 2; i++) {
            zzro zzroVar = this.a[i];
            if (zzroVar.b(cls)) {
                return zzroVar.a(cls);
            }
        }
        nk.a("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzro
    public final boolean b(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
