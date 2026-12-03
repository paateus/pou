package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterStatus;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.AdapterVersionData;
import defpackage.z54;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pf implements z54 {
    public final hf a;
    public final List b;

    public pf(ex0 ex0Var, hf hfVar) {
        ex0Var.getClass();
        hfVar.getClass();
        this.a = hfVar;
        this.b = ex0Var.d0();
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.ADAPTER_VERSIONS;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        of ofVar;
        LinkedHashMap linkedHashMap;
        Object objA;
        AdapterStatus.InitializationState initializationState;
        AdapterStatus adapterStatus;
        if (r10Var instanceof of) {
            ofVar = (of) r10Var;
            int i = ofVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ofVar.e = i - Integer.MIN_VALUE;
            } else {
                ofVar = new of(this, r10Var);
            }
        }
        Object obj = ofVar.c;
        Object objF = xz0.f();
        int i2 = ofVar.e;
        if (i2 == 0) {
            n32.b(obj);
            if (this.b.isEmpty()) {
                return new q01(new nf(dc1.i()));
            }
            linkedHashMap = new LinkedHashMap();
            hf hfVar = this.a;
            ofVar.a = this;
            ofVar.b = linkedHashMap;
            ofVar.e = 1;
            hfVar.getClass();
            objA = hf.a(hfVar, ofVar);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            LinkedHashMap linkedHashMap2 = ofVar.b;
            pf pfVar = ofVar.a;
            n32.b(obj);
            linkedHashMap = linkedHashMap2;
            this = pfVar;
            objA = obj;
        }
        Map map = (Map) objA;
        for (String str : this.b) {
            yd ydVar = (yd) map.get(str);
            if (ydVar == null || (adapterStatus = ydVar.a) == null || (initializationState = adapterStatus.getInitializationState()) == null) {
                initializationState = AdapterStatus.InitializationState.b;
            }
            yd ydVar2 = (yd) map.get(str);
            AdapterVersionData adapterVersionData = ydVar2 != null ? ydVar2.b : null;
            if (initializationState == AdapterStatus.InitializationState.d && adapterVersionData != null) {
                linkedHashMap.put(str, adapterVersionData);
            }
        }
        return new q01(new nf(linkedHashMap));
    }
}
