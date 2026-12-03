package ads_mobile_sdk;

import android.os.SystemClock;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class am implements OnCompleteListener {
    public final /* synthetic */ bm a;
    public final /* synthetic */ xp b;

    public am(bm bmVar, zp zpVar) {
        this.a = bmVar;
        this.b = zpVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        task.getClass();
        if (task.p()) {
            AppSetIdInfo appSetIdInfo = (AppSetIdInfo) task.m();
            a aVar = s80.b;
            this.a.c.getClass();
            fu fuVar = new fu(appSetIdInfo, u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d));
            xp xpVar = this.b;
            a aVar2 = l32.b;
            xpVar.resumeWith(l32.b(new q01(fuVar)));
            return;
        }
        if (task.n()) {
            ((as3) this.a.b).a("AppSet Id task was cancelled", (Throwable) new CancellationException("AppSet Id task was cancelled"));
            xp xpVar2 = this.b;
            a aVar3 = l32.b;
            xpVar2.resumeWith(l32.b(new m01("Gms Task for getting AppSetId was cancelled", kk1.a)));
            return;
        }
        Exception excL = task.l();
        if (excL == null) {
            excL = new Exception("AppSet Id task wasn't successful or cancelled, but had no exception.");
        }
        ((as3) this.a.b).a("Task failed while getting AppSet Id", (Throwable) excL);
        xp xpVar3 = this.b;
        a aVar4 = l32.b;
        xpVar3.resumeWith(l32.b(new j01(excL, null, null, 6)));
    }
}
