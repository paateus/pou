package ads_mobile_sdk;

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class x93 implements Runnable {
    public final TaskCompletionSource a;

    public x93() {
        this.a = null;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e) {
            TaskCompletionSource taskCompletionSource = this.a;
            if (taskCompletionSource != null) {
                taskCompletionSource.d(e);
            }
        }
    }

    public x93(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }
}
