package com.google.android.gms.internal.play_billing;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzp {
    public Object a;
    public zzt b;
    public zzv c = zzv.h();
    public boolean d;

    public final void a() {
        this.a = null;
        this.b = null;
        this.c.c(null);
    }

    public final boolean b(Object obj) {
        this.d = true;
        zzt zztVar = this.b;
        boolean z = zztVar != null && zztVar.a(obj);
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final void finalize() {
        zzv zzvVar;
        zzt zztVar = this.b;
        if (zztVar != null && !zztVar.isDone()) {
            zztVar.b(new zzq("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a))));
        }
        if (this.d || (zzvVar = this.c) == null) {
            return;
        }
        zzvVar.c(null);
    }
}
