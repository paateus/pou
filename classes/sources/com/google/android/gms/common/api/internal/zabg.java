package com.google.android.gms.common.api.internal;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class zabg {
    public final zabf a;

    public zabg(zabf zabfVar) {
        this.a = zabfVar;
    }

    public abstract void a();

    public final void b(zabi zabiVar) {
        zabiVar.a.lock();
        try {
            if (zabiVar.s == this.a) {
                a();
            }
        } finally {
            zabiVar.a.unlock();
        }
    }
}
