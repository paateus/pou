package ads_mobile_sdk;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.dd4;
import defpackage.y44;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class y9 extends dd4 {
    public final y44 a;

    public y9(y44 y44Var) {
        new TaskCompletionSource().a();
        this.a = y44Var;
    }

    @Override // defpackage.dd4
    public final Task a(int i, long j, Exception exc) {
        ((st1) this.a).a(i, j, exc, null);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.c(Boolean.TRUE);
        return taskCompletionSource.a();
    }
}
