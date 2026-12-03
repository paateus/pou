package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzsf implements Iterator {
    public int a;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ zzsi d;

    public /* synthetic */ zzsf(zzsi zzsiVar, zzsh zzshVar) {
        Objects.requireNonNull(zzsiVar);
        this.d = zzsiVar;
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
        zzsi zzsiVar = this.d;
        if (i >= zzsiVar.b) {
            return !zzsiVar.c.isEmpty() && b().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        zzsi zzsiVar = this.d;
        return i < zzsiVar.b ? (zzse) zzsiVar.a[i] : (Map.Entry) b().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            t72.a("remove() was called before next()");
            return;
        }
        this.b = false;
        zzsi zzsiVar = this.d;
        zzsiVar.p();
        int i = this.a;
        if (i >= zzsiVar.b) {
            b().remove();
        } else {
            this.a = i - 1;
            zzsiVar.n(i);
        }
    }
}
