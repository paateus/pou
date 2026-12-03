package com.google.android.libraries.ads.mobile.sdk.internal.webview;

import ads_mobile_sdk.kj2;
import ads_mobile_sdk.r31;
import ads_mobile_sdk.w21;
import android.net.Uri;
import defpackage.ng1;
import defpackage.o54;
import defpackage.u04;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class PerAdNativeJavscriptEngineJsContext implements u04 {
    public final u04 a;
    public final String b;
    public final ng1 c;
    private final Set<o54> perAdGmsgHandlers;

    public PerAdNativeJavscriptEngineJsContext(u04 u04Var, String str) {
        u04Var.getClass();
        this.a = u04Var;
        this.b = str;
        this.c = tg1.a(false);
        this.perAdGmsgHandlers = new LinkedHashSet();
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c6, code lost:
    
        if (r7.a(r8, r9, (r10) r0) != r1) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.u04
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, o54 o54Var, r10 r10Var) {
        kj2 kj2Var;
        PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext;
        ng1 ng1Var;
        ng1 ng1Var2;
        if (r10Var instanceof kj2) {
            kj2Var = (kj2) r10Var;
            int i = kj2Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                kj2Var.g = i - Integer.MIN_VALUE;
            } else {
                kj2Var = new kj2(this, r10Var);
            }
        }
        Object obj = kj2Var.e;
        Object objF = xz0.f();
        int i2 = kj2Var.g;
        if (i2 == 0) {
            n32.b(obj);
            String strK = o54Var.k();
            if (strK == null || es2.f0(strK)) {
                String str2 = this.b;
                if (str2 == null || es2.f0(str2)) {
                    u04 u04Var = this.a;
                    kj2Var.a = null;
                    kj2Var.b = null;
                    kj2Var.c = null;
                    kj2Var.d = null;
                    kj2Var.g = 3;
                } else {
                    ng1 ng1Var3 = this.c;
                    kj2Var.a = this;
                    kj2Var.b = str;
                    kj2Var.c = o54Var;
                    kj2Var.d = ng1Var3;
                    kj2Var.g = 2;
                    if (ng1Var3.c(null, kj2Var) != objF) {
                        perAdNativeJavscriptEngineJsContext = this;
                        ng1Var = ng1Var3;
                        o54Var.a(perAdNativeJavscriptEngineJsContext.b);
                        perAdNativeJavscriptEngineJsContext.perAdGmsgHandlers.add(o54Var);
                    }
                }
            } else {
                ng1 ng1Var4 = this.c;
                kj2Var.a = this;
                kj2Var.b = str;
                kj2Var.c = o54Var;
                kj2Var.d = ng1Var4;
                kj2Var.g = 1;
                if (ng1Var4.c(null, kj2Var) != objF) {
                    perAdNativeJavscriptEngineJsContext = this;
                    ng1Var2 = ng1Var4;
                    perAdNativeJavscriptEngineJsContext.perAdGmsgHandlers.add(o54Var);
                }
            }
            return objF;
        }
        if (i2 == 1) {
            ng1Var2 = kj2Var.d;
            o54Var = kj2Var.c;
            str = kj2Var.b;
            perAdNativeJavscriptEngineJsContext = kj2Var.a;
            n32.b(obj);
            try {
                perAdNativeJavscriptEngineJsContext.perAdGmsgHandlers.add(o54Var);
            } finally {
            }
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = kj2Var.d;
            o54Var = kj2Var.c;
            str = kj2Var.b;
            perAdNativeJavscriptEngineJsContext = kj2Var.a;
            n32.b(obj);
            try {
                o54Var.a(perAdNativeJavscriptEngineJsContext.b);
                perAdNativeJavscriptEngineJsContext.perAdGmsgHandlers.add(o54Var);
            } finally {
            }
        }
        this = perAdNativeJavscriptEngineJsContext;
        u04 u04Var2 = this.a;
        kj2Var.a = null;
        kj2Var.b = null;
        kj2Var.c = null;
        kj2Var.d = null;
        kj2Var.g = 3;
    }

    @Override // defpackage.u04
    public final Object a(r31 r31Var, String str, r10 r10Var) {
        return this.a.a(r31Var, str, r10Var);
    }

    @Override // defpackage.u04
    public final Object a(r31 r31Var, Uri uri, r10 r10Var) {
        return this.a.a(r31Var, uri, r10Var);
    }

    @Override // defpackage.u04
    public final Object a(String str, ax axVar, w21 w21Var) {
        return this.a.a(str, axVar, w21Var);
    }
}
