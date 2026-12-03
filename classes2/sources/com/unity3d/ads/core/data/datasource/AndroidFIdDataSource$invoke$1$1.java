package com.unity3d.ads.core.data.datasource;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import defpackage.a62;
import defpackage.bn0;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.nm0;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.t40;
import defpackage.wz0;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.core.data.datasource.AndroidFIdDataSource$invoke$1$1", f = "AndroidFIdDataSource.kt", l = {19}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class AndroidFIdDataSource$invoke$1$1 extends lt2 implements bn0 {
    final /* synthetic */ Task<String> $task;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidFIdDataSource$invoke$1$1(Task<String> task, r10 r10Var) {
        super(2, r10Var);
        this.$task = task;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new AndroidFIdDataSource$invoke$1$1(this.$task, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(o20 o20Var, r10 r10Var) {
        return ((AndroidFIdDataSource$invoke$1$1) create(o20Var, r10Var)).invokeSuspend(j03.a);
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = xz0.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            return obj;
        }
        n32.b(obj);
        Task<String> task = this.$task;
        this.L$0 = task;
        this.label = 1;
        final a62 a62Var = new a62(wz0.c(this));
        final nm0 nm0Var = new nm0() { // from class: com.unity3d.ads.core.data.datasource.AndroidFIdDataSource$invoke$1$1$1$1
            public final void invoke(String str) {
                a62Var.resumeWith(l32.b(str));
            }

            @Override // defpackage.nm0
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((String) obj2);
                return j03.a;
            }
        };
        task.f(new OnSuccessListener(nm0Var) { // from class: com.unity3d.ads.core.data.datasource.AndroidFIdDataSource$sam$com_google_android_gms_tasks_OnSuccessListener$0
            private final /* synthetic */ nm0 function;

            {
                nm0Var.getClass();
                this.function = nm0Var;
            }

            public final /* synthetic */ void onSuccess(Object obj2) {
                this.function.invoke(obj2);
            }
        });
        task.d(new OnFailureListener() { // from class: com.unity3d.ads.core.data.datasource.AndroidFIdDataSource$invoke$1$1$1$2
            public final void onFailure(Exception exc) {
                exc.getClass();
                r10 r10Var = a62Var;
                l32.a aVar = l32.b;
                r10Var.resumeWith(l32.b(n32.a(exc)));
            }
        });
        Object objA = a62Var.a();
        if (objA == xz0.f()) {
            t40.c(this);
        }
        return objA == objF ? objF : objA;
    }
}
