package com.google.android.gms.internal.consent_sdk;

import defpackage.nl3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzdx extends zzeb {
    public final Object a;
    public boolean b;

    public zzdx(Object obj) {
        this.a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            nl3.a();
            return null;
        }
        this.b = true;
        return this.a;
    }
}
