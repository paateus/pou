package ads_mobile_sdk;

import com.google.common.base.Splitter;
import defpackage.ja4;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import org.chromium.net.CronetException;
import org.chromium.net.NetworkException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r60 extends UrlRequest.Callback {
    public final ByteArrayOutputStream a;
    public final WritableByteChannel b;
    public final ByteBuffer c;
    public boolean d;
    public ax e;
    public xp f;
    public final /* synthetic */ k70 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ rr3 i;
    public final /* synthetic */ f81 j;

    public r60(zp zpVar, k70 k70Var, boolean z, rr3 rr3Var, f81 f81Var) {
        this.g = k70Var;
        this.h = z;
        this.i = rr3Var;
        this.j = f81Var;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.a = byteArrayOutputStream;
        this.b = Channels.newChannel(byteArrayOutputStream);
        this.c = ByteBuffer.allocateDirect(32768);
        this.f = zpVar;
    }

    public final void a(ja4 ja4Var) {
        if (!this.d) {
            a();
        }
        xp xpVar = this.f;
        if (xpVar != null && xpVar.isActive()) {
            xpVar.resumeWith(l32.b(ja4Var));
        }
        this.f = null;
    }

    public final void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        if (!this.d) {
            a(new m01("Request was cancelled", kk1.k));
            return;
        }
        ax axVar = this.e;
        if (axVar != null) {
            axVar.A(new CancellationException("Request was cancelled"));
        }
        a();
    }

    public final void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        urlRequest.getClass();
        cronetException.getClass();
        if (this.d) {
            ax axVar = this.e;
            if (axVar != null) {
                axVar.A(cronetException);
            }
            a();
            return;
        }
        if (!(cronetException instanceof NetworkException) || ((NetworkException) cronetException).immediatelyRetryable()) {
            a(new j01(cronetException, kk1.e, null, 4));
            return;
        }
        String message = cronetException.getMessage();
        if (message == null) {
            message = "Non-retryable Cronet network error";
        }
        a(new o01(message, cronetException));
    }

    public final void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) throws IOException {
        urlRequest.getClass();
        urlResponseInfo.getClass();
        byteBuffer.getClass();
        byteBuffer.flip();
        this.b.write(byteBuffer);
        byteBuffer.clear();
        urlRequest.read(byteBuffer);
    }

    public final void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
        urlRequest.getClass();
        urlResponseInfo.getClass();
        g81 g81Var = new g81();
        g81Var.a = urlResponseInfo.getHttpStatusCode();
        g81 g81VarA = g81Var.a(urlResponseInfo.getAllHeaders());
        g81VarA.b = urlResponseInfo.getHttpStatusText();
        g81VarA.f = str;
        a(new q01(g81VarA.a()));
        urlRequest.cancel();
    }

    public final void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        urlRequest.getClass();
        urlResponseInfo.getClass();
        o20 o20Var = this.g.a;
        q60 q60Var = new q60(this.j, urlResponseInfo, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(q60Var, null), 2, (Object) null);
        ex0 ex0Var = this.g.b;
        String str = ex0Var != null ? (String) ex0Var.a("gads:html_body_header", "X-Afma-Is-Html-Response", yr.o) : null;
        if (str != null && str.length() != 0 && this.h) {
            Map allHeaders = urlResponseInfo.getAllHeaders();
            allHeaders.getClass();
            if (!allHeaders.isEmpty()) {
                Iterator it = allHeaders.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (as2.z((String) entry.getKey(), str, true)) {
                        Object value = entry.getValue();
                        value.getClass();
                        if (Boolean.parseBoolean((String) bw.W((List) value))) {
                            rr3 rr3Var = this.i;
                            if (rr3Var != null) {
                                rr3Var.a.b.g = true;
                            }
                            ex0 ex0Var2 = this.g.b;
                            if (ex0Var2 != null && ((Boolean) ex0Var2.a("gads:enable_normalization_before_body", Boolean.FALSE, yr.b)).booleanValue()) {
                                this.d = true;
                                this.e = cx.c((b21) null, 1, (Object) null);
                                g81 g81Var = new g81();
                                g81Var.a = urlResponseInfo.getHttpStatusCode();
                                g81Var.a(urlResponseInfo.getAllHeaders());
                                g81Var.b = urlResponseInfo.getHttpStatusText();
                                g81Var.e = this.e;
                                a(new q01(g81Var.a()));
                            }
                        }
                    }
                }
            }
        }
        urlRequest.read(this.c);
    }

    public final void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        urlRequest.getClass();
        urlResponseInfo.getClass();
        if (this.d) {
            byte[] byteArray = this.a.toByteArray();
            byteArray.getClass();
            p53 p53Var = new p53(byteArray);
            ax axVar = this.e;
            if (axVar != null) {
                axVar.L(p53Var);
            }
            a();
            return;
        }
        g81 g81Var = new g81();
        g81Var.a = urlResponseInfo.getHttpStatusCode();
        g81 g81VarA = g81Var.a(urlResponseInfo.getAllHeaders());
        g81VarA.b = urlResponseInfo.getHttpStatusText();
        byte[] byteArray2 = this.a.toByteArray();
        if (byteArray2 != null) {
            g81VarA.d = new p53(byteArray2);
        }
        a(new q01(g81VarA.a()));
    }

    public final void a() {
        try {
            this.b.close();
        } catch (Throwable th) {
            Splitter splitter = f01.a;
            f01.a(new p60(th));
        }
    }
}
