package com.unity3d.ads.core.data.datasource;

import androidx.lifecycle.d;
import androidx.lifecycle.f;
import androidx.lifecycle.j;
import defpackage.bn0;
import defpackage.bo;
import defpackage.bq2;
import defpackage.dq2;
import defpackage.j03;
import defpackage.lt2;
import defpackage.mg1;
import defpackage.n32;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidLifecycleDataSource implements LifecycleDataSource, f {
    private final mg1 _appActive;
    private final bq2 appActive;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[d.a.values().length];
            try {
                iArr[d.a.ON_STOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.datasource.AndroidLifecycleDataSource$registerAppLifecycle$1", f = "AndroidLifecycleDataSource.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.datasource.AndroidLifecycleDataSource$registerAppLifecycle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        int label;

        public AnonymousClass1(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidLifecycleDataSource.this.new AnonymousClass1(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass1) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            j.i.a().getLifecycle().a(AndroidLifecycleDataSource.this);
            return j03.a;
        }
    }

    public AndroidLifecycleDataSource() {
        mg1 mg1VarA = dq2.a(Boolean.TRUE);
        this._appActive = mg1VarA;
        this.appActive = rh0.b(mg1VarA);
        registerAppLifecycle();
    }

    private final void registerAppLifecycle() {
        bo.d(p20.b(), null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.unity3d.ads.core.data.datasource.LifecycleDataSource
    public boolean appIsForeground() {
        return ((Boolean) getAppActive().getValue()).booleanValue();
    }

    @Override // com.unity3d.ads.core.data.datasource.LifecycleDataSource
    public bq2 getAppActive() {
        return this.appActive;
    }

    public void onStateChanged(e91 e91Var, d.a aVar) {
        e91Var.getClass();
        aVar.getClass();
        mg1 mg1Var = this._appActive;
        int i = WhenMappings.$EnumSwitchMapping$0[aVar.ordinal()];
        boolean zBooleanValue = true;
        if (i == 1) {
            zBooleanValue = false;
        } else if (i != 2) {
            zBooleanValue = ((Boolean) getAppActive().getValue()).booleanValue();
        }
        mg1Var.setValue(Boolean.valueOf(zBooleanValue));
    }
}
