package com.fyber.inneractive.sdk.flow.promo.controller.webview.handler;

import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import java.util.HashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b {
    public final com.fyber.inneractive.sdk.flow.promo.controller.webview.bridge.a a;

    public b(com.fyber.inneractive.sdk.flow.promo.controller.webview.bridge.a aVar) {
        this.a = aVar;
    }

    public final void a(String str, HashMap map, h1 h1Var) throws NumberFormatException {
        str.getClass();
        switch (str) {
            case "onClick":
                String str2 = (String) map.get("clickAction");
                if (str2 != null && !str2.isEmpty()) {
                    try {
                        this.a.a(Integer.parseInt(str2), h1Var);
                        break;
                    } catch (NumberFormatException e) {
                        IAlog.b("WebviewCommandHandlerBase: handleClick: exception: %s" + e, new Object[0]);
                        break;
                    }
                } else {
                    IAlog.a("WebviewCommandHandlerBase: handleClick: no click action in params for click cmd", new Object[0]);
                    break;
                }
                break;
            case "onError":
                this.a.a(map);
                break;
            case "DOMLoaded":
                this.a.a();
                break;
            default:
                IAlog.f("Sent unknown command: %s", str);
                break;
        }
        this.a.b();
    }
}
