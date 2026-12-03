package com.unity3d.ads.core.domain;

import defpackage.nk;
import defpackage.r10;
import defpackage.wv2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface InitializeBoldSDK {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class DefaultImpls {
        public static /* synthetic */ Object invoke$default(InitializeBoldSDK initializeBoldSDK, String str, wv2 wv2Var, r10 r10Var, int i, Object obj) {
            if (obj != null) {
                nk.a("Super calls with default arguments not supported in this target, function: invoke");
                return null;
            }
            if ((i & 2) != 0) {
                wv2Var = null;
            }
            return initializeBoldSDK.invoke(str, wv2Var, r10Var);
        }
    }

    Object invoke(String str, wv2 wv2Var, r10 r10Var);
}
