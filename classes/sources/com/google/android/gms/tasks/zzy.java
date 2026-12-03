package com.google.android.gms.tasks;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final /* synthetic */ class zzy implements OnCompleteListener {
    public final /* synthetic */ com.google.android.gms.internal.tasks.zza a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ zzb c;

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        this.a.removeCallbacksAndMessages(null);
        TaskCompletionSource taskCompletionSource = this.b;
        if (task.p()) {
            taskCompletionSource.e(task.m());
        } else {
            if (task.n()) {
                this.c.b();
                return;
            }
            Exception excL = task.l();
            excL.getClass();
            taskCompletionSource.d(excL);
        }
    }
}
