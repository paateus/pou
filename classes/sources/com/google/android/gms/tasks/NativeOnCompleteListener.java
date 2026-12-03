package com.google.android.gms.tasks;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class NativeOnCompleteListener implements OnCompleteListener<Object> {
    public final long a;

    public native void nativeOnComplete(long j, Object obj, boolean z, boolean z2, String str);

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        Object objM;
        String message;
        Exception excL;
        if (task.p()) {
            objM = task.m();
            message = null;
        } else if (task.n() || (excL = task.l()) == null) {
            objM = null;
            message = null;
        } else {
            message = excL.getMessage();
            objM = null;
        }
        nativeOnComplete(this.a, objM, task.p(), task.n(), message);
    }
}
