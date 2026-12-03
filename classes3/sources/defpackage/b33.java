package defpackage;

import org.chromium.net.UrlRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class b33 extends UrlRequest.StatusListener {
    public final UrlRequest.StatusListener a;

    public b33(UrlRequest.StatusListener statusListener) {
        this.a = statusListener;
    }

    @Override // org.chromium.net.UrlRequest.StatusListener
    public void onStatus(int i) {
        this.a.onStatus(i);
    }
}
