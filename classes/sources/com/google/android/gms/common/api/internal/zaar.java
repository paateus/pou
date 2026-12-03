package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zaar extends com.google.android.gms.signin.internal.zac {
    public final WeakReference a;

    public zaar(zaaw zaawVar) {
        this.a = new WeakReference(zaawVar);
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    public final void O(com.google.android.gms.signin.internal.zak zakVar) {
        zaaw zaawVar = (zaaw) this.a.get();
        if (zaawVar == null) {
            return;
        }
        zaawVar.a.l(new zaaq(this, zaawVar, zaawVar, zakVar));
    }
}
