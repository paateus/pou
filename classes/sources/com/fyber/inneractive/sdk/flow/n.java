package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class n implements IAConfigManager.OnConfigurationReadyAndValidListener {
    public final /* synthetic */ InneractiveAdRequest a;
    public final /* synthetic */ o b;

    public n(o oVar, InneractiveAdRequest inneractiveAdRequest) {
        this.b = oVar;
        this.a = inneractiveAdRequest;
    }

    @Override // com.fyber.inneractive.sdk.config.IAConfigManager.OnConfigurationReadyAndValidListener
    public final void onConfigurationReadyAndValid(IAConfigManager iAConfigManager, boolean z, Exception exc) {
        IAConfigManager.removeListener(this);
        o oVar = this.b;
        InneractiveAdRequest inneractiveAdRequest = this.a;
        oVar.getClass();
        if (IAConfigManager.c()) {
            IAConfigManager.e();
            oVar.a(inneractiveAdRequest, oVar.c(), new InneractiveInfrastructureError(InneractiveErrorCode.IAB_TCF_PURPOSE_1_DISABLED, k.PURPOSE_1_DISABLED));
            o oVar2 = this.b;
            oVar2.getClass();
            IAlog.a("%sIAB TCF purpose 1 disabled, dropping request", IAlog.a(oVar2));
            return;
        }
        if (z) {
            this.b.c(this.a);
            return;
        }
        InneractiveInfrastructureError inneractiveInfrastructureError = new InneractiveInfrastructureError(exc instanceof com.fyber.inneractive.sdk.network.b ? InneractiveErrorCode.CONNECTION_ERROR : InneractiveErrorCode.SDK_NOT_INITIALIZED_OR_CONFIG_ERROR, k.NO_APP_CONFIG_AVAILABLE, exc);
        o oVar3 = this.b;
        oVar3.a(this.a, oVar3.c(), inneractiveInfrastructureError);
    }
}
