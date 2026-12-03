package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzif implements Iterator {
    public int a;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ zzii d;

    public /* synthetic */ zzif(zzii zziiVar, zzih zzihVar) {
        Objects.requireNonNull(zziiVar);
        this.d = zziiVar;
        this.a = -1;
    }

    public final Iterator b() {
        if (this.c == null) {
            this.c = this.d.c.entrySet().iterator();
        }
        return this.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a + 1;
        zzii zziiVar = this.d;
        if (i >= zziiVar.b) {
            return !zziiVar.c.isEmpty() && b().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        zzii zziiVar = this.d;
        return i < zziiVar.b ? (zzie) zziiVar.a[i] : (Map.Entry) b().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            t72.a("remove() was called before next()");
            return;
        }
        this.b = false;
        zzii zziiVar = this.d;
        zziiVar.p();
        int i = this.a;
        if (i >= zziiVar.b) {
            b().remove();
        } else {
            this.a = i - 1;
            zziiVar.n(i);
        }
    }
}
