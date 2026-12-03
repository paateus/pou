package com.fyber.inneractive.sdk.response;

import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class g extends e {
    public long M;
    public com.fyber.inneractive.sdk.model.vast.b N;
    public final ArrayList Q = new ArrayList();
    public final LinkedHashMap O = new LinkedHashMap();
    public final ArrayList P = new ArrayList();
    public final LinkedHashMap R = new LinkedHashMap();

    @Override // com.fyber.inneractive.sdk.response.e
    public InneractiveErrorCode a(InneractiveAdRequest inneractiveAdRequest, r rVar) {
        return com.fyber.inneractive.sdk.flow.vast.j.a(inneractiveAdRequest, this, rVar);
    }

    @Override // com.fyber.inneractive.sdk.response.e
    public InneractiveErrorCode b() {
        return a(null, null);
    }
}
