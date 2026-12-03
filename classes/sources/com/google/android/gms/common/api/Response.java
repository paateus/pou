package com.google.android.gms.common.api;

import com.google.android.gms.common.api.Result;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class Response<T extends Result> {
    public Result a;

    public Response(Result result) {
        this.a = result;
    }

    public Result c() {
        return this.a;
    }

    public void e(Result result) {
        this.a = result;
    }

    public Response() {
    }
}
