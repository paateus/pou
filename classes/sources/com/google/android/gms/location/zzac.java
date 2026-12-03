package com.google.android.gms.location;

import android.location.Location;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final /* synthetic */ class zzac implements Continuation {
    public final TaskCompletionSource a;

    @Override // com.google.android.gms.tasks.Continuation
    public final Object a(Task task) {
        TaskCompletionSource taskCompletionSource = this.a;
        if (task.p()) {
            taskCompletionSource.e((Location) task.m());
        } else {
            Exception excL = task.l();
            if (excL != null) {
                taskCompletionSource.b(excL);
            }
        }
        return taskCompletionSource.a();
    }
}
