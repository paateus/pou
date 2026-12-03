package com.unity3d.ads.core.data.datasource;

import com.unity3d.ads.core.data.datasource.CachedFIdDataSource;
import defpackage.bn0;
import defpackage.bo;
import defpackage.h20;
import defpackage.i20;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.nm0;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CachedFIdDataSource implements FIdDataSource {
    private final FIdDataSource dataSource;
    private AtomicBoolean loaded;
    private o20 scope;
    private volatile String value;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.datasource.CachedFIdDataSource$1", f = "CachedFIdDataSource.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.datasource.CachedFIdDataSource$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        int label;

        public AnonymousClass1(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return CachedFIdDataSource.this.new AnonymousClass1(r10Var);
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
            CachedFIdDataSource cachedFIdDataSource = CachedFIdDataSource.this;
            cachedFIdDataSource.value = cachedFIdDataSource.dataSource.invoke();
            return j03.a;
        }
    }

    public CachedFIdDataSource(h20 h20Var, FIdDataSource fIdDataSource) {
        h20Var.getClass();
        fIdDataSource.getClass();
        this.dataSource = fIdDataSource;
        this.loaded = new AtomicBoolean(false);
        o20 o20VarH = p20.h(p20.a(h20Var), new CachedFIdDataSource$special$$inlined$CoroutineExceptionHandler$1(i20.Ro));
        this.scope = o20VarH;
        bo.d(o20VarH, null, null, new AnonymousClass1(null), 3, null).a0(new nm0() { // from class: dp
            @Override // defpackage.nm0
            public final Object invoke(Object obj) {
                return CachedFIdDataSource.a(this.a, (Throwable) obj);
            }
        });
    }

    public static j03 a(CachedFIdDataSource cachedFIdDataSource, Throwable th) {
        p20.d(cachedFIdDataSource.scope, null, 1, null);
        cachedFIdDataSource.loaded.set(true);
        return j03.a;
    }

    @Override // com.unity3d.ads.core.data.datasource.FIdDataSource
    public String invoke() {
        if (this.loaded.get()) {
            return this.value;
        }
        return null;
    }
}
