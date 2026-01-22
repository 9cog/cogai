package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* loaded from: classes.dex */
final class s6 extends r6 {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        if (r13[r14] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0047, code lost:
        if (r13[r14] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0083, code lost:
        if (r13[r14] <= (-65)) goto L11;
     */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.r6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(int i10, byte[] bArr, int i11, int i12) {
        byte b10;
        int i13;
        int j10;
        int i14;
        int i15;
        if (i10 != 0) {
            if (i11 >= i12) {
                return i10;
            }
            byte b11 = (byte) i10;
            if (b11 < -32) {
                if (b11 >= -62) {
                    i13 = i11 + 1;
                }
                return -1;
            } else if (b11 < -16) {
                byte b12 = (byte) (~(i10 >> 8));
                if (b12 == 0) {
                    int i16 = i11 + 1;
                    byte b13 = bArr[i11];
                    if (i16 >= i12) {
                        i15 = u6.i(b11, b13);
                        return i15;
                    }
                    i11 = i16;
                    b12 = b13;
                }
                if (b12 <= -65 && ((b11 != -32 || b12 >= -96) && (b11 != -19 || b12 < -96))) {
                    i13 = i11 + 1;
                }
                return -1;
            } else {
                byte b14 = (byte) (~(i10 >> 8));
                if (b14 == 0) {
                    int i17 = i11 + 1;
                    b14 = bArr[i11];
                    if (i17 >= i12) {
                        i14 = u6.i(b11, b14);
                        return i14;
                    }
                    i11 = i17;
                    b10 = 0;
                } else {
                    b10 = i10 >> 16;
                }
                if (b10 == 0) {
                    int i18 = i11 + 1;
                    byte b15 = bArr[i11];
                    if (i18 >= i12) {
                        j10 = u6.j(b11, b14, b15);
                        return j10;
                    }
                    i11 = i18;
                    b10 = b15;
                }
                if (b14 <= -65 && (((b11 << 28) + (b14 + 112)) >> 30) == 0 && b10 <= -65) {
                    i13 = i11 + 1;
                }
                return -1;
            }
            i11 = i13;
        }
        while (i11 < i12 && bArr[i11] >= 0) {
            i11++;
        }
        if (i11 >= i12) {
            return 0;
        }
        while (i11 < i12) {
            int i19 = i11 + 1;
            byte b16 = bArr[i11];
            if (b16 < 0) {
                if (b16 < -32) {
                    if (i19 >= i12) {
                        return b16;
                    }
                    if (b16 >= -62) {
                        i11 = i19 + 1;
                        if (bArr[i19] > -65) {
                        }
                    }
                    return -1;
                } else if (b16 >= -16) {
                    if (i19 >= i12 - 2) {
                        return u6.c(bArr, i19, i12);
                    }
                    int i20 = i19 + 1;
                    byte b17 = bArr[i19];
                    if (b17 <= -65 && (((b16 << 28) + (b17 + 112)) >> 30) == 0) {
                        int i21 = i20 + 1;
                        if (bArr[i20] <= -65) {
                            i11 = i21 + 1;
                            if (bArr[i21] > -65) {
                            }
                        }
                    }
                    return -1;
                } else if (i19 >= i12 - 1) {
                    return u6.c(bArr, i19, i12);
                } else {
                    int i22 = i19 + 1;
                    byte b18 = bArr[i19];
                    if (b18 <= -65 && ((b16 != -32 || b18 >= -96) && (b16 != -19 || b18 < -96))) {
                        i11 = i22 + 1;
                        if (bArr[i22] > -65) {
                        }
                    }
                    return -1;
                }
            }
            i11 = i19;
        }
        return 0;
    }
}
