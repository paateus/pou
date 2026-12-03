package com.unity3d.ads.core.domain;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.unity3d.ads.core.extensions.JSONArrayExtensionsKt;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.RequestType;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.dc1;
import defpackage.h20;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.oj;
import defpackage.r10;
import defpackage.r40;
import defpackage.ro;
import defpackage.xz0;
import defpackage.zn;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidExecuteAdViewerRequest implements ExecuteAdViewerRequest {
    private final GetCachedAsset getCachedAsset;
    private final HttpClientProvider httpClientProvider;
    private final h20 ioDispatcher;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RequestType.values().length];
            try {
                iArr[RequestType.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RequestType.HEAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RequestType.POST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest$invoke$2", f = "AndroidExecuteAdViewerRequest.kt", l = {28, 29}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ Object[] $parameters;
        final /* synthetic */ RequestType $type;
        int label;
        final /* synthetic */ AndroidExecuteAdViewerRequest this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Object[] objArr, AndroidExecuteAdViewerRequest androidExecuteAdViewerRequest, RequestType requestType, r10 r10Var) {
            super(2, r10Var);
            this.$parameters = objArr;
            this.this$0 = androidExecuteAdViewerRequest;
            this.$type = requestType;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass2(this.$parameters, this.this$0, this.$type, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objB;
            Object objInvoke;
            WebResourceResponse webResourceResponseInvoke$default;
            InputStream data;
            Object objF = xz0.f();
            int i = this.label;
            byte[] bArrC = null;
            if (i == 0) {
                n32.b(obj);
                Object objN = oj.N(this.$parameters, 1);
                String str = objN instanceof String ? (String) objN : null;
                if (str == null) {
                    str = "";
                }
                if (str.length() <= 0) {
                    kn.a("Failed requirement.");
                    return null;
                }
                try {
                    l32.a aVar = l32.b;
                    Uri uri = Uri.parse(str);
                    uri.getClass();
                    objB = l32.b(uri);
                } catch (Throwable th) {
                    l32.a aVar2 = l32.b;
                    objB = l32.b(n32.a(th));
                }
                if (l32.g(objB)) {
                    objB = null;
                }
                Uri uri2 = (Uri) objB;
                if (uri2 != null) {
                    if (this.$type != RequestType.GET) {
                        uri2 = null;
                    }
                    if (uri2 != null && (webResourceResponseInvoke$default = GetCachedAsset.invoke$default(this.this$0.getCachedAsset, uri2, null, 2, null)) != null && (data = webResourceResponseInvoke$default.getData()) != null) {
                        bArrC = ro.c(data);
                    }
                }
                byte[] bArr = bArrC;
                if (bArr != null) {
                    return new HttpResponse(bArr, 0, null, null, null, null, 0L, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, null);
                }
                HttpClientProvider httpClientProvider = this.this$0.httpClientProvider;
                this.label = 1;
                objInvoke = httpClientProvider.invoke(this);
                if (objInvoke != objF) {
                }
            }
            if (i != 1) {
                if (i == 2) {
                    n32.b(obj);
                    return obj;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            objInvoke = obj;
            HttpRequest httpRequestCreateRequest = this.this$0.createRequest(this.$type, this.$parameters);
            this.label = 2;
            Object objExecute$default = HttpClient.DefaultImpls.execute$default((HttpClient) objInvoke, httpRequestCreateRequest, false, this, 2, null);
            return objExecute$default == objF ? objF : objExecute$default;
        }
    }

    public AndroidExecuteAdViewerRequest(h20 h20Var, HttpClientProvider httpClientProvider, GetCachedAsset getCachedAsset) {
        h20Var.getClass();
        httpClientProvider.getClass();
        getCachedAsset.getClass();
        this.ioDispatcher = h20Var;
        this.httpClientProvider = httpClientProvider;
        this.getCachedAsset = getCachedAsset;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HttpRequest createRequest(RequestType requestType, Object[] objArr) {
        Map<String, List<String>> mapI;
        Map<String, List<String>> mapI2;
        String str = (String) oj.N(objArr, 1);
        if (str == null || str.length() == 0) {
            kn.a("Failed requirement.");
            return null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[requestType.ordinal()];
        if (i == 1 || i == 2) {
            JSONArray jSONArray = (JSONArray) oj.N(objArr, 2);
            Integer num = (Integer) oj.N(objArr, 3);
            Integer num2 = (Integer) oj.N(objArr, 4);
            if (jSONArray == null || (mapI = JSONArrayExtensionsKt.getHeadersMap(jSONArray)) == null) {
                mapI = dc1.i();
            }
            return new HttpRequest(str, null, requestType, null, mapI, null, null, null, null, null, num != null ? num.intValue() : 30000, num2 != null ? num2.intValue() : 30000, 0, 0, false, null, null, 0, 259050, null);
        }
        if (i != 3) {
            iq3.a();
            return null;
        }
        String str2 = (String) oj.N(objArr, 2);
        JSONArray jSONArray2 = (JSONArray) oj.N(objArr, 3);
        Integer num3 = (Integer) oj.N(objArr, 4);
        Integer num4 = (Integer) oj.N(objArr, 5);
        if (jSONArray2 == null || (mapI2 = JSONArrayExtensionsKt.getHeadersMap(jSONArray2)) == null) {
            mapI2 = dc1.i();
        }
        return new HttpRequest(str, null, requestType, str2, mapI2, null, null, null, null, null, num3 != null ? num3.intValue() : 30000, num4 != null ? num4.intValue() : 30000, 0, 0, false, null, null, 0, 259042, null);
    }

    @Override // com.unity3d.ads.core.domain.ExecuteAdViewerRequest
    public Object invoke(RequestType requestType, Object[] objArr, r10 r10Var) {
        return zn.g(this.ioDispatcher, new AnonymousClass2(objArr, this, requestType, null), r10Var);
    }
}
