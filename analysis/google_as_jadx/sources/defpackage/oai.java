package defpackage;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: oai  reason: default package */
/* loaded from: classes.dex */
public final class oai {
    public String a;
    public String b;
    public int c = -1;

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c0, code lost:
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InetAddress b(String str, int i) {
        int i2;
        byte[] bArr = new byte[16];
        int i3 = 0;
        int i4 = 1;
        int i5 = -1;
        int i6 = -1;
        int i7 = 0;
        while (true) {
            if (i4 < i) {
                if (i7 == 16) {
                    return null;
                }
                int i8 = i4 + 2;
                if (i8 <= i && str.regionMatches(i4, "::", i3, 2)) {
                    if (i5 != -1) {
                        return null;
                    }
                    i7 += 2;
                    if (i8 == i) {
                        i5 = i7;
                        break;
                    }
                    i5 = i7;
                    i6 = i8;
                    i4 = i6;
                    int i9 = 0;
                    while (i4 < i) {
                    }
                    i2 = i4 - i6;
                    if (i2 == 0) {
                        break;
                    }
                    break;
                }
                if (i7 != 0) {
                    if (str.regionMatches(i4, ":", i3, 1)) {
                        i4++;
                    } else {
                        if (str.regionMatches(i4, ".", i3, 1)) {
                            int i10 = i7 - 2;
                            int i11 = i10;
                            loop2: while (true) {
                                if (i6 < i) {
                                    if (i11 == 16) {
                                        break;
                                    }
                                    if (i11 != i10) {
                                        if (str.charAt(i6) != '.') {
                                            break;
                                        }
                                        i6++;
                                    }
                                    int i12 = i3;
                                    int i13 = i6;
                                    while (i13 < i) {
                                        char charAt = str.charAt(i13);
                                        if (charAt < '0' || charAt > '9') {
                                            break;
                                        }
                                        if (i12 == 0) {
                                            if (i6 != i13) {
                                                break loop2;
                                            }
                                            i12 = 0;
                                        }
                                        i12 = ((i12 * 10) + charAt) - 48;
                                        if (i12 > 255) {
                                            break loop2;
                                        }
                                        i13++;
                                    }
                                    if (i13 - i6 == 0) {
                                        break;
                                    }
                                    bArr[i11] = (byte) i12;
                                    i11++;
                                    i6 = i13;
                                    i3 = 0;
                                } else if (i11 == i7 + 2) {
                                    i7 += 2;
                                }
                            }
                        }
                        return null;
                    }
                }
                i6 = i4;
                i4 = i6;
                int i92 = 0;
                while (i4 < i) {
                    int a = oaj.a(str.charAt(i4));
                    if (a == -1) {
                        break;
                    }
                    i4++;
                    i92 = (i92 << 4) + a;
                }
                i2 = i4 - i6;
                if (i2 == 0 || i2 > 4) {
                    break;
                }
                int i14 = i7 + 1;
                bArr[i7] = (byte) ((i92 >>> 8) & 255);
                i7 += 2;
                bArr[i14] = (byte) (i92 & 255);
                i3 = 0;
            } else {
                break;
            }
        }
        if (i7 != 16) {
            if (i5 == -1) {
                return null;
            }
            int i15 = i7 - i5;
            System.arraycopy(bArr, i5, bArr, 16 - i15, i15);
            Arrays.fill(bArr, i5, (16 - i7) + i5, (byte) 0);
        }
        try {
            return InetAddress.getByAddress(bArr);
        } catch (UnknownHostException unused) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int a() {
        int i = this.c;
        if (i != -1) {
            return i;
        }
        return oaj.b(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("://");
        if (this.b.indexOf(58) != -1) {
            sb.append('[');
            sb.append(this.b);
            sb.append(']');
        } else {
            sb.append(this.b);
        }
        int a = a();
        if (a != oaj.b(this.a)) {
            sb.append(':');
            sb.append(a);
        }
        return sb.toString();
    }
}
