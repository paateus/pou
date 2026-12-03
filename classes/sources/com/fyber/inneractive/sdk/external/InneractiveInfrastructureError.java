package com.fyber.inneractive.sdk.external;

import com.fyber.inneractive.sdk.flow.k;
import com.fyber.inneractive.sdk.network.t;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class InneractiveInfrastructureError extends InneractiveError {
    public final InneractiveErrorCode a;
    public final k b;
    public final Throwable c;
    public Exception d;
    public final ArrayList e;

    public InneractiveInfrastructureError(InneractiveErrorCode inneractiveErrorCode, k kVar, Throwable th) {
        this.e = new ArrayList();
        this.a = inneractiveErrorCode;
        this.b = kVar;
        this.c = th;
    }

    public void addReportedError(t tVar) {
        this.e.add(tVar);
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveError
    public String description() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        if (this.c != null) {
            sb.append(" : ");
            sb.append(this.c);
        }
        return sb.toString();
    }

    public Throwable getCause() {
        Exception exc = this.d;
        return exc == null ? this.c : exc;
    }

    public InneractiveErrorCode getErrorCode() {
        return this.a;
    }

    public k getFyberMarketplaceAdLoadFailureReason() {
        return this.b;
    }

    public boolean isErrorAlreadyReported(t tVar) {
        return this.e.contains(tVar);
    }

    public void setCause(Exception exc) {
        this.d = exc;
    }

    public InneractiveInfrastructureError(InneractiveErrorCode inneractiveErrorCode, k kVar) {
        this(inneractiveErrorCode, kVar, null);
    }
}
