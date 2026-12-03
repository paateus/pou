package defpackage;

import java.util.logging.Handler;
import java.util.logging.LogRecord;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class hb extends Handler {
    public static final hb a = new hb();

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        logRecord.getClass();
        gb gbVar = gb.a;
        String loggerName = logRecord.getLoggerName();
        loggerName.getClass();
        int iB = ib.b(logRecord);
        String message = logRecord.getMessage();
        message.getClass();
        gbVar.a(loggerName, iB, message, logRecord.getThrown());
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }
}
