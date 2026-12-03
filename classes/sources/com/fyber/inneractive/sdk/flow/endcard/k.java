package com.fyber.inneractive.sdk.flow.endcard;

import android.content.Context;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.flow.a1;
import com.fyber.inneractive.sdk.flow.v0;
import com.fyber.inneractive.sdk.flow.z0;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k {
    public final a1 a;
    public final m b;
    public final boolean c;
    public final com.fyber.inneractive.sdk.flow.endcard.loaders.b d;
    public final h e;
    public final int f;
    public final AtomicBoolean g;
    public final Object h;

    public k(Context context, v0 v0Var, z0 z0Var) {
        a1 a1Var = new a1(context, v0Var);
        m mVar = new m();
        this.b = mVar;
        this.g = new AtomicBoolean(false);
        this.h = new Object();
        this.a = a1Var;
        this.c = !TextUtils.equals(a1Var.d.B, "1");
        h hVar = new h(z0Var);
        this.e = hVar;
        this.f = hVar.b;
        this.d = new com.fyber.inneractive.sdk.flow.endcard.loaders.b(a1Var, mVar);
    }

    public final b a() {
        synchronized (this.h) {
            try {
                if (!this.g.compareAndSet(false, true)) {
                    return this.b.a();
                }
                b bVarB = b();
                this.e.a(this.b);
                return bVarB;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final b b() {
        b bVar;
        m mVar = this.b;
        int size = mVar.a.size();
        int i = mVar.c;
        do {
            i++;
            if (i >= size) {
                return null;
            }
            bVar = (b) mVar.a.get(i);
        } while (!bVar.l());
        if (bVar.i() == com.fyber.inneractive.sdk.model.vast.i.Default_End_Card) {
            for (int size2 = mVar.b.size() - 1; size2 >= 0; size2--) {
                if (((b) mVar.b.get(size2)) instanceof o) {
                    return null;
                }
            }
            if (mVar.c >= 0) {
                return null;
            }
        } else if (bVar instanceof c) {
            int i2 = i + 1;
            for (int size3 = mVar.a.size() - 1; size3 >= i2; size3--) {
                b bVar2 = (b) mVar.a.get(size3);
                if (bVar2 instanceof c) {
                    bVar2.destroy();
                    mVar.a.remove(size3);
                }
            }
        }
        mVar.c = i;
        mVar.b.add(bVar);
        bVar.e = mVar.b.size();
        return bVar;
    }
}
