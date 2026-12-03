package com.fyber.inneractive.sdk.web;

import android.widget.Toast;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class t implements Runnable {
    public final /* synthetic */ String a;

    public t(String str) {
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Toast.makeText(com.fyber.inneractive.sdk.util.o.a, this.a, 0).show();
    }
}
