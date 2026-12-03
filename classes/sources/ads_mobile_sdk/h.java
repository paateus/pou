package ads_mobile_sdk;

import ads_mobile_sdk.eo;
import java.io.InputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class h<MessageType extends eo> implements defpackage.xd3 {
    private static final er0 a = er0.a();

    private MessageType a(MessageType messagetype) throws np1 {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw b(messagetype).a().a(messagetype);
    }

    private xv3 b(MessageType messagetype) {
        return messagetype instanceof f ? ((f) messagetype).b() : new xv3(messagetype);
    }

    public MessageType c(InputStream inputStream, er0 er0Var) throws np1 {
        my myVarA = my.a(inputStream);
        MessageType messagetype = (MessageType) a(myVarA, er0Var);
        try {
            myVarA.a(0);
            return messagetype;
        } catch (np1 e) {
            throw e.a(messagetype);
        }
    }

    @Override // defpackage.xd3
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public MessageType a(InputStream inputStream, er0 er0Var) {
        return (MessageType) a(c(inputStream, er0Var));
    }

    @Override // defpackage.xd3
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public MessageType b(my myVar, er0 er0Var) {
        return (MessageType) a((eo) a(myVar, er0Var));
    }
}
