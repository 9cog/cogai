package com.google.android.gms.internal.play_billing;

import com.google.android.libraries.barhopper.RecognitionOptions;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e5 {

    /* renamed from: a  reason: collision with root package name */
    private static final a5 f6794a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f6795b = 0;

    static {
        if (y4.C() && y4.D()) {
            int i10 = q0.f6898a;
        }
        f6794a = new b5();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ int a(byte[] bArr, int i10, int i11) {
        int i12 = i11 - i10;
        byte b10 = bArr[i10 - 1];
        if (i12 == 0) {
            if (b10 <= -12) {
                return b10;
            }
            return -1;
        } else if (i12 == 1) {
            byte b11 = bArr[i10];
            if (b10 > -12 || b11 > -65) {
                return -1;
            }
            return (b11 << 8) ^ b10;
        } else if (i12 == 2) {
            byte b12 = bArr[i10];
            byte b13 = bArr[i10 + 1];
            if (b10 > -12 || b12 > -65 || b13 > -65) {
                return -1;
            }
            return (b13 << 16) ^ ((b12 << 8) ^ b10);
        } else {
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0101, code lost:
        return r10 + r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(String str, byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        char charAt;
        int length = str.length();
        int i15 = 0;
        while (true) {
            i12 = i10 + i11;
            if (i15 >= length || (i14 = i15 + i10) >= i12 || (charAt = str.charAt(i15)) >= 128) {
                break;
            }
            bArr[i14] = (byte) charAt;
            i15++;
        }
        int i16 = i10 + i15;
        while (i15 < length) {
            char charAt2 = str.charAt(i15);
            if (charAt2 < 128 && i16 < i12) {
                bArr[i16] = (byte) charAt2;
                i16++;
            } else if (charAt2 < 2048 && i16 <= i12 - 2) {
                int i17 = i16 + 1;
                bArr[i16] = (byte) ((charAt2 >>> 6) | 960);
                bArr[i17] = (byte) ((charAt2 & '?') | RecognitionOptions.ITF);
                i16 = i17 + 1;
            } else if ((charAt2 >= 55296 && charAt2 <= 57343) || i16 > i12 - 3) {
                if (i16 > i12 - 4) {
                    if (charAt2 < 55296 || charAt2 > 57343 || ((i13 = i15 + 1) != str.length() && Character.isSurrogatePair(charAt2, str.charAt(i13)))) {
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + i16);
                    }
                    throw new d5(i15, length);
                }
                int i18 = i15 + 1;
                if (i18 != str.length()) {
                    char charAt3 = str.charAt(i18);
                    if (Character.isSurrogatePair(charAt2, charAt3)) {
                        int i19 = i16 + 1;
                        int i20 = i19 + 1;
                        int i21 = i20 + 1;
                        int codePoint = Character.toCodePoint(charAt2, charAt3);
                        bArr[i16] = (byte) ((codePoint >>> 18) | 240);
                        bArr[i19] = (byte) (((codePoint >>> 12) & 63) | RecognitionOptions.ITF);
                        bArr[i20] = (byte) (((codePoint >>> 6) & 63) | RecognitionOptions.ITF);
                        i16 = i21 + 1;
                        bArr[i21] = (byte) ((codePoint & 63) | RecognitionOptions.ITF);
                        i15 = i18;
                    } else {
                        i15 = i18;
                    }
                }
                throw new d5(i15 - 1, length);
            } else {
                int i22 = i16 + 1;
                int i23 = i22 + 1;
                bArr[i16] = (byte) ((charAt2 >>> '\f') | 480);
                bArr[i22] = (byte) (((charAt2 >>> 6) & 63) | RecognitionOptions.ITF);
                bArr[i23] = (byte) ((charAt2 & '?') | RecognitionOptions.ITF);
                i16 = i23 + 1;
            }
            i15++;
        }
        return i16;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(String str) {
        int length = str.length();
        int i10 = 0;
        int i11 = 0;
        while (i11 < length && str.charAt(i11) < 128) {
            i11++;
        }
        int i12 = length;
        while (true) {
            if (i11 >= length) {
                break;
            }
            char charAt = str.charAt(i11);
            if (charAt < 2048) {
                i12 += (127 - charAt) >>> 31;
                i11++;
            } else {
                int length2 = str.length();
                while (i11 < length2) {
                    char charAt2 = str.charAt(i11);
                    if (charAt2 < 2048) {
                        i10 += (127 - charAt2) >>> 31;
                    } else {
                        i10 += 2;
                        if (charAt2 >= 55296 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i11) < 65536) {
                                throw new d5(i11, length2);
                            }
                            i11++;
                        }
                    }
                    i11++;
                }
                i12 += i10;
            }
        }
        if (i12 >= length) {
            return i12;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i12 + 4294967296L));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(byte[] bArr) {
        return f6794a.b(bArr, 0, bArr.length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean e(byte[] bArr, int i10, int i11) {
        return f6794a.b(bArr, i10, i11);
    }
}
