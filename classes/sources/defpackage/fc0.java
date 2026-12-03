package defpackage;

import android.os.Build;
import android.text.TextUtils;
import androidx.work.b;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import defpackage.ka3;
import defpackage.zm1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class fc0 implements Runnable {
    public static final String c = wa1.f("EnqueueRunnable");
    public final r93 a;
    public final an1 b = new an1();

    public fc0(r93 r93Var) {
        this.a = r93Var;
    }

    public static boolean b(r93 r93Var) {
        boolean zC = c(r93Var.g(), r93Var.f(), (String[]) r93.l(r93Var).toArray(new String[0]), r93Var.d(), r93Var.b());
        r93Var.k();
        return zC;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0135 A[PHI: r0 r8 r11 r12 r13
      0x0135: PHI (r0v1 java.lang.String[]) = 
      (r0v0 java.lang.String[])
      (r0v0 java.lang.String[])
      (r0v0 java.lang.String[])
      (r0v13 java.lang.String[])
      (r0v13 java.lang.String[])
     binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r8v2 boolean) = (r8v1 boolean), (r8v1 boolean), (r8v1 boolean), (r8v5 boolean), (r8v6 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r11v2 boolean) = (r11v1 boolean), (r11v1 boolean), (r11v1 boolean), (r11v4 boolean), (r11v4 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r12v2 boolean) = (r12v1 boolean), (r12v1 boolean), (r12v1 boolean), (r12v5 boolean), (r12v5 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r13v2 boolean) = (r13v1 boolean), (r13v1 boolean), (r13v1 boolean), (r13v5 boolean), (r13v5 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(z93 z93Var, List list, String[] strArr, String str, gd0 gd0Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String[] strArr2 = strArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabaseO = z93Var.o();
        boolean z5 = strArr2 != null && strArr2.length > 0;
        if (z5) {
            z = false;
            z2 = false;
            z3 = true;
            for (String str2 : strArr2) {
                ka3 ka3VarL = workDatabaseO.workSpecDao().l(str2);
                if (ka3VarL == null) {
                    wa1.c().b(c, String.format("Prerequisite %s doesn't exist; not enqueuing", str2), new Throwable[0]);
                    return false;
                }
                v93 v93Var = ka3VarL.b;
                z3 &= v93Var == v93.SUCCEEDED;
                if (v93Var == v93.FAILED) {
                    z2 = true;
                } else if (v93Var == v93.CANCELLED) {
                    z = true;
                }
            }
        } else {
            z = false;
            z2 = false;
            z3 = true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z5) {
            z4 = false;
        } else {
            List<ka3.b> listC = workDatabaseO.workSpecDao().c(str);
            if (!listC.isEmpty()) {
                if (gd0Var == gd0.APPEND || gd0Var == gd0.APPEND_OR_REPLACE) {
                    y50 y50VarDependencyDao = workDatabaseO.dependencyDao();
                    List arrayList = new ArrayList();
                    for (ka3.b bVar : listC) {
                        if (!y50VarDependencyDao.d(bVar.a)) {
                            v93 v93Var2 = bVar.b;
                            boolean z6 = (v93Var2 == v93.SUCCEEDED) & z3;
                            if (v93Var2 == v93.FAILED) {
                                z2 = true;
                            } else if (v93Var2 == v93.CANCELLED) {
                                z = true;
                            }
                            arrayList.add(bVar.a);
                            z3 = z6;
                        }
                    }
                    if (gd0Var == gd0.APPEND_OR_REPLACE && (z || z2)) {
                        la3 la3VarWorkSpecDao = workDatabaseO.workSpecDao();
                        Iterator it = la3VarWorkSpecDao.c(str).iterator();
                        while (it.hasNext()) {
                            la3VarWorkSpecDao.a(((ka3.b) it.next()).a);
                        }
                        arrayList = Collections.EMPTY_LIST;
                        z = false;
                        z2 = false;
                    }
                    strArr2 = (String[]) arrayList.toArray(strArr2);
                    z5 = strArr2.length > 0;
                    z4 = false;
                } else {
                    if (gd0Var == gd0.KEEP) {
                        Iterator it2 = listC.iterator();
                        while (it2.hasNext()) {
                            v93 v93Var3 = ((ka3.b) it2.next()).b;
                            if (v93Var3 == v93.ENQUEUED || v93Var3 == v93.RUNNING) {
                                return false;
                            }
                        }
                    }
                    vp.c(str, z93Var, false).run();
                    la3 la3VarWorkSpecDao2 = workDatabaseO.workSpecDao();
                    Iterator it3 = listC.iterator();
                    while (it3.hasNext()) {
                        la3VarWorkSpecDao2.a(((ka3.b) it3.next()).a);
                    }
                    z4 = true;
                }
            }
        }
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            ja3 ja3Var = (ja3) it4.next();
            ka3 ka3VarC = ja3Var.c();
            if (!z5 || z3) {
                if (ka3VarC.d()) {
                    ka3VarC.n = 0L;
                } else {
                    ka3VarC.n = jCurrentTimeMillis;
                }
            } else if (z2) {
                ka3VarC.b = v93.FAILED;
            } else if (z) {
                ka3VarC.b = v93.CANCELLED;
            } else {
                ka3VarC.b = v93.BLOCKED;
            }
            if (Build.VERSION.SDK_INT <= 25) {
                g(ka3VarC);
            }
            if (ka3VarC.b == v93.ENQUEUED) {
                z4 = true;
            }
            workDatabaseO.workSpecDao().n(ka3VarC);
            if (z5) {
                int length = strArr2.length;
                int i = 0;
                while (i < length) {
                    workDatabaseO.dependencyDao().a(new x50(ja3Var.a(), strArr2[i]));
                    i++;
                    strArr2 = strArr2;
                    it4 = it4;
                }
            }
            String[] strArr3 = strArr2;
            Iterator it5 = it4;
            Iterator it6 = ja3Var.b().iterator();
            while (it6.hasNext()) {
                workDatabaseO.workTagDao().a(new na3((String) it6.next(), ja3Var.a()));
            }
            if (!zIsEmpty) {
                workDatabaseO.workNameDao().a(new ba3(str, ja3Var.a()));
            }
            strArr2 = strArr3;
            it4 = it5;
        }
        return z4;
    }

    public static boolean e(r93 r93Var) {
        List<r93> listE = r93Var.e();
        boolean z = false;
        if (listE != null) {
            boolean zE = false;
            for (r93 r93Var2 : listE) {
                if (r93Var2.j()) {
                    wa1.c().h(c, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", r93Var2.c())), new Throwable[0]);
                } else {
                    zE |= e(r93Var2);
                }
            }
            z = zE;
        }
        return b(r93Var) | z;
    }

    public static void g(ka3 ka3Var) {
        nz nzVar = ka3Var.j;
        String str = ka3Var.c;
        if (str.equals(ConstraintTrackingWorker.class.getName())) {
            return;
        }
        if (nzVar.f() || nzVar.i()) {
            b.a aVar = new b.a();
            aVar.c(ka3Var.e).g("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
            ka3Var.c = ConstraintTrackingWorker.class.getName();
            ka3Var.e = aVar.a();
        }
    }

    public boolean a() {
        WorkDatabase workDatabaseO = this.a.g().o();
        workDatabaseO.beginTransaction();
        try {
            boolean zE = e(this.a);
            workDatabaseO.setTransactionSuccessful();
            return zE;
        } finally {
            workDatabaseO.endTransaction();
        }
    }

    public zm1 d() {
        return this.b;
    }

    public void f() {
        z93 z93VarG = this.a.g();
        z62.b(z93VarG.i(), z93VarG.o(), z93VarG.n());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.a.h()) {
                throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.a));
            }
            if (a()) {
                do1.a(this.a.g().h(), RescheduleReceiver.class, true);
                f();
            }
            this.b.a(zm1.a);
        } catch (Throwable th) {
            this.b.a(new zm1.b.a(th));
        }
    }
}
