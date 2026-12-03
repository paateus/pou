package com.samsungapps.plasma;

import android.os.Handler;
import android.os.Message;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import org.apache.http.HttpResponse;
import org.apache.http.ParseException;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.util.EntityUtils;

/* loaded from: /content/classes3.dex */
final class f extends Thread {
    static final int a = 200;
    static final int b = 61185;
    static final int c = 61186;
    static final int d = 61187;
    private static final String k = "Content-Type";
    private static final String l = "text/xml";
    private static final int m = 30000;
    private static final int n = 30000;
    private static final int o = 60000;
    private static final int p = 60000;
    private Handler h;
    private int e = -1;
    private String f = null;
    private String g = null;
    private boolean i = false;
    private int j = 0;

    public f(Handler handler) {
        this.h = handler;
    }

    public int a() {
        return this.e;
    }

    public String b() {
        return this.f;
    }

    public String c() {
        return this.g;
    }

    public boolean d() {
        return this.i;
    }

    public int e() {
        return this.j;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws ParseException, InterruptedException, IOException {
        int statusCode;
        if (this.f == null || this.g == null) {
            return;
        }
        int i = this.j;
        if (i > 0) {
            try {
                Thread.sleep(i);
            } catch (InterruptedException e) {
                a.a(e);
            }
        }
        int i2 = this.i ? 60000 : 30000;
        int i3 = i2;
        BasicHttpParams basicHttpParams = new BasicHttpParams();
        HttpConnectionParams.setConnectionTimeout(basicHttpParams, i2);
        HttpConnectionParams.setSoTimeout(basicHttpParams, i3);
        DefaultHttpClient defaultHttpClient = new DefaultHttpClient(basicHttpParams);
        HttpPost httpPost = new HttpPost(this.f);
        httpPost.setHeader(k, l);
        if (d.g) {
            httpPost.setHeader("Host", d.i);
        }
        String string = "";
        try {
            httpPost.setEntity(new StringEntity(this.g, "UTF-8"));
            HttpResponse httpResponseExecute = defaultHttpClient.execute(httpPost);
            statusCode = httpResponseExecute.getStatusLine().getStatusCode();
            string = EntityUtils.toString(httpResponseExecute.getEntity());
        } catch (UnsupportedEncodingException e2) {
            a.a(e2);
            statusCode = d;
        } catch (ClientProtocolException e3) {
            a.a(e3);
            statusCode = c;
        } catch (IOException e4) {
            a.a(e4);
            statusCode = b;
        }
        Handler handler = this.h;
        if (handler != null) {
            handler.sendMessage(Message.obtain(handler, this.e, statusCode, 0, string));
        }
    }

    public void a(int i) {
        this.e = i;
    }

    public void b(int i) {
        this.j = i;
    }

    public void a(String str) {
        this.f = str;
    }

    public void b(String str) {
        this.g = str;
    }

    public void a(boolean z) {
        this.i = z;
    }
}
