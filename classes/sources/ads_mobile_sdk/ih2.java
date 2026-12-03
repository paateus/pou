package ads_mobile_sdk;

import defpackage.d94;
import defpackage.ib4;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ih2 implements ib4 {
    public final d94 a;
    public final ts3 b;
    public final long c;

    public ih2(d94 d94Var, ts3 ts3Var, long j) {
        this.a = d94Var;
        this.b = ts3Var;
        this.c = j;
    }

    @Override // defpackage.ib4
    public final boolean a(iv2 iv2Var) {
        if (iv2Var == null || iv2Var.equals(iv2.x())) {
            this.b.b(lq0.EVENT_ID_ORCAS_VALIDATOR_UPDATE_METADATA_NOT_FOUND);
            return true;
        }
        short sW = (short) iv2Var.z().y().w();
        int iX = iv2Var.z().y().x();
        byte[] bArrB = defpackage.ft3.b();
        bArrB.getClass();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(6);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putShort(sW);
        byteBufferAllocate.putInt(iX);
        byte[] bArrArray = byteBufferAllocate.array();
        bArrArray.getClass();
        if (!Arrays.equals(bArrArray, bArrB)) {
            this.b.b(lq0.EVENT_ID_ORCAS_VALIDATOR_UPDATE_VM_VERSION_MISMATCH);
            return true;
        }
        long jW = iv2Var.z().w();
        this.a.getClass();
        boolean z = jW - System.currentTimeMillis() <= this.c;
        if (z) {
            this.b.b(lq0.EVENT_ID_ORCAS_VALIDATOR_UPDATE_PROGRAM_ALMOST_EXPIRED);
        }
        return z;
    }

    @Override // defpackage.ib4
    public final boolean b(iv2 iv2Var) {
        if (iv2Var == null || iv2Var.equals(iv2.x())) {
            this.b.b(lq0.EVENT_ID_ORCAS_VALIDATOR_INIT_METADATA_NOT_FOUND);
            return false;
        }
        short sW = (short) iv2Var.z().y().w();
        int iX = iv2Var.z().y().x();
        byte[] bArrB = defpackage.ft3.b();
        bArrB.getClass();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(6);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putShort(sW);
        byteBufferAllocate.putInt(iX);
        byte[] bArrArray = byteBufferAllocate.array();
        bArrArray.getClass();
        if (Arrays.equals(bArrArray, bArrB)) {
            return true;
        }
        this.b.b(lq0.EVENT_ID_ORCAS_VALIDATOR_INIT_VM_VERSION_MISMATCH);
        return false;
    }
}
