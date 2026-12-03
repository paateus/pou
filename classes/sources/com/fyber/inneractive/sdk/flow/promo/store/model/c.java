package com.fyber.inneractive.sdk.flow.promo.store.model;

import com.fyber.inneractive.sdk.model.vast.v;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c {
    public final String b;
    public final String d;
    public final String e;
    public final String f;
    public final d g;
    public final String h;
    public final ArrayList a = new ArrayList();
    public String c = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    public int i = 0;

    public c(v vVar) {
        this.b = vVar.b;
        this.f = vVar.i;
        this.g = vVar.h;
        this.d = vVar.d;
        this.e = vVar.e;
        this.h = vVar.c;
    }
}
