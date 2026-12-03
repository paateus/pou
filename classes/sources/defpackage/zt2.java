package defpackage;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.background.systemjob.SystemJobService;
import defpackage.j10;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class zt2 {
    public static final String b = wa1.f("SystemJobInfoConverter");
    public final ComponentName a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ek1.values().length];
            a = iArr;
            try {
                iArr[ek1.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ek1.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ek1.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ek1.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ek1.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public zt2(Context context) {
        this.a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }

    public static JobInfo.TriggerContentUri b(j10.a aVar) {
        return new JobInfo.TriggerContentUri(aVar.a(), aVar.b() ? 1 : 0);
    }

    public static int c(ek1 ek1Var) {
        int i = a.a[ek1Var.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        if (i == 5 && Build.VERSION.SDK_INT >= 26) {
            return 4;
        }
        wa1.c().a(b, String.format("API version too low. Cannot convert network type value %s", ek1Var), new Throwable[0]);
        return 1;
    }

    public static void d(JobInfo.Builder builder, ek1 ek1Var) {
        if (Build.VERSION.SDK_INT < 30 || ek1Var != ek1.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(c(ek1Var));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    public JobInfo a(ka3 ka3Var, int i) {
        nz nzVar = ka3Var.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", ka3Var.a);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", ka3Var.d());
        JobInfo.Builder extras = new JobInfo.Builder(i, this.a).setRequiresCharging(nzVar.g()).setRequiresDeviceIdle(nzVar.h()).setExtras(persistableBundle);
        d(extras, nzVar.b());
        if (!nzVar.h()) {
            extras.setBackoffCriteria(ka3Var.m, ka3Var.l == bk.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(ka3Var.a() - System.currentTimeMillis(), 0L);
        if (Build.VERSION.SDK_INT <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!ka3Var.q) {
            extras.setImportantWhileForeground(true);
        }
        if (nzVar.e()) {
            Iterator it = nzVar.a().b().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(b((j10.a) it.next()));
            }
            extras.setTriggerContentUpdateDelay(nzVar.c());
            extras.setTriggerContentMaxDelay(nzVar.d());
        }
        extras.setPersisted(false);
        if (Build.VERSION.SDK_INT >= 26) {
            extras.setRequiresBatteryNotLow(nzVar.f());
            extras.setRequiresStorageNotLow(nzVar.i());
        }
        boolean z = ka3Var.k > 0;
        if (yn.b() && ka3Var.q && !z) {
            extras.setExpedited(true);
        }
        return extras.build();
    }
}
