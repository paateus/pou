package defpackage;

import android.net.http.UrlRequest;
import java.nio.ByteBuffer;
import java.util.Collection;
import org.chromium.net.CronetException;
import org.chromium.net.ExperimentalUrlRequest;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UrlRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class vc extends ExperimentalUrlRequest {
    public final UrlRequest a;
    public final cb b;
    public final String c;
    public final Collection d;
    public final y23 e;

    public vc(UrlRequest urlRequest, cb cbVar, String str, Collection collection, RequestFinishedInfo.Listener listener) {
        this.a = urlRequest;
        this.b = cbVar;
        this.c = str;
        this.d = collection;
        this.e = listener == null ? null : new y23(listener);
    }

    public static vc a(UrlRequest urlRequest, nc ncVar, cb cbVar, String str, Collection collection, RequestFinishedInfo.Listener listener) {
        vc vcVar = new vc(urlRequest, cbVar, str, collection, listener);
        ncVar.g(vcVar);
        return vcVar;
    }

    public void b(int i, ed edVar, CronetException cronetException) {
        sb.a(this.b, this.c, this.d, this.e, i, edVar, cronetException);
    }

    @Override // org.chromium.net.UrlRequest
    public void cancel() {
        this.a.cancel();
    }

    @Override // org.chromium.net.UrlRequest
    public void followRedirect() {
        this.a.followRedirect();
    }

    @Override // org.chromium.net.UrlRequest
    public void getStatus(UrlRequest.StatusListener statusListener) {
        this.a.getStatus(new oc(statusListener));
    }

    @Override // org.chromium.net.UrlRequest
    public boolean isDone() {
        return this.a.isDone();
    }

    @Override // org.chromium.net.UrlRequest
    public void read(ByteBuffer byteBuffer) {
        this.a.read(byteBuffer);
    }

    @Override // org.chromium.net.UrlRequest
    public void start() {
        this.a.start();
    }
}
