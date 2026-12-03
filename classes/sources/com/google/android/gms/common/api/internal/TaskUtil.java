package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class TaskUtil {
    public static void a(Status status, TaskCompletionSource taskCompletionSource) {
        b(status, null, taskCompletionSource);
    }

    public static void b(Status status, Object obj, TaskCompletionSource taskCompletionSource) {
        if (status.l()) {
            taskCompletionSource.c(obj);
        } else {
            taskCompletionSource.b(ApiExceptionUtil.a(status));
        }
    }

    public static Task c(Task task) {
        return task.h(new zacx());
    }

    public static boolean d(Status status, Object obj, TaskCompletionSource taskCompletionSource) {
        return status.l() ? taskCompletionSource.e(obj) : taskCompletionSource.d(ApiExceptionUtil.a(status));
    }
}
