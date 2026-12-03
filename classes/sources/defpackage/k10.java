package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k10 {
    public final Set a = new CopyOnWriteArraySet();
    public volatile Context b;

    public final void a(mm1 mm1Var) {
        mm1Var.getClass();
        Context context = this.b;
        if (context != null) {
            mm1Var.a(context);
        }
        this.a.add(mm1Var);
    }

    public final void b() {
        this.b = null;
    }

    public final void c(Context context) {
        context.getClass();
        this.b = context;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((mm1) it.next()).a(context);
        }
    }

    public final Context d() {
        return this.b;
    }

    public final void e(mm1 mm1Var) {
        mm1Var.getClass();
        this.a.remove(mm1Var);
    }
}
