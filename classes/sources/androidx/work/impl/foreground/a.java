package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import defpackage.bd0;
import defpackage.ka3;
import defpackage.o93;
import defpackage.ou2;
import defpackage.p93;
import defpackage.vj0;
import defpackage.wa1;
import defpackage.z93;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class a implements o93, bd0 {
    public static final String k = wa1.f("SystemFgDispatcher");
    public Context a;
    public z93 b;
    public final ou2 c;
    public final Object d = new Object();
    public String e;
    public final Map f;
    public final Map g;
    public final Set h;
    public final p93 i;
    public b j;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    public class RunnableC0034a implements Runnable {
        public final /* synthetic */ WorkDatabase a;
        public final /* synthetic */ String b;

        public RunnableC0034a(WorkDatabase workDatabase, String str) {
            this.a = workDatabase;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ka3 ka3VarL = this.a.workSpecDao().l(this.b);
            if (ka3VarL == null || !ka3VarL.b()) {
                return;
            }
            synchronized (a.this.d) {
                a.this.g.put(this.b, ka3VarL);
                a.this.h.add(ka3VarL);
                a aVar = a.this;
                aVar.i.d(aVar.h);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface b {
        void b(int i, int i2, Notification notification);

        void c(int i, Notification notification);

        void d(int i);

        void stop();
    }

    public a(Context context) {
        this.a = context;
        z93 z93VarK = z93.k(context);
        this.b = z93VarK;
        ou2 ou2VarP = z93VarK.p();
        this.c = ou2VarP;
        this.e = null;
        this.f = new LinkedHashMap();
        this.h = new HashSet();
        this.g = new HashMap();
        this.i = new p93(this.a, ou2VarP, this);
        this.b.m().d(this);
    }

    public static Intent a(Context context, String str, vj0 vj0Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", vj0Var.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", vj0Var.a());
        intent.putExtra("KEY_NOTIFICATION", vj0Var.b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent d(Context context, String str, vj0 vj0Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", vj0Var.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", vj0Var.a());
        intent.putExtra("KEY_NOTIFICATION", vj0Var.b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent e(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    @Override // defpackage.o93
    public void b(List list) {
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            wa1.c().a(k, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
            this.b.w(str);
        }
    }

    @Override // defpackage.bd0
    public void c(String str, boolean z) {
        Map.Entry entry;
        synchronized (this.d) {
            try {
                ka3 ka3Var = (ka3) this.g.remove(str);
                if (ka3Var != null ? this.h.remove(ka3Var) : false) {
                    this.i.d(this.h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        vj0 vj0Var = (vj0) this.f.remove(str);
        if (str.equals(this.e) && this.f.size() > 0) {
            Iterator it = this.f.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.e = (String) entry.getKey();
            if (this.j != null) {
                vj0 vj0Var2 = (vj0) entry.getValue();
                this.j.b(vj0Var2.c(), vj0Var2.a(), vj0Var2.b());
                this.j.d(vj0Var2.c());
            }
        }
        b bVar = this.j;
        if (vj0Var == null || bVar == null) {
            return;
        }
        wa1.c().a(k, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(vj0Var.c()), str, Integer.valueOf(vj0Var.a())), new Throwable[0]);
        bVar.d(vj0Var.c());
    }

    public final void g(Intent intent) {
        wa1.c().d(k, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.b.f(UUID.fromString(stringExtra));
    }

    public final void h(Intent intent) {
        int iA = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        wa1.c().a(k, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (notification == null || this.j == null) {
            return;
        }
        this.f.put(stringExtra, new vj0(intExtra, notification, intExtra2));
        if (TextUtils.isEmpty(this.e)) {
            this.e = stringExtra;
            this.j.b(intExtra, intExtra2, notification);
            return;
        }
        this.j.c(intExtra, notification);
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = this.f.entrySet().iterator();
        while (it.hasNext()) {
            iA |= ((vj0) ((Map.Entry) it.next()).getValue()).a();
        }
        vj0 vj0Var = (vj0) this.f.get(this.e);
        if (vj0Var != null) {
            this.j.b(vj0Var.c(), iA, vj0Var.b());
        }
    }

    public final void i(Intent intent) {
        wa1.c().d(k, String.format("Started foreground service %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        this.c.b(new RunnableC0034a(this.b.o(), stringExtra));
    }

    public void j(Intent intent) {
        wa1.c().d(k, "Stopping foreground service", new Throwable[0]);
        b bVar = this.j;
        if (bVar != null) {
            bVar.stop();
        }
    }

    public void k() {
        this.j = null;
        synchronized (this.d) {
            this.i.e();
        }
        this.b.m().i(this);
    }

    public void l(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            i(intent);
            h(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            h(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            g(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            j(intent);
        }
    }

    public void m(b bVar) {
        if (this.j != null) {
            wa1.c().b(k, "A callback already exists.", new Throwable[0]);
        } else {
            this.j = bVar;
        }
    }

    @Override // defpackage.o93
    public void f(List list) {
    }
}
