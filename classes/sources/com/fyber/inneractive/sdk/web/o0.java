package com.fyber.inneractive.sdk.web;

import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import com.google.android.gms.ads.RequestConfiguration;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o0 {
    public static final byte[] b = new byte[0];
    public static final o0 c = new o0();
    public final m0 a = new m0();

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static p0 a(HttpURLConnection httpURLConnection, ByteBuffer byteBuffer) throws IOException {
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        boolean zIsEmpty;
        String str;
        String str2;
        Map<String, List<String>> headerFields;
        String responseMessage;
        httpURLConnection.connect();
        for (int i = 0; i < 20; i++) {
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode < 300 || responseCode >= 400) {
                try {
                    inputStream = httpURLConnection.getInputStream();
                } catch (Throwable unused) {
                    inputStream = null;
                }
                try {
                    byte[] bArrArray = byteBuffer.array();
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int i2 = inputStream.read(bArrArray);
                            if (i2 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArrArray, 0, i2);
                        } catch (Throwable unused2) {
                        }
                    }
                } catch (Throwable unused3) {
                    byteArrayOutputStream = null;
                    com.fyber.inneractive.sdk.util.v.b((Closeable) inputStream);
                    httpURLConnection.disconnect();
                    String contentType = httpURLConnection.getContentType();
                    zIsEmpty = TextUtils.isEmpty(contentType);
                    String strTrim = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    if (zIsEmpty) {
                    }
                    HashMap map = new HashMap();
                    headerFields = httpURLConnection.getHeaderFields();
                    if (headerFields != null) {
                    }
                    responseMessage = httpURLConnection.getResponseMessage();
                    if (TextUtils.isEmpty(responseMessage)) {
                    }
                }
                com.fyber.inneractive.sdk.util.v.b((Closeable) inputStream);
                httpURLConnection.disconnect();
                String contentType2 = httpURLConnection.getContentType();
                zIsEmpty = TextUtils.isEmpty(contentType2);
                String strTrim2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                if (zIsEmpty) {
                    String[] strArrSplit = contentType2.split(";");
                    String strTrim3 = strArrSplit.length > 0 ? strArrSplit[0].trim() : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    if (strArrSplit.length > 1) {
                        strTrim2 = strArrSplit[1].trim();
                    }
                    str = strTrim3;
                    str2 = strTrim2;
                } else {
                    str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    str2 = str;
                }
                HashMap map2 = new HashMap();
                headerFields = httpURLConnection.getHeaderFields();
                if (headerFields != null) {
                    for (String str3 : headerFields.keySet()) {
                        List<String> list = headerFields.get(str3);
                        if (list != null && list.size() > 0) {
                            map2.put(str3, list.get(0));
                        }
                    }
                }
                responseMessage = httpURLConnection.getResponseMessage();
                if (TextUtils.isEmpty(responseMessage)) {
                    return new p0(byteArrayOutputStream == null ? b : byteArrayOutputStream.toByteArray(), map2, str, str2, responseCode, responseMessage);
                }
                return null;
            }
            String headerField = httpURLConnection.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                return null;
            }
            httpURLConnection.disconnect();
            httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
            httpURLConnection.connect();
        }
        return null;
    }

    public static void a(WebResourceRequest webResourceRequest, HttpURLConnection httpURLConnection) {
        if (webResourceRequest.getRequestHeaders() == null || webResourceRequest.getRequestHeaders().size() <= 0) {
            return;
        }
        for (String str : webResourceRequest.getRequestHeaders().keySet()) {
            if (str != null && webResourceRequest.getRequestHeaders().get(str) != null) {
                httpURLConnection.setRequestProperty(str, webResourceRequest.getRequestHeaders().get(str));
            }
        }
    }
}
