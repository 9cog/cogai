package androidx.datastore.preferences.protobuf;

import com.google.android.libraries.barhopper.RecognitionOptions;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class s1 {

    /* renamed from: a  reason: collision with root package name */
    private static final b f3976a;

    /* loaded from: classes.dex */
    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static void h(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) {
            if (m(b11) || (((b10 << 28) + (b11 + 112)) >> 30) != 0 || m(b12) || m(b13)) {
                throw b0.c();
            }
            int r9 = ((b10 & 7) << 18) | (r(b11) << 12) | (r(b12) << 6) | r(b13);
            cArr[i10] = l(r9);
            cArr[i10 + 1] = q(r9);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void i(byte b10, char[] cArr, int i10) {
            cArr[i10] = (char) b10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void j(byte b10, byte b11, byte b12, char[] cArr, int i10) {
            if (m(b11) || ((b10 == -32 && b11 < -96) || ((b10 == -19 && b11 >= -96) || m(b12)))) {
                throw b0.c();
            }
            cArr[i10] = (char) (((b10 & 15) << 12) | (r(b11) << 6) | r(b12));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void k(byte b10, byte b11, char[] cArr, int i10) {
            if (b10 < -62 || m(b11)) {
                throw b0.c();
            }
            cArr[i10] = (char) (((b10 & 31) << 6) | r(b11));
        }

        private static char l(int i10) {
            return (char) ((i10 >>> 10) + 55232);
        }

        private static boolean m(byte b10) {
            return b10 > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean n(byte b10) {
            return b10 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean o(byte b10) {
            return b10 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean p(byte b10) {
            return b10 < -32;
        }

        private static char q(int i10) {
            return (char) ((i10 & 1023) + 56320);
        }

        private static int r(byte b10) {
            return b10 & 63;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class b {
        b() {
        }

        abstract String a(byte[] bArr, int i10, int i11);

        abstract int b(CharSequence charSequence, byte[] bArr, int i10, int i11);

        final boolean c(byte[] bArr, int i10, int i11) {
            return d(0, bArr, i10, i11) == 0;
        }

        abstract int d(int i10, byte[] bArr, int i11, int i12);
    }

    /* loaded from: classes.dex */
    static final class c extends b {
        c() {
        }

        private static int e(byte[] bArr, int i10, int i11) {
            while (i10 < i11 && bArr[i10] >= 0) {
                i10++;
            }
            if (i10 >= i11) {
                return 0;
            }
            return f(bArr, i10, i11);
        }

        private static int f(byte[] bArr, int i10, int i11) {
            while (i10 < i11) {
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 < 0) {
                    if (b10 < -32) {
                        if (i12 >= i11) {
                            return b10;
                        }
                        if (b10 >= -62) {
                            i10 = i12 + 1;
                            if (bArr[i12] > -65) {
                            }
                        }
                        return -1;
                    } else if (b10 >= -16) {
                        if (i12 >= i11 - 2) {
                            return s1.l(bArr, i12, i11);
                        }
                        int i13 = i12 + 1;
                        byte b11 = bArr[i12];
                        if (b11 <= -65 && (((b10 << 28) + (b11 + 112)) >> 30) == 0) {
                            int i14 = i13 + 1;
                            if (bArr[i13] <= -65) {
                                i12 = i14 + 1;
                                if (bArr[i14] > -65) {
                                }
                            }
                        }
                        return -1;
                    } else if (i12 >= i11 - 1) {
                        return s1.l(bArr, i12, i11);
                    } else {
                        int i15 = i12 + 1;
                        byte b12 = bArr[i12];
                        if (b12 <= -65 && ((b10 != -32 || b12 >= -96) && (b10 != -19 || b12 < -96))) {
                            i10 = i15 + 1;
                            if (bArr[i15] > -65) {
                            }
                        }
                        return -1;
                    }
                }
                i10 = i12;
            }
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.s1.b
        String a(byte[] bArr, int i10, int i11) {
            if ((i10 | i11 | ((bArr.length - i10) - i11)) >= 0) {
                int i12 = i10 + i11;
                char[] cArr = new char[i11];
                int i13 = 0;
                while (i10 < i12) {
                    byte b10 = bArr[i10];
                    if (!a.n(b10)) {
                        break;
                    }
                    i10++;
                    a.i(b10, cArr, i13);
                    i13++;
                }
                int i14 = i13;
                while (i10 < i12) {
                    int i15 = i10 + 1;
                    byte b11 = bArr[i10];
                    if (a.n(b11)) {
                        int i16 = i14 + 1;
                        a.i(b11, cArr, i14);
                        while (i15 < i12) {
                            byte b12 = bArr[i15];
                            if (!a.n(b12)) {
                                break;
                            }
                            i15++;
                            a.i(b12, cArr, i16);
                            i16++;
                        }
                        i10 = i15;
                        i14 = i16;
                    } else if (a.p(b11)) {
                        if (i15 >= i12) {
                            throw b0.c();
                        }
                        a.k(b11, bArr[i15], cArr, i14);
                        i10 = i15 + 1;
                        i14++;
                    } else if (a.o(b11)) {
                        if (i15 >= i12 - 1) {
                            throw b0.c();
                        }
                        int i17 = i15 + 1;
                        a.j(b11, bArr[i15], bArr[i17], cArr, i14);
                        i10 = i17 + 1;
                        i14++;
                    } else if (i15 >= i12 - 2) {
                        throw b0.c();
                    } else {
                        int i18 = i15 + 1;
                        byte b13 = bArr[i15];
                        int i19 = i18 + 1;
                        a.h(b11, b13, bArr[i18], bArr[i19], cArr, i14);
                        i10 = i19 + 1;
                        i14 = i14 + 1 + 1;
                    }
                }
                return new String(cArr, 0, i14);
            }
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
            return r10 + r0;
         */
        @Override // androidx.datastore.preferences.protobuf.s1.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int b(CharSequence charSequence, byte[] bArr, int i10, int i11) {
            int i12;
            int i13;
            int i14;
            char charAt;
            int length = charSequence.length();
            int i15 = i11 + i10;
            int i16 = 0;
            while (i16 < length && (i14 = i16 + i10) < i15 && (charAt = charSequence.charAt(i16)) < 128) {
                bArr[i14] = (byte) charAt;
                i16++;
            }
            int i17 = i10 + i16;
            while (i16 < length) {
                char charAt2 = charSequence.charAt(i16);
                if (charAt2 >= 128 || i17 >= i15) {
                    if (charAt2 < 2048 && i17 <= i15 - 2) {
                        int i18 = i17 + 1;
                        bArr[i17] = (byte) ((charAt2 >>> 6) | 960);
                        i17 = i18 + 1;
                        bArr[i18] = (byte) ((charAt2 & '?') | RecognitionOptions.ITF);
                    } else if ((charAt2 >= 55296 && 57343 >= charAt2) || i17 > i15 - 3) {
                        if (i17 > i15 - 4) {
                            if (55296 > charAt2 || charAt2 > 57343 || ((i13 = i16 + 1) != charSequence.length() && Character.isSurrogatePair(charAt2, charSequence.charAt(i13)))) {
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + i17);
                            }
                            throw new d(i16, length);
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
                        throw new d(i16 - 1, length);
                    } else {
                        int i23 = i17 + 1;
                        bArr[i17] = (byte) ((charAt2 >>> '\f') | 480);
                        int i24 = i23 + 1;
                        bArr[i23] = (byte) (((charAt2 >>> 6) & 63) | RecognitionOptions.ITF);
                        i12 = i24 + 1;
                        bArr[i24] = (byte) ((charAt2 & '?') | RecognitionOptions.ITF);
                    }
                    i16++;
                } else {
                    i12 = i17 + 1;
                    bArr[i17] = (byte) charAt2;
                }
                i17 = i12;
                i16++;
            }
            return i17;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
            if (r8[r9] > (-65)) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
            if (r8[r9] > (-65)) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x007f, code lost:
            if (r8[r9] > (-65)) goto L51;
         */
        @Override // androidx.datastore.preferences.protobuf.s1.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int d(int i10, byte[] bArr, int i11, int i12) {
            int i13;
            if (i10 != 0) {
                if (i11 >= i12) {
                    return i10;
                }
                byte b10 = (byte) i10;
                if (b10 < -32) {
                    if (b10 >= -62) {
                        i13 = i11 + 1;
                    }
                    return -1;
                } else if (b10 < -16) {
                    byte b11 = (byte) (~(i10 >> 8));
                    if (b11 == 0) {
                        int i14 = i11 + 1;
                        byte b12 = bArr[i11];
                        if (i14 >= i12) {
                            return s1.j(b10, b12);
                        }
                        i11 = i14;
                        b11 = b12;
                    }
                    if (b11 <= -65 && ((b10 != -32 || b11 >= -96) && (b10 != -19 || b11 < -96))) {
                        i13 = i11 + 1;
                    }
                    return -1;
                } else {
                    byte b13 = (byte) (~(i10 >> 8));
                    byte b14 = 0;
                    if (b13 == 0) {
                        int i15 = i11 + 1;
                        b13 = bArr[i11];
                        if (i15 >= i12) {
                            return s1.j(b10, b13);
                        }
                        i11 = i15;
                    } else {
                        b14 = (byte) (i10 >> 16);
                    }
                    if (b14 == 0) {
                        int i16 = i11 + 1;
                        b14 = bArr[i11];
                        if (i16 >= i12) {
                            return s1.k(b10, b13, b14);
                        }
                        i11 = i16;
                    }
                    if (b13 <= -65 && (((b10 << 28) + (b13 + 112)) >> 30) == 0 && b14 <= -65) {
                        i13 = i11 + 1;
                    }
                    return -1;
                }
                i11 = i13;
            }
            return e(bArr, i11, i12);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d extends IllegalArgumentException {
        d(int i10, int i11) {
            super("Unpaired surrogate at index " + i10 + " of " + i11);
        }
    }

    /* loaded from: classes.dex */
    static final class e extends b {
        e() {
        }

        static boolean e() {
            return r1.C() && r1.D();
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x008e, code lost:
            return -1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static int f(byte[] bArr, long j10, int i10) {
            long j11;
            int g10 = g(bArr, j10, i10);
            int i11 = i10 - g10;
            long j12 = j10 + g10;
            while (true) {
                byte b10 = 0;
                while (true) {
                    if (i11 <= 0) {
                        break;
                    }
                    long j13 = j12 + 1;
                    b10 = r1.s(bArr, j12);
                    if (b10 < 0) {
                        j12 = j13;
                        break;
                    }
                    i11--;
                    j12 = j13;
                }
                if (i11 == 0) {
                    return 0;
                }
                int i12 = i11 - 1;
                if (b10 >= -32) {
                    if (b10 >= -16) {
                        if (i12 >= 3) {
                            i11 = i12 - 3;
                            long j14 = j12 + 1;
                            byte s9 = r1.s(bArr, j12);
                            if (s9 > -65 || (((b10 << 28) + (s9 + 112)) >> 30) != 0) {
                                break;
                            }
                            long j15 = j14 + 1;
                            if (r1.s(bArr, j14) > -65) {
                                break;
                            }
                            j11 = 1 + j15;
                            if (r1.s(bArr, j15) > -65) {
                                break;
                            }
                        } else {
                            return h(bArr, b10, j12, i12);
                        }
                    } else if (i12 >= 2) {
                        i11 = i12 - 2;
                        long j16 = j12 + 1;
                        byte s10 = r1.s(bArr, j12);
                        if (s10 > -65 || ((b10 == -32 && s10 < -96) || (b10 == -19 && s10 >= -96))) {
                            break;
                        }
                        j11 = 1 + j16;
                        if (r1.s(bArr, j16) > -65) {
                            break;
                        }
                    } else {
                        return h(bArr, b10, j12, i12);
                    }
                } else if (i12 != 0) {
                    i11 = i12 - 1;
                    if (b10 < -62) {
                        break;
                    }
                    j11 = 1 + j12;
                    if (r1.s(bArr, j12) > -65) {
                        break;
                    }
                } else {
                    return b10;
                }
                j12 = j11;
            }
        }

        private static int g(byte[] bArr, long j10, int i10) {
            int i11 = 0;
            if (i10 < 16) {
                return 0;
            }
            while (i11 < i10) {
                long j11 = 1 + j10;
                if (r1.s(bArr, j10) < 0) {
                    return i11;
                }
                i11++;
                j10 = j11;
            }
            return i10;
        }

        private static int h(byte[] bArr, int i10, long j10, int i11) {
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        return s1.k(i10, r1.s(bArr, j10), r1.s(bArr, j10 + 1));
                    }
                    throw new AssertionError();
                }
                return s1.j(i10, r1.s(bArr, j10));
            }
            return s1.i(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.s1.b
        String a(byte[] bArr, int i10, int i11) {
            if ((i10 | i11 | ((bArr.length - i10) - i11)) >= 0) {
                int i12 = i10 + i11;
                char[] cArr = new char[i11];
                int i13 = 0;
                while (i10 < i12) {
                    byte s9 = r1.s(bArr, i10);
                    if (!a.n(s9)) {
                        break;
                    }
                    i10++;
                    a.i(s9, cArr, i13);
                    i13++;
                }
                int i14 = i13;
                while (i10 < i12) {
                    int i15 = i10 + 1;
                    byte s10 = r1.s(bArr, i10);
                    if (a.n(s10)) {
                        int i16 = i14 + 1;
                        a.i(s10, cArr, i14);
                        while (i15 < i12) {
                            byte s11 = r1.s(bArr, i15);
                            if (!a.n(s11)) {
                                break;
                            }
                            i15++;
                            a.i(s11, cArr, i16);
                            i16++;
                        }
                        i10 = i15;
                        i14 = i16;
                    } else if (a.p(s10)) {
                        if (i15 >= i12) {
                            throw b0.c();
                        }
                        a.k(s10, r1.s(bArr, i15), cArr, i14);
                        i10 = i15 + 1;
                        i14++;
                    } else if (a.o(s10)) {
                        if (i15 >= i12 - 1) {
                            throw b0.c();
                        }
                        int i17 = i15 + 1;
                        a.j(s10, r1.s(bArr, i15), r1.s(bArr, i17), cArr, i14);
                        i10 = i17 + 1;
                        i14++;
                    } else if (i15 >= i12 - 2) {
                        throw b0.c();
                    } else {
                        int i18 = i15 + 1;
                        int i19 = i18 + 1;
                        a.h(s10, r1.s(bArr, i15), r1.s(bArr, i18), r1.s(bArr, i19), cArr, i14);
                        i10 = i19 + 1;
                        i14 = i14 + 1 + 1;
                    }
                }
                return new String(cArr, 0, i14);
            }
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
        }

        @Override // androidx.datastore.preferences.protobuf.s1.b
        int b(CharSequence charSequence, byte[] bArr, int i10, int i11) {
            char c10;
            long j10;
            long j11;
            long j12;
            int i12;
            char charAt;
            long j13 = i10;
            long j14 = i11 + j13;
            int length = charSequence.length();
            if (length > i11 || bArr.length - i11 < i10) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + (i10 + i11));
            }
            int i13 = 0;
            while (true) {
                c10 = 128;
                j10 = 1;
                if (i13 >= length || (charAt = charSequence.charAt(i13)) >= 128) {
                    break;
                }
                r1.H(bArr, j13, (byte) charAt);
                i13++;
                j13 = 1 + j13;
            }
            if (i13 == length) {
                return (int) j13;
            }
            while (i13 < length) {
                char charAt2 = charSequence.charAt(i13);
                if (charAt2 >= c10 || j13 >= j14) {
                    if (charAt2 < 2048 && j13 <= j14 - 2) {
                        long j15 = j13 + j10;
                        r1.H(bArr, j13, (byte) ((charAt2 >>> 6) | 960));
                        r1.H(bArr, j15, (byte) ((charAt2 & '?') | RecognitionOptions.ITF));
                        j11 = j15 + j10;
                        j12 = j10;
                    } else if ((charAt2 >= 55296 && 57343 >= charAt2) || j13 > j14 - 3) {
                        if (j13 > j14 - 4) {
                            if (55296 > charAt2 || charAt2 > 57343 || ((i12 = i13 + 1) != length && Character.isSurrogatePair(charAt2, charSequence.charAt(i12)))) {
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + j13);
                            }
                            throw new d(i13, length);
                        }
                        int i14 = i13 + 1;
                        if (i14 != length) {
                            char charAt3 = charSequence.charAt(i14);
                            if (Character.isSurrogatePair(charAt2, charAt3)) {
                                int codePoint = Character.toCodePoint(charAt2, charAt3);
                                long j16 = j13 + 1;
                                r1.H(bArr, j13, (byte) ((codePoint >>> 18) | 240));
                                long j17 = j16 + 1;
                                r1.H(bArr, j16, (byte) (((codePoint >>> 12) & 63) | RecognitionOptions.ITF));
                                long j18 = j17 + 1;
                                r1.H(bArr, j17, (byte) (((codePoint >>> 6) & 63) | RecognitionOptions.ITF));
                                j12 = 1;
                                j11 = j18 + 1;
                                r1.H(bArr, j18, (byte) ((codePoint & 63) | RecognitionOptions.ITF));
                                i13 = i14;
                            } else {
                                i13 = i14;
                            }
                        }
                        throw new d(i13 - 1, length);
                    } else {
                        long j19 = j13 + j10;
                        r1.H(bArr, j13, (byte) ((charAt2 >>> '\f') | 480));
                        long j20 = j19 + j10;
                        r1.H(bArr, j19, (byte) (((charAt2 >>> 6) & 63) | RecognitionOptions.ITF));
                        r1.H(bArr, j20, (byte) ((charAt2 & '?') | RecognitionOptions.ITF));
                        j11 = j20 + 1;
                        j12 = 1;
                    }
                    i13++;
                    c10 = 128;
                    long j21 = j12;
                    j13 = j11;
                    j10 = j21;
                } else {
                    long j22 = j13 + j10;
                    r1.H(bArr, j13, (byte) charAt2);
                    j12 = j10;
                    j11 = j22;
                }
                i13++;
                c10 = 128;
                long j212 = j12;
                j13 = j11;
                j10 = j212;
            }
            return (int) j13;
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0059, code lost:
            if (androidx.datastore.preferences.protobuf.r1.s(r13, r2) > (-65)) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
            if (androidx.datastore.preferences.protobuf.r1.s(r13, r2) > (-65)) goto L56;
         */
        @Override // androidx.datastore.preferences.protobuf.s1.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int d(int i10, byte[] bArr, int i11, int i12) {
            long j10;
            byte b10 = 0;
            if ((i11 | i12 | (bArr.length - i12)) >= 0) {
                long j11 = i11;
                long j12 = i12;
                if (i10 != 0) {
                    if (j11 >= j12) {
                        return i10;
                    }
                    byte b11 = (byte) i10;
                    if (b11 < -32) {
                        if (b11 >= -62) {
                            long j13 = 1 + j11;
                            if (r1.s(bArr, j11) <= -65) {
                                j11 = j13;
                            }
                        }
                        return -1;
                    }
                    if (b11 < -16) {
                        byte b12 = (byte) (~(i10 >> 8));
                        if (b12 == 0) {
                            long j14 = j11 + 1;
                            b12 = r1.s(bArr, j11);
                            if (j14 >= j12) {
                                return s1.j(b11, b12);
                            }
                            j11 = j14;
                        }
                        if (b12 <= -65 && ((b11 != -32 || b12 >= -96) && (b11 != -19 || b12 < -96))) {
                            j10 = j11 + 1;
                        }
                        return -1;
                    }
                    byte b13 = (byte) (~(i10 >> 8));
                    if (b13 == 0) {
                        long j15 = j11 + 1;
                        b13 = r1.s(bArr, j11);
                        if (j15 >= j12) {
                            return s1.j(b11, b13);
                        }
                        j11 = j15;
                    } else {
                        b10 = (byte) (i10 >> 16);
                    }
                    if (b10 == 0) {
                        long j16 = j11 + 1;
                        b10 = r1.s(bArr, j11);
                        if (j16 >= j12) {
                            return s1.k(b11, b13, b10);
                        }
                        j11 = j16;
                    }
                    if (b13 <= -65 && (((b11 << 28) + (b13 + 112)) >> 30) == 0 && b10 <= -65) {
                        j10 = j11 + 1;
                    }
                    return -1;
                    j11 = j10;
                }
                return f(bArr, j11, (int) (j12 - j11));
            }
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
        }
    }

    static {
        f3976a = (!e.e() || androidx.datastore.preferences.protobuf.d.c()) ? new c() : new e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String e(byte[] bArr, int i10, int i11) {
        return f3976a.a(bArr, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int f(CharSequence charSequence, byte[] bArr, int i10, int i11) {
        return f3976a.b(charSequence, bArr, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int g(CharSequence charSequence) {
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length && charSequence.charAt(i10) < 128) {
            i10++;
        }
        int i11 = length;
        while (true) {
            if (i10 < length) {
                char charAt = charSequence.charAt(i10);
                if (charAt >= 2048) {
                    i11 += h(charSequence, i10);
                    break;
                }
                i11 += (127 - charAt) >>> 31;
                i10++;
            } else {
                break;
            }
        }
        if (i11 >= length) {
            return i11;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i11 + 4294967296L));
    }

    private static int h(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        int i11 = 0;
        while (i10 < length) {
            char charAt = charSequence.charAt(i10);
            if (charAt < 2048) {
                i11 += (127 - charAt) >>> 31;
            } else {
                i11 += 2;
                if (55296 <= charAt && charAt <= 57343) {
                    if (Character.codePointAt(charSequence, i10) < 65536) {
                        throw new d(i10, length);
                    }
                    i10++;
                }
            }
            i10++;
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(int i10) {
        if (i10 > -12) {
            return -1;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int j(int i10, int i11) {
        if (i10 > -12 || i11 > -65) {
            return -1;
        }
        return i10 ^ (i11 << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(int i10, int i11, int i12) {
        if (i10 > -12 || i11 > -65 || i12 > -65) {
            return -1;
        }
        return (i10 ^ (i11 << 8)) ^ (i12 << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int l(byte[] bArr, int i10, int i11) {
        byte b10 = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 == 2) {
                    return k(b10, bArr[i10], bArr[i10 + 1]);
                }
                throw new AssertionError();
            }
            return j(b10, bArr[i10]);
        }
        return i(b10);
    }

    public static boolean m(byte[] bArr) {
        return f3976a.c(bArr, 0, bArr.length);
    }

    public static boolean n(byte[] bArr, int i10, int i11) {
        return f3976a.c(bArr, i10, i11);
    }
}
