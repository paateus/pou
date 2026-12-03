package com.unity3d.services.core.configuration;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.net.CronetProviderInstaller;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.SdkProperties;
import defpackage.bn0;
import defpackage.bo;
import defpackage.c70;
import defpackage.d50;
import defpackage.g12;
import defpackage.h20;
import defpackage.i20;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.tv;
import defpackage.xz0;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AdsSdkInitializer implements sy0 {
    private final h20 startupDispatcher;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.services.core.configuration.AdsSdkInitializer$create$2", f = "AdsSdkInitializer.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.services.core.configuration.AdsSdkInitializer$create$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, r10 r10Var) {
            super(2, r10Var);
            this.$context = context;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass2(this.$context, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            ((OrientationRepository) ServiceProvider.INSTANCE.getRegistry().getService("", g12.b(OrientationRepository.class))).invoke();
            try {
                CronetProviderInstaller.a(this.$context).getClass();
            } catch (Throwable unused) {
            }
            return j03.a;
        }
    }

    public /* synthetic */ AdsSdkInitializer(h20 h20Var, int i, d50 d50Var) {
        this((i & 1) != 0 ? c70.a() : h20Var);
    }

    /* renamed from: create, reason: collision with other method in class */
    public void m66create(Context context) {
        context.getClass();
        ClientProperties.setApplicationContext(context.getApplicationContext());
        if (context instanceof Application) {
            ClientProperties.setApplication((Application) context);
        } else if (context.getApplicationContext() instanceof Application) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ClientProperties.setApplication((Application) applicationContext);
        }
        SdkProperties.setAppInitializationTimeSinceEpoch(System.currentTimeMillis());
        try {
            l32.a aVar = l32.b;
            l32.b((CurrentActivityDataSource) ServiceProvider.INSTANCE.getRegistry().getService("", g12.b(CurrentActivityDataSource.class)));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            l32.b(n32.a(th));
        }
        bo.d(p20.h(p20.a(this.startupDispatcher), new AdsSdkInitializer$create$$inlined$CoroutineExceptionHandler$1(i20.Ro)), null, null, new AnonymousClass2(context, null), 3, null);
    }

    public List<Class<? extends sy0>> dependencies() {
        return tv.l();
    }

    public AdsSdkInitializer(h20 h20Var) {
        h20Var.getClass();
        this.startupDispatcher = h20Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdsSdkInitializer() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* bridge */ /* synthetic */ Object create(Context context) {
        m66create(context);
        return j03.a;
    }
}
