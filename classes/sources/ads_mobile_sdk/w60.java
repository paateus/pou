package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetProvider;
import org.chromium.net.impl.HttpEngineNativeProvider;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w60 extends lt2 implements bn0 {
    public CronetProvider a;
    public AtomicReference b;
    public int c;
    public final /* synthetic */ k70 d;
    public final /* synthetic */ AtomicReference e;
    public final /* synthetic */ Long f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w60(k70 k70Var, AtomicReference atomicReference, Long l, r10 r10Var) {
        super(2, r10Var);
        this.d = k70Var;
        this.e = atomicReference;
        this.f = l;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new w60(this.d, this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object next;
        CronetProvider cronetProvider;
        Object next2;
        AtomicReference atomicReference;
        CronetProvider cronetProvider2;
        Object next3;
        Object objF = xz0.f();
        int i = this.c;
        if (i == 0) {
            n32.b(obj);
            k70 k70Var = this.d;
            List<CronetProvider> allProviders = CronetProvider.getAllProviders(k70Var.d);
            allProviders.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : allProviders) {
                CronetProvider cronetProvider3 = (CronetProvider) obj2;
                if (cronetProvider3.isEnabled() && !vz0.a(cronetProvider3.getName(), CronetProvider.PROVIDER_NAME_FALLBACK)) {
                    arrayList.add(obj2);
                }
            }
            List listX0 = bw.x0(arrayList);
            if (!(listX0 instanceof Collection) || !listX0.isEmpty()) {
                Iterator it = listX0.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (vz0.a(((CronetProvider) it.next()).getName(), "HttpEngine-Native-Provider")) {
                            break;
                        }
                    } else {
                        try {
                            HttpEngineNativeProvider httpEngineNativeProvider = new HttpEngineNativeProvider(k70Var.d);
                            if (httpEngineNativeProvider.isEnabled()) {
                                listX0.add(httpEngineNativeProvider);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
                if (((Boolean) k70Var.r.getValue()).booleanValue()) {
                    yv.H(listX0, s60.a);
                }
                ex0 ex0Var = k70Var.b;
                String str = ex0Var != null ? (String) ex0Var.a("gads:cronet_provider", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, yr.o) : null;
                if (str == null || es2.f0(str)) {
                    Iterator it2 = listX0.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        if (vz0.a(((CronetProvider) next).getName(), "HttpEngine-Native-Provider")) {
                            break;
                        }
                    }
                    cronetProvider = (CronetProvider) next;
                    if (cronetProvider == null) {
                        Iterator it3 = listX0.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it3.next();
                            if (vz0.a(((CronetProvider) next2).getName(), "Google-Play-Services-Cronet-Provider")) {
                                break;
                            }
                        }
                        cronetProvider = (CronetProvider) next2;
                        if (cronetProvider == null) {
                            cronetProvider = (CronetProvider) bw.W(listX0);
                        }
                    }
                } else {
                    Iterator it4 = listX0.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it4.next();
                        if (vz0.a(((CronetProvider) next3).getName(), str)) {
                            break;
                        }
                    }
                    cronetProvider = (CronetProvider) next3;
                }
                if (cronetProvider == null) {
                    t72.a("No native Cronet provider found.");
                    return null;
                }
                CronetEngine.Builder builderCreateBuilder = cronetProvider.createBuilder();
                AtomicReference atomicReference2 = this.e;
                k70 k70Var2 = this.d;
                builderCreateBuilder.getClass();
                Long l = this.f;
                this.a = cronetProvider;
                this.b = atomicReference2;
                this.c = 1;
                obj = k70.a(k70Var2, builderCreateBuilder, l, (r10) this);
                if (obj == objF) {
                    return objF;
                }
                atomicReference = atomicReference2;
                cronetProvider2 = cronetProvider;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            atomicReference = this.b;
            cronetProvider2 = this.a;
            n32.b(obj);
        }
        atomicReference.set(((CronetEngine.Builder) obj).build());
        rr3 rr3Var = hs3.b().a;
        uj2 uj2VarE = rr3Var != null ? rr3Var.e() : null;
        if (uj2VarE != null) {
            uj2VarE.z = cronetProvider2.getName();
        }
        return j03.a;
    }
}
