package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* compiled from: PG */
/* renamed from: ltm  reason: default package */
/* loaded from: classes.dex */
final class ltm extends lsu {
    private long a;
    private long b;
    private int c = 0;

    public ltm(int i) {
        long j = i;
        this.a = j;
        this.b = j;
    }

    private static long k(long j) {
        long j2 = (j ^ (j >>> 33)) * (-49064778989728563L);
        long j3 = (j2 ^ (j2 >>> 33)) * (-4265267296055464877L);
        return j3 ^ (j3 >>> 33);
    }

    private static long l(long j) {
        return Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
    }

    private static long m(long j) {
        return Long.rotateLeft(j * 5545529020109919103L, 33) * (-8663945395140668459L);
    }

    @Override // defpackage.lsu
    protected final lsz d() {
        long j = this.a;
        long j2 = this.c;
        long j3 = j ^ j2;
        long j4 = j2 ^ this.b;
        long j5 = j3 + j4;
        this.a = j5;
        long j6 = j4 + j5;
        this.b = j6;
        long k = k(j5);
        this.a = k;
        long k2 = k(j6);
        long j7 = k + k2;
        this.a = j7;
        this.b = k2 + j7;
        byte[] array = ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.a).putLong(this.b).array();
        int i = lsz.b;
        return new lsw(array);
    }

    @Override // defpackage.lsu
    protected final void e(ByteBuffer byteBuffer) {
        long j = byteBuffer.getLong();
        long j2 = byteBuffer.getLong();
        long l = l(j) ^ this.a;
        this.a = l;
        long rotateLeft = Long.rotateLeft(l, 27);
        long j3 = this.b;
        this.a = ((rotateLeft + j3) * 5) + 1390208809;
        long m = m(j2) ^ j3;
        this.b = m;
        this.b = ((Long.rotateLeft(m, 31) + this.a) * 5) + 944331445;
        this.c += 16;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.lsu
    protected final void j(ByteBuffer byteBuffer) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long W;
        this.c += byteBuffer.remaining();
        long j7 = 0;
        switch (byteBuffer.remaining()) {
            case 1:
                j = 0;
                W = j ^ mgb.W(byteBuffer.get(0));
                break;
            case 2:
                j2 = 0;
                j = j2 ^ (mgb.W(byteBuffer.get(1)) << 8);
                W = j ^ mgb.W(byteBuffer.get(0));
                break;
            case 3:
                j3 = 0;
                j2 = j3 ^ (mgb.W(byteBuffer.get(2)) << 16);
                j = j2 ^ (mgb.W(byteBuffer.get(1)) << 8);
                W = j ^ mgb.W(byteBuffer.get(0));
                break;
            case 4:
                j4 = 0;
                j3 = j4 ^ (mgb.W(byteBuffer.get(3)) << 24);
                j2 = j3 ^ (mgb.W(byteBuffer.get(2)) << 16);
                j = j2 ^ (mgb.W(byteBuffer.get(1)) << 8);
                W = j ^ mgb.W(byteBuffer.get(0));
                break;
            case Barcode.PRODUCT /* 5 */:
                j5 = 0;
                j4 = j5 ^ (mgb.W(byteBuffer.get(4)) << 32);
                j3 = j4 ^ (mgb.W(byteBuffer.get(3)) << 24);
                j2 = j3 ^ (mgb.W(byteBuffer.get(2)) << 16);
                j = j2 ^ (mgb.W(byteBuffer.get(1)) << 8);
                W = j ^ mgb.W(byteBuffer.get(0));
                break;
            case Barcode.SMS /* 6 */:
                j6 = 0;
                j5 = (mgb.W(byteBuffer.get(5)) << 40) ^ j6;
                j4 = j5 ^ (mgb.W(byteBuffer.get(4)) << 32);
                j3 = j4 ^ (mgb.W(byteBuffer.get(3)) << 24);
                j2 = j3 ^ (mgb.W(byteBuffer.get(2)) << 16);
                j = j2 ^ (mgb.W(byteBuffer.get(1)) << 8);
                W = j ^ mgb.W(byteBuffer.get(0));
                break;
            case Barcode.TEXT /* 7 */:
                j6 = mgb.W(byteBuffer.get(6)) << 48;
                j5 = (mgb.W(byteBuffer.get(5)) << 40) ^ j6;
                j4 = j5 ^ (mgb.W(byteBuffer.get(4)) << 32);
                j3 = j4 ^ (mgb.W(byteBuffer.get(3)) << 24);
                j2 = j3 ^ (mgb.W(byteBuffer.get(2)) << 16);
                j = j2 ^ (mgb.W(byteBuffer.get(1)) << 8);
                W = j ^ mgb.W(byteBuffer.get(0));
                break;
            case 8:
                W = byteBuffer.getLong();
                break;
            case Barcode.WIFI /* 9 */:
                j7 ^= mgb.W(byteBuffer.get(8));
                W = byteBuffer.getLong();
                break;
            case Barcode.GEO /* 10 */:
                j7 ^= mgb.W(byteBuffer.get(9)) << 8;
                j7 ^= mgb.W(byteBuffer.get(8));
                W = byteBuffer.getLong();
                break;
            case Barcode.CALENDAR_EVENT /* 11 */:
                j7 ^= mgb.W(byteBuffer.get(10)) << 16;
                j7 ^= mgb.W(byteBuffer.get(9)) << 8;
                j7 ^= mgb.W(byteBuffer.get(8));
                W = byteBuffer.getLong();
                break;
            case Barcode.DRIVER_LICENSE /* 12 */:
                j7 ^= mgb.W(byteBuffer.get(11)) << 24;
                j7 ^= mgb.W(byteBuffer.get(10)) << 16;
                j7 ^= mgb.W(byteBuffer.get(9)) << 8;
                j7 ^= mgb.W(byteBuffer.get(8));
                W = byteBuffer.getLong();
                break;
            case Barcode.BOARDING_PASS /* 13 */:
                j7 ^= mgb.W(byteBuffer.get(12)) << 32;
                j7 ^= mgb.W(byteBuffer.get(11)) << 24;
                j7 ^= mgb.W(byteBuffer.get(10)) << 16;
                j7 ^= mgb.W(byteBuffer.get(9)) << 8;
                j7 ^= mgb.W(byteBuffer.get(8));
                W = byteBuffer.getLong();
                break;
            case 14:
                j7 ^= mgb.W(byteBuffer.get(13)) << 40;
                j7 ^= mgb.W(byteBuffer.get(12)) << 32;
                j7 ^= mgb.W(byteBuffer.get(11)) << 24;
                j7 ^= mgb.W(byteBuffer.get(10)) << 16;
                j7 ^= mgb.W(byteBuffer.get(9)) << 8;
                j7 ^= mgb.W(byteBuffer.get(8));
                W = byteBuffer.getLong();
                break;
            case 15:
                j7 = mgb.W(byteBuffer.get(14)) << 48;
                j7 ^= mgb.W(byteBuffer.get(13)) << 40;
                j7 ^= mgb.W(byteBuffer.get(12)) << 32;
                j7 ^= mgb.W(byteBuffer.get(11)) << 24;
                j7 ^= mgb.W(byteBuffer.get(10)) << 16;
                j7 ^= mgb.W(byteBuffer.get(9)) << 8;
                j7 ^= mgb.W(byteBuffer.get(8));
                W = byteBuffer.getLong();
                break;
            default:
                throw new AssertionError("Should never get here.");
        }
        this.a = l(W) ^ this.a;
        this.b ^= m(j7);
    }
}
