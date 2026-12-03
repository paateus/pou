package com.fyber.inneractive.sdk.mraid;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.util.h1;
import com.fyber.inneractive.sdk.web.h0;
import com.fyber.inneractive.sdk.web.w0;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r extends e {
    public r(LinkedHashMap linkedHashMap, h0 h0Var, h1 h1Var) {
        super(linkedHashMap, h0Var, h1Var);
    }

    @Override // com.fyber.inneractive.sdk.mraid.f
    public final void a() {
        String str = (String) this.b.get("uri");
        boolean zIsEmpty = TextUtils.isEmpty(str);
        h0 h0Var = this.c;
        if (zIsEmpty) {
            h0Var.a(k.PLAY_VIDEO, "Video can't be played with null or empty URL");
            return;
        }
        w0 w0Var = ((IAmraidWebViewController) h0Var).g;
        if (w0Var != null) {
            ((com.fyber.inneractive.sdk.web.a0) w0Var).a(str);
        }
    }

    @Override // com.fyber.inneractive.sdk.mraid.e
    public final String c() {
        return (String) this.b.get("uri");
    }
}
