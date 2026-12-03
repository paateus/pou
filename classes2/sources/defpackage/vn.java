package defpackage;

import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class vn {
    public static final ns a = new ns(-1, null, null, 0);
    public static final int b = eu2.e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);
    public static final int c = eu2.e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS, 0, 0, 12, null);
    public static final ot2 d = new ot2("BUFFERED");
    public static final ot2 e = new ot2("SHOULD_BUFFER");
    public static final ot2 f = new ot2("S_RESUMING_BY_RCV");
    public static final ot2 g = new ot2("RESUMING_BY_EB");
    public static final ot2 h = new ot2("POISONED");
    public static final ot2 i = new ot2("DONE_RCV");
    public static final ot2 j = new ot2("INTERRUPTED_SEND");
    public static final ot2 k = new ot2("INTERRUPTED_RCV");
    public static final ot2 l = new ot2("CHANNEL_CLOSED");
    public static final ot2 m = new ot2("SUSPEND");
    public static final ot2 n = new ot2("SUSPEND_NO_WAITER");
    public static final ot2 o = new ot2("FAILED");
    public static final ot2 p = new ot2("NO_RECEIVE_RESULT");
    public static final ot2 q = new ot2("CLOSE_HANDLER_CLOSED");
    public static final ot2 r = new ot2("CLOSE_HANDLER_INVOKED");
    public static final ot2 s = new ot2("NO_CLOSE_CAUSE");

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class a extends nn0 implements bn0 {
        public static final a b = new a();

        public a() {
            super(2, vn.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        public final ns f(long j, ns nsVar) {
            return vn.x(j, nsVar);
        }

        @Override // defpackage.bn0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return f(((Number) obj).longValue(), (ns) obj2);
        }
    }

    public static final long A(int i2) {
        if (i2 == 0) {
            return 0L;
        }
        if (i2 != Integer.MAX_VALUE) {
            return i2;
        }
        return Long.MAX_VALUE;
    }

    public static final boolean B(xp xpVar, Object obj, cn0 cn0Var) {
        Object objQ = xpVar.q(obj, null, cn0Var);
        if (objQ == null) {
            return false;
        }
        xpVar.x(objQ);
        return true;
    }

    public static /* synthetic */ boolean C(xp xpVar, Object obj, cn0 cn0Var, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            cn0Var = null;
        }
        return B(xpVar, obj, cn0Var);
    }

    public static final long v(long j2, boolean z) {
        return (z ? 4611686018427387904L : 0L) + j2;
    }

    public static final long w(long j2, int i2) {
        return (i2 << 60) + j2;
    }

    public static final ns x(long j2, ns nsVar) {
        return new ns(j2, nsVar, nsVar.y(), 0);
    }

    public static final o61 y() {
        return a.b;
    }

    public static final ot2 z() {
        return l;
    }
}
