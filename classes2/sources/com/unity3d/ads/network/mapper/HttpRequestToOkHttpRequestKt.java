package com.unity3d.ads.network.mapper;

import com.unity3d.ads.network.model.HttpBody;
import com.unity3d.ads.network.model.HttpRequest;
import defpackage.bw;
import defpackage.es2;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class HttpRequestToOkHttpRequestKt {
    private static final u22 generateOkHttpBody(HttpBody httpBody) {
        if (httpBody instanceof HttpBody.StringBody) {
            return u22.create(nd1.f("text/plain;charset=utf-8"), ((HttpBody.StringBody) httpBody).getContent());
        }
        if (httpBody instanceof HttpBody.ByteArrayBody) {
            return u22.create(nd1.f("text/plain;charset=utf-8"), ((HttpBody.ByteArrayBody) httpBody).getContent());
        }
        if (httpBody instanceof HttpBody.EmptyBody) {
            return null;
        }
        iq3.a();
        return null;
    }

    private static final pu0 generateOkHttpHeaders(HttpRequest httpRequest) {
        a aVar = new a();
        for (Map.Entry<String, List<String>> entry : httpRequest.getHeaders().entrySet()) {
            aVar.a(entry.getKey(), bw.c0(entry.getValue(), ",", null, null, 0, null, null, 62, null));
        }
        pu0 pu0VarD = aVar.d();
        pu0VarD.getClass();
        return pu0VarD;
    }

    public static final t22 toOkHttpRequest(HttpRequest httpRequest) {
        httpRequest.getClass();
        t22 t22VarB = new a().p(es2.x0(es2.b1(httpRequest.getBaseURL(), '/') + '/' + es2.b1(httpRequest.getPath(), '/'), "/")).h(httpRequest.getMethod().toString(), generateOkHttpBody(httpRequest.getBody())).g(generateOkHttpHeaders(httpRequest)).b();
        t22VarB.getClass();
        return t22VarB;
    }
}
