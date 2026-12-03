package defpackage;

import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class z1 extends fn1 {
    public int U;

    public z1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, int i) {
        super(app, zp2Var, g33Var, j60Var, true, app.b2(t1.g(i)), false);
        this.U = i;
    }

    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        int i = this.U;
        if (i == 0) {
            arrayList.add(new w1(this, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT));
            arrayList.add(new w1(this, 200));
            arrayList.add(new w1(this, 300));
            arrayList.add(new w1(this, 400));
            arrayList.add(new w1(this, 5000));
            arrayList.add(new w1(this, 800));
            return arrayList;
        }
        if (i == 1000) {
            arrayList.add(new w1(this, 100));
            arrayList.add(new w1(this, 160));
            arrayList.add(new w1(this, 170));
            arrayList.add(new w1(this, 180));
            arrayList.add(new w1(this, Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE));
            arrayList.add(new w1(this, 120));
            arrayList.add(new w1(this, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE));
            arrayList.add(new w1(this, 190));
            arrayList.add(new w1(this, 140));
            arrayList.add(new w1(this, 145));
            arrayList.add(new w1(this, 175));
            arrayList.add(new w1(this, 150));
            arrayList.add(new w1(this, Sdk.SDKError.Reason.INVALID_CTA_URL_VALUE));
            return arrayList;
        }
        if (i != 5000) {
            return arrayList;
        }
        arrayList.add(new w1(this, 520));
        arrayList.add(new w1(this, 680));
        arrayList.add(new w1(this, 670));
        arrayList.add(new w1(this, 730));
        arrayList.add(new w1(this, 770));
        arrayList.add(new w1(this, 530));
        arrayList.add(new w1(this, 590));
        arrayList.add(new w1(this, Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE));
        arrayList.add(new w1(this, 690));
        arrayList.add(new w1(this, 650));
        arrayList.add(new w1(this, Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE));
        arrayList.add(new w1(this, 720));
        arrayList.add(new w1(this, 710));
        arrayList.add(new w1(this, 550));
        arrayList.add(new w1(this, 570));
        arrayList.add(new w1(this, 760));
        arrayList.add(new w1(this, UnityAdsConstants.AdOperations.GET_TOKEN_TIMEOUT_MS));
        arrayList.add(new w1(this, 540));
        arrayList.add(new w1(this, 640));
        arrayList.add(new w1(this, 740));
        arrayList.add(new w1(this, 630));
        arrayList.add(new w1(this, 660));
        arrayList.add(new w1(this, 620));
        arrayList.add(new w1(this, 780));
        arrayList.add(new w1(this, 580));
        arrayList.add(new w1(this, 610));
        arrayList.add(new w1(this, 510));
        arrayList.add(new w1(this, 560));
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
