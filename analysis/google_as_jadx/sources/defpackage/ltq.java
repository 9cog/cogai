package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.math.RoundingMode;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: ltq  reason: default package */
/* loaded from: classes.dex */
final class ltq {
    public final char[] a;
    final int b;
    final int c;
    final int d;
    final int e;
    private final String f;
    private final byte[] g;
    private final boolean[] h;
    private final boolean i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ltq(String str, char[] cArr) {
        this(str, cArr, r1);
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i = 0; i < cArr.length; i++) {
            char c = cArr[i];
            boolean z = true;
            hgz.ac(c < 128, "Non-ASCII character: %s", c);
            if (bArr[c] != -1) {
                z = false;
            }
            hgz.ac(z, "Duplicate character: %s", c);
            bArr[c] = (byte) i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final char a(int i) {
        return this.a[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int b(char c) {
        if (c <= 127) {
            byte b = this.g[c];
            if (b == -1) {
                if (c > ' ' && c != 127) {
                    throw new ltt("Unrecognized character: " + c);
                }
                throw new ltt("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c))));
            }
            return b;
        }
        throw new ltt("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c))));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean c(int i) {
        return this.h[i % this.d];
    }

    public final boolean d(char c) {
        if (c < 128 && this.g[c] != -1) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ltq) {
            ltq ltqVar = (ltq) obj;
            boolean z = ltqVar.i;
            if (Arrays.equals(this.a, ltqVar.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a) + 1237;
    }

    public final String toString() {
        return this.f;
    }

    private ltq(String str, char[] cArr, byte[] bArr) {
        int numberOfLeadingZeros;
        this.f = str;
        hgz.at(cArr);
        this.a = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            if (length > 0) {
                switch (lxm.a[roundingMode.ordinal()]) {
                    case 1:
                        mgb.af(((length + (-1)) & length) == 0);
                    case 2:
                    case 3:
                        numberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(length);
                        break;
                    case 4:
                    case Barcode.PRODUCT /* 5 */:
                        numberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(length - 1);
                        break;
                    case Barcode.SMS /* 6 */:
                    case Barcode.TEXT /* 7 */:
                    case 8:
                        int numberOfLeadingZeros2 = Integer.numberOfLeadingZeros(length);
                        numberOfLeadingZeros = (31 - numberOfLeadingZeros2) + ((((-1257966797) >>> numberOfLeadingZeros2) - length) >>> 31);
                        break;
                    default:
                        throw new AssertionError();
                }
                this.c = numberOfLeadingZeros;
                int numberOfTrailingZeros = Integer.numberOfTrailingZeros(numberOfLeadingZeros);
                int i = 1 << (3 - numberOfTrailingZeros);
                this.d = i;
                this.e = numberOfLeadingZeros >> numberOfTrailingZeros;
                this.b = length - 1;
                this.g = bArr;
                boolean[] zArr = new boolean[i];
                for (int i2 = 0; i2 < this.e; i2++) {
                    zArr[mgb.aj(i2 * 8, this.c, RoundingMode.CEILING)] = true;
                }
                this.h = zArr;
                this.i = false;
                return;
            }
            throw new IllegalArgumentException("x (0) must be > 0");
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e);
        }
    }
}
