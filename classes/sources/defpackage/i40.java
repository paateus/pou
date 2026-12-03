package defpackage;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.g;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class i40 {
    public static void a(gt2 gt2Var) {
        int i;
        ArrayList arrayList = new ArrayList();
        Cursor cursorG0 = gt2Var.g0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (true) {
            try {
                i = 0;
                if (!cursorG0.moveToNext()) {
                    break;
                } else {
                    arrayList.add(cursorG0.getString(0));
                }
            } catch (Throwable th) {
                cursorG0.close();
                throw th;
            }
        }
        cursorG0.close();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            if (str.startsWith("room_fts_content_sync_")) {
                gt2Var.y("DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    public static Cursor b(g gVar, jt2 jt2Var, boolean z, CancellationSignal cancellationSignal) {
        Cursor cursorQuery = gVar.query(jt2Var, cancellationSignal);
        if (!z || !(cursorQuery instanceof AbstractWindowedCursor)) {
            return cursorQuery;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorQuery;
        int count = abstractWindowedCursor.getCount();
        return (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count ? y30.a(abstractWindowedCursor) : cursorQuery;
    }

    public static int c(File file) throws Throwable {
        Throwable th;
        ByteBuffer byteBufferAllocate;
        FileChannel channel;
        FileChannel fileChannel = null;
        try {
            byteBufferAllocate = ByteBuffer.allocate(4);
            channel = new FileInputStream(file).getChannel();
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i = byteBufferAllocate.getInt();
            channel.close();
            return i;
        } catch (Throwable th3) {
            th = th3;
            fileChannel = channel;
            if (fileChannel == null) {
                throw th;
            }
            fileChannel.close();
            throw th;
        }
    }
}
