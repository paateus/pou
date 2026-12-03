package com.google.android.gms.internal.appset;

import android.content.Context;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzr implements AppSetIdClient {
    public final AppSetIdClient a;
    public final AppSetIdClient b;

    public zzr(Context context) {
        this.a = new zzp(context, GoogleApiAvailabilityLight.g());
        this.b = zzl.d(context);
    }

    public static /* synthetic */ Task b(zzr zzrVar, Task task) {
        if (!task.p() && !task.n()) {
            Exception excL = task.l();
            if (excL instanceof ApiException) {
                int iB = ((ApiException) excL).b();
                if (iB == 43001 || iB == 43002 || iB == 43003 || iB == 17) {
                    return zzrVar.b.a();
                }
                if (iB == 43000) {
                    return Tasks.a(new Exception("Failed to get app set ID due to an internal error. Please try again later."));
                }
                if (iB == 15) {
                    return Tasks.a(new Exception("The operation to get app set ID timed out. Please try again later."));
                }
            }
        }
        return task;
    }

    @Override // com.google.android.gms.appset.AppSetIdClient
    public final Task a() {
        return this.a.a().j(new Continuation() { // from class: com.google.android.gms.internal.appset.zzq
            @Override // com.google.android.gms.tasks.Continuation
            public final Object a(Task task) {
                return zzr.b(this.a, task);
            }
        });
    }
}
