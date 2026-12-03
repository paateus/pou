package com.amazon.device.iap.internal.b.e;

import com.amazon.device.iap.internal.b.e;
import com.amazon.device.iap.internal.model.UserDataBuilder;
import com.amazon.device.iap.internal.model.UserDataResponseBuilder;
import com.amazon.device.iap.model.UserData;
import com.amazon.device.iap.model.UserDataResponse;
import com.amazon.venezia.command.SuccessResult;
import com.google.ads.mediation.vungle.VungleConstants;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c extends b {
    private static final String b = c.class.getSimpleName();

    public c(e eVar) {
        super(eVar, "2.0");
    }

    @Override // com.amazon.device.iap.internal.b.i
    public boolean a(SuccessResult successResult) {
        String str = b;
        com.amazon.device.iap.internal.util.e.a(str, "onResult: result = " + successResult);
        Map data = successResult.getData();
        com.amazon.device.iap.internal.util.e.a(str, "data: " + data);
        String str2 = (String) data.get(VungleConstants.KEY_USER_ID);
        String str3 = (String) data.get("marketplace");
        e eVarB = b();
        if (com.amazon.device.iap.internal.util.d.a(str2) || com.amazon.device.iap.internal.util.d.a(str3)) {
            eVarB.d().a(new UserDataResponseBuilder().setRequestId(eVarB.c()).setRequestStatus(UserDataResponse.RequestStatus.FAILED).build());
            return false;
        }
        UserData userDataBuild = new UserDataBuilder().setUserId(str2).setMarketplace(str3).build();
        UserDataResponse userDataResponseBuild = new UserDataResponseBuilder().setRequestId(eVarB.c()).setRequestStatus(UserDataResponse.RequestStatus.SUCCESSFUL).setUserData(userDataBuild).build();
        eVarB.d().a(VungleConstants.KEY_USER_ID, userDataBuild.getUserId());
        eVarB.d().a(userDataResponseBuild);
        return true;
    }
}
