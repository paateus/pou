package com.vungle.ads.internal.session;

import android.content.Context;
import com.iab.omid.library.vungle.internal.l;
import com.vungle.ads.internal.executor.d;
import com.vungle.ads.internal.model.s3;
import com.vungle.ads.internal.session.b;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.n;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.a71;
import defpackage.g12;
import defpackage.l32;
import defpackage.n32;
import defpackage.s92;
import defpackage.tv;
import defpackage.u31;
import defpackage.v21;
import defpackage.y61;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class b {
    public static final v21 f = u31.b(null, a.a, 1, null);
    public final String a;
    public final com.vungle.ads.internal.executor.a b;
    public File c;
    public final CopyOnWriteArrayList d;
    public boolean e;

    public b(Context context, String str, com.vungle.ads.internal.executor.a aVar, PathProvider pathProvider) {
        Object objB;
        boolean zH;
        context.getClass();
        str.getClass();
        aVar.getClass();
        pathProvider.getClass();
        this.a = str;
        this.b = aVar;
        this.c = pathProvider.b();
        this.d = new CopyOnWriteArrayList();
        if (this.c.exists()) {
            zH = true;
        } else {
            try {
                l32.a aVar2 = l32.b;
                objB = l32.b(Boolean.valueOf(this.c.createNewFile()));
            } catch (Throwable th) {
                l32.a aVar3 = l32.b;
                objB = l32.b(n32.a(th));
            }
            Throwable thE = l32.e(objB);
            if (thE != null) {
                boolean z = u.a;
                StringBuilder sbA = l.a("Fail to create unclosed ad file: ");
                sbA.append(thE.getMessage());
                t.b("UnclosedAdDetector", sbA.toString());
            }
            zH = l32.h(objB);
        }
        this.e = zH;
    }

    public static final List a(File file) {
        file.getClass();
        try {
            String strD = n.d(file);
            if (strD != null && strD.length() != 0) {
                v21 v21Var = f;
                y61 y61VarB = s92.b(v21Var.a(), g12.l(List.class, a71.c.a(g12.k(s3.class))));
                y61VarB.getClass();
                return (List) v21Var.c(y61VarB, strD);
            }
            return new ArrayList();
        } catch (Exception e) {
            boolean z = u.a;
            StringBuilder sbA = l.a("Fail to read unclosed ad file ");
            sbA.append(e.getMessage());
            t.b("UnclosedAdDetector", sbA.toString());
            return new ArrayList();
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        if (!this.e) {
            return arrayList;
        }
        List listA = a();
        if (listA != null) {
            arrayList.addAll(listA);
        }
        final File file = this.c;
        ((d) this.b).a.execute(new Runnable() { // from class: we3
            @Override // java.lang.Runnable
            public final void run() {
                b.b(file);
            }
        });
        return arrayList;
    }

    public final void b(s3 s3Var) {
        s3Var.getClass();
        if (this.e && this.d.contains(s3Var)) {
            this.d.remove(s3Var);
            a(this.d);
        }
    }

    public static final void b(File file) {
        file.getClass();
        try {
            n.b(file);
        } catch (Exception e) {
            boolean z = u.a;
            StringBuilder sbA = l.a("Fail to delete file ");
            sbA.append(e.getMessage());
            t.b("UnclosedAdDetector", sbA.toString());
        }
    }

    public final List a() {
        if (!this.e) {
            return tv.l();
        }
        final File file = this.c;
        return (List) new com.vungle.ads.internal.executor.b(((d) this.b).c().submit(new Callable() { // from class: ve3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return b.a(file);
            }
        })).get(1000L, TimeUnit.MILLISECONDS);
    }

    public final void a(s3 s3Var) {
        s3Var.getClass();
        if (this.e) {
            s3Var.a(this.a);
            this.d.add(s3Var);
            a(this.d);
        }
    }

    public final void a(CopyOnWriteArrayList copyOnWriteArrayList) {
        if (this.e) {
            try {
                v21 v21Var = f;
                y61 y61VarB = s92.b(v21Var.a(), g12.l(List.class, a71.c.a(g12.k(s3.class))));
                y61VarB.getClass();
                final String strB = v21Var.b(y61VarB, copyOnWriteArrayList);
                final File file = this.c;
                ((d) this.b).c().execute(new Runnable() { // from class: te3
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.a(file, strB);
                    }
                });
            } catch (Throwable th) {
                boolean z = u.a;
                StringBuilder sbA = l.a("Fail to write unclosed ad file ");
                sbA.append(th.getMessage());
                t.b("UnclosedAdDetector", sbA.toString());
            }
        }
    }

    public static final void a(File file, String str) {
        file.getClass();
        str.getClass();
        n.a(file, str);
    }
}
