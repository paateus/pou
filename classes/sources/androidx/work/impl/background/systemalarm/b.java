package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.d;
import defpackage.ka3;
import defpackage.p93;
import defpackage.wa1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class b {
    public static final String e = wa1.f("ConstraintsCmdHandler");
    public final Context a;
    public final int b;
    public final d c;
    public final p93 d;

    public b(Context context, int i, d dVar) {
        this.a = context;
        this.b = i;
        this.c = dVar;
        this.d = new p93(context, dVar.f(), null);
    }

    public void a() {
        List<ka3> listF = this.c.g().o().workSpecDao().f();
        ConstraintProxy.a(this.a, listF);
        this.d.d(listF);
        ArrayList arrayList = new ArrayList(listF.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (ka3 ka3Var : listF) {
            String str = ka3Var.a;
            if (jCurrentTimeMillis >= ka3Var.a() && (!ka3Var.b() || this.d.c(str))) {
                arrayList.add(ka3Var);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = ((ka3) obj).a;
            Intent intentB = a.b(this.a, str2);
            wa1.c().a(e, String.format("Creating a delay_met command for workSpec with id (%s)", str2), new Throwable[0]);
            d dVar = this.c;
            dVar.k(new d.b(dVar, intentB, this.b));
        }
        this.d.e();
    }
}
