package com.google.android.gms.tasks;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    public DuplicateTaskCompletionException(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(Task task) {
        if (!task.o()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excL = task.l();
        return new DuplicateTaskCompletionException("Complete with: ".concat(excL != null ? "failure" : task.p() ? "result ".concat(String.valueOf(task.m())) : task.n() ? "cancellation" : "unknown issue"), excL);
    }
}
