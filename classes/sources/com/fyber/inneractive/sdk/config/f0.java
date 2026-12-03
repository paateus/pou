package com.fyber.inneractive.sdk.config;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InvalidAppIdException;
import com.fyber.inneractive.sdk.network.i1;
import com.fyber.inneractive.sdk.network.k1;
import com.fyber.inneractive.sdk.util.IAlog;
import java.io.FileNotFoundException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f0 implements com.fyber.inneractive.sdk.network.f0 {
    public final /* synthetic */ IAConfigManager a;

    public f0(IAConfigManager iAConfigManager) {
        this.a = iAConfigManager;
    }

    @Override // com.fyber.inneractive.sdk.network.f0
    public final void a(Object obj, Exception exc, boolean z) {
        int i;
        m0 m0Var = (m0) obj;
        if (m0Var != null) {
            if (z) {
                IAConfigManager iAConfigManager = this.a;
                IAConfigManager iAConfigManager2 = IAConfigManager.Q;
                iAConfigManager.getClass();
                iAConfigManager.e = m0Var.c;
                iAConfigManager.d = m0Var.b;
                iAConfigManager.a = m0Var.d;
                iAConfigManager.b = m0Var.e;
            } else {
                IAConfigManager.R = System.currentTimeMillis();
                IAConfigManager iAConfigManager3 = this.a;
                iAConfigManager3.getClass();
                IAlog.a("Got new remote configuration from server:", new Object[0]);
                iAConfigManager3.e = m0Var.c;
                iAConfigManager3.d = m0Var.b;
                iAConfigManager3.a = m0Var.d;
                iAConfigManager3.b = m0Var.e;
            }
        } else if (exc instanceof com.fyber.inneractive.sdk.network.g) {
            IAConfigManager.R = System.currentTimeMillis();
        }
        if (z) {
            return;
        }
        IAConfigManager iAConfigManager4 = this.a;
        IAConfigManager iAConfigManager5 = IAConfigManager.Q;
        if (iAConfigManager5.e != null) {
            iAConfigManager4.a(true, null);
        } else {
            iAConfigManager4.getClass();
            if ((exc instanceof InvalidAppIdException) || (exc instanceof FileNotFoundException) || (!(exc instanceof k1) ? !TextUtils.isEmpty(iAConfigManager4.c.trim()) : (i = ((k1) exc).a) < 400 || i >= 500)) {
                iAConfigManager4.a(false, new InvalidAppIdException());
            } else if (exc instanceof com.fyber.inneractive.sdk.network.b) {
                iAConfigManager4.a(false, exc);
            } else {
                iAConfigManager4.a(false, new n0());
            }
        }
        if (iAConfigManager5.e != null) {
            IAConfigManager iAConfigManager6 = this.a;
            if (iAConfigManager6.D == null) {
                iAConfigManager6.D = new com.fyber.inneractive.sdk.network.v0(new i0(iAConfigManager6), iAConfigManager6.g, new com.fyber.inneractive.sdk.config.global.m());
            }
            i1 i1Var = iAConfigManager6.D.f;
            if (i1Var == i1.RUNNING || i1Var == i1.QUEUED) {
                return;
            }
            iAConfigManager5.s.a(iAConfigManager6.D);
        }
    }
}
