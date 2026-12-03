package com.unity3d.services.core.network.mapper;

import com.unity3d.services.core.network.model.HttpRequest;
import defpackage.bw;
import defpackage.es2;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class HttpRequestToOkHttpRequestKt {
    private static final String PROTOBUF_MEDIA_TYPE = "application/x-protobuf";

    private static final u22 generateOkHttpBody(Object obj) {
        if (obj instanceof byte[]) {
            u22 u22VarCreate = u22.create(nd1.f("text/plain;charset=utf-8"), (byte[]) obj);
            u22VarCreate.getClass();
            return u22VarCreate;
        }
        if (obj instanceof String) {
            u22 u22VarCreate2 = u22.create(nd1.f("text/plain;charset=utf-8"), (String) obj);
            u22VarCreate2.getClass();
            return u22VarCreate2;
        }
        u22 u22VarCreate3 = u22.create(nd1.f("text/plain;charset=utf-8"), "");
        u22VarCreate3.getClass();
        return u22VarCreate3;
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

    private static final u22 generateOkHttpProtobufBody(Object obj, String str) {
        if (obj instanceof byte[]) {
            u22 u22VarCreate = u22.create(nd1.f(str), (byte[]) obj);
            u22VarCreate.getClass();
            return u22VarCreate;
        }
        if (obj instanceof String) {
            u22 u22VarCreate2 = u22.create(nd1.f(str), (String) obj);
            u22VarCreate2.getClass();
            return u22VarCreate2;
        }
        u22 u22VarCreate3 = u22.create(nd1.f(str), "");
        u22VarCreate3.getClass();
        return u22VarCreate3;
    }

    public static /* synthetic */ u22 generateOkHttpProtobufBody$default(Object obj, String str, int i, Object obj2) {
        if ((i & 2) != 0) {
            str = "application/x-protobuf";
        }
        return generateOkHttpProtobufBody(obj, str);
    }

    public static final t22 toOkHttpProtoRequest(HttpRequest httpRequest) {
        u22 u22VarGenerateOkHttpProtobufBody;
        httpRequest.getClass();
        a aVarP = new a().p(es2.x0(es2.b1(httpRequest.getBaseURL(), '/') + '/' + es2.b1(httpRequest.getPath(), '/'), "/"));
        String string = httpRequest.getMethod().toString();
        Object body = httpRequest.getBody();
        if (body != null) {
            String contentType = httpRequest.getContentType();
            if (contentType == null) {
                contentType = "application/x-protobuf";
            }
            u22VarGenerateOkHttpProtobufBody = generateOkHttpProtobufBody(body, contentType);
        } else {
            u22VarGenerateOkHttpProtobufBody = null;
        }
        t22 t22VarB = aVarP.h(string, u22VarGenerateOkHttpProtobufBody).g(generateOkHttpHeaders(httpRequest)).b();
        t22VarB.getClass();
        return t22VarB;
    }

    public static final t22 toOkHttpRequest(HttpRequest httpRequest) {
        httpRequest.getClass();
        a aVarP = new a().p(es2.x0(es2.b1(httpRequest.getBaseURL(), '/') + '/' + es2.b1(httpRequest.getPath(), '/'), "/"));
        String string = httpRequest.getMethod().toString();
        Object body = httpRequest.getBody();
        t22 t22VarB = aVarP.h(string, body != null ? generateOkHttpBody(body) : null).g(generateOkHttpHeaders(httpRequest)).b();
        t22VarB.getClass();
        return t22VarB;
    }
}
