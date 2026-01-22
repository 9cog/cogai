package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.libraries.barhopper.RecognitionOptions;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class u6 {

    /* renamed from: a  reason: collision with root package name */
    private static final r6 f6694a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f6695b = 0;

    static {
        if (p6.C() && p6.D()) {
            int i10 = q1.f6637a;
        }
        f6694a = new s6();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ int c(byte[] bArr, int i10, int i11) {
        int i12 = i11 - i10;
        byte b10 = bArr[i10 - 1];
        if (i12 == 0) {
            if (b10 > -12) {
                return -1;
            }
            return b10;
        } else if (i12 != 1) {
            if (i12 == 2) {
                return j(b10, bArr[i10], bArr[i10 + 1]);
            }
            throw new AssertionError();
        } else {
            return i(b10, bArr[i10]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ff, code lost:
        return r9 + r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(CharSequence charSequence, byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        char charAt;
        int length = charSequence.length();
        int i16 = 0;
        while (true) {
            i12 = i10 + i11;
            if (i16 >= length || (i15 = i16 + i10) >= i12 || (charAt = charSequence.charAt(i16)) >= 128) {
                break;
            }
            bArr[i15] = (byte) charAt;
            i16++;
        }
        int i17 = i10 + i16;
        while (i16 < length) {
            char charAt2 = charSequence.charAt(i16);
            if (charAt2 >= 128 || i17 >= i12) {
                if (charAt2 < 2048 && i17 <= i12 - 2) {
                    int i18 = i17 + 1;
                    bArr[i17] = (byte) ((charAt2 >>> 6) | 960);
                    i17 = i18 + 1;
                    bArr[i18] = (byte) ((charAt2 & '?') | RecognitionOptions.ITF);
                } else if ((charAt2 >= 55296 && charAt2 <= 57343) || i17 > i12 - 3) {
                    if (i17 > i12 - 4) {
                        if (charAt2 < 55296 || charAt2 > 57343 || ((i14 = i16 + 1) != charSequence.length() && Character.isSurrogatePair(charAt2, charSequence.charAt(i14)))) {
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + i17);
                        }
                        throw new t6(i16, length);
                    }
                    int i19 = i16 + 1;
                    if (i19 != charSequence.length()) {
                        char charAt3 = charSequence.charAt(i19);
                        if (Character.isSurrogatePair(charAt2, charAt3)) {
                            int codePoint = Character.toCodePoint(charAt2, charAt3);
                            int i20 = i17 + 1;
                            bArr[i17] = (byte) ((codePoint >>> 18) | 240);
                            int i21 = i20 + 1;
                            bArr[i20] = (byte) (((codePoint >>> 12) & 63) | RecognitionOptions.ITF);
                            int i22 = i21 + 1;
                            bArr[i21] = (byte) (((codePoint >>> 6) & 63) | RecognitionOptions.ITF);
                            i17 = i22 + 1;
                            bArr[i22] = (byte) ((codePoint & 63) | RecognitionOptions.ITF);
                            i16 = i19;
                        } else {
                            i16 = i19;
                        }
                    }
                    throw new t6(i16 - 1, length);
                } else {
                    int i23 = i17 + 1;
                    bArr[i17] = (byte) ((charAt2 >>> '\f') | 480);
                    int i24 = i23 + 1;
                    bArr[i23] = (byte) (((charAt2 >>> 6) & 63) | RecognitionOptions.ITF);
                    i13 = i24 + 1;
                    bArr[i24] = (byte) ((charAt2 & '?') | RecognitionOptions.ITF);
                }
                i16++;
            } else {
                i13 = i17 + 1;
                bArr[i17] = (byte) charAt2;
            }
            i17 = i13;
            i16++;
        }
        return i17;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int e(CharSequence charSequence) {
        int length = charSequence.length();
        int i10 = 0;
        int i11 = 0;
        while (i11 < length && charSequence.charAt(i11) < 128) {
            i11++;
        }
        int i12 = length;
        while (true) {
            if (i11 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i11);
            if (charAt < 2048) {
                i12 += (127 - charAt) >>> 31;
                i11++;
            } else {
                int length2 = charSequence.length();
                while (i11 < length2) {
                    char charAt2 = charSequence.charAt(i11);
                    if (charAt2 < 2048) {
                        i10 += (127 - charAt2) >>> 31;
                    } else {
                        i10 += 2;
                        if (charAt2 >= 55296 && charAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i11) < 65536) {
                                throw new t6(i11, length2);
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
    public static int f(int i10, byte[] bArr, int i11, int i12) {
        return f6694a.a(i10, bArr, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean g(byte[] bArr) {
        return f6694a.b(bArr, 0, bArr.length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean h(byte[] bArr, int i10, int i11) {
        return f6694a.b(bArr, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(int i10, int i11) {
        if (i10 > -12 || i11 > -65) {
            return -1;
        }
        return i10 ^ (i11 << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int j(int i10, int i11, int i12) {
        if (i10 > -12 || i11 > -65 || i12 > -65) {
            return -1;
        }
        return (i10 ^ (i11 << 8)) ^ (i12 << 16);
    }
}
