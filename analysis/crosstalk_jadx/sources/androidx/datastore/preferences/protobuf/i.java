package androidx.datastore.preferences.protobuf;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    int f3833a;

    /* renamed from: b  reason: collision with root package name */
    int f3834b;

    /* renamed from: c  reason: collision with root package name */
    int f3835c;

    /* renamed from: d  reason: collision with root package name */
    j f3836d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f3837e;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b extends i {

        /* renamed from: f  reason: collision with root package name */
        private final byte[] f3838f;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f3839g;

        /* renamed from: h  reason: collision with root package name */
        private int f3840h;

        /* renamed from: i  reason: collision with root package name */
        private int f3841i;

        /* renamed from: j  reason: collision with root package name */
        private int f3842j;

        /* renamed from: k  reason: collision with root package name */
        private int f3843k;

        /* renamed from: l  reason: collision with root package name */
        private int f3844l;

        /* renamed from: m  reason: collision with root package name */
        private boolean f3845m;

        /* renamed from: n  reason: collision with root package name */
        private int f3846n;

        private b(byte[] bArr, int i10, int i11, boolean z9) {
            super();
            this.f3846n = Integer.MAX_VALUE;
            this.f3838f = bArr;
            this.f3840h = i11 + i10;
            this.f3842j = i10;
            this.f3843k = i10;
            this.f3839g = z9;
        }

        private void M() {
            int i10 = this.f3840h + this.f3841i;
            this.f3840h = i10;
            int i11 = i10 - this.f3843k;
            int i12 = this.f3846n;
            if (i11 <= i12) {
                this.f3841i = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f3841i = i13;
            this.f3840h = i10 - i13;
        }

        private void P() {
            if (this.f3840h - this.f3842j >= 10) {
                Q();
            } else {
                R();
            }
        }

        private void Q() {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f3838f;
                int i11 = this.f3842j;
                this.f3842j = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw b0.e();
        }

        private void R() {
            for (int i10 = 0; i10 < 10; i10++) {
                if (F() >= 0) {
                    return;
                }
            }
            throw b0.e();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public String A() {
            int J = J();
            if (J > 0) {
                int i10 = this.f3840h;
                int i11 = this.f3842j;
                if (J <= i10 - i11) {
                    String e10 = s1.e(this.f3838f, i11, J);
                    this.f3842j += J;
                    return e10;
                }
            }
            if (J == 0) {
                return "";
            }
            if (J <= 0) {
                throw b0.f();
            }
            throw b0.k();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int B() {
            if (e()) {
                this.f3844l = 0;
                return 0;
            }
            int J = J();
            this.f3844l = J;
            if (t1.a(J) != 0) {
                return this.f3844l;
            }
            throw b0.b();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int C() {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long D() {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean E(int i10) {
            int b10 = t1.b(i10);
            if (b10 == 0) {
                P();
                return true;
            } else if (b10 == 1) {
                O(8);
                return true;
            } else if (b10 == 2) {
                O(J());
                return true;
            } else if (b10 == 3) {
                N();
                a(t1.c(t1.a(i10), 4));
                return true;
            } else if (b10 != 4) {
                if (b10 == 5) {
                    O(4);
                    return true;
                }
                throw b0.d();
            } else {
                return false;
            }
        }

        public byte F() {
            int i10 = this.f3842j;
            if (i10 != this.f3840h) {
                byte[] bArr = this.f3838f;
                this.f3842j = i10 + 1;
                return bArr[i10];
            }
            throw b0.k();
        }

        public byte[] G(int i10) {
            if (i10 > 0) {
                int i11 = this.f3840h;
                int i12 = this.f3842j;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.f3842j = i13;
                    return Arrays.copyOfRange(this.f3838f, i12, i13);
                }
            }
            if (i10 <= 0) {
                if (i10 == 0) {
                    return a0.f3778c;
                }
                throw b0.f();
            }
            throw b0.k();
        }

        public int H() {
            int i10 = this.f3842j;
            if (this.f3840h - i10 >= 4) {
                byte[] bArr = this.f3838f;
                this.f3842j = i10 + 4;
                return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
            }
            throw b0.k();
        }

        public long I() {
            int i10 = this.f3842j;
            if (this.f3840h - i10 >= 8) {
                byte[] bArr = this.f3838f;
                this.f3842j = i10 + 8;
                return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
            }
            throw b0.k();
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
            if (r2[r3] < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int J() {
            int i10;
            int i11 = this.f3842j;
            int i12 = this.f3840h;
            if (i12 != i11) {
                byte[] bArr = this.f3838f;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f3842j = i13;
                    return b10;
                } else if (i12 - i13 >= 9) {
                    int i14 = i13 + 1;
                    int i15 = b10 ^ (bArr[i13] << 7);
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i14 + 1;
                        int i17 = i15 ^ (bArr[i14] << 14);
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            i14 = i16 + 1;
                            int i18 = i17 ^ (bArr[i16] << 21);
                            if (i18 < 0) {
                                i10 = i18 ^ (-2080896);
                            } else {
                                i16 = i14 + 1;
                                byte b11 = bArr[i14];
                                i10 = (i18 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i14 = i16 + 1;
                                    if (bArr[i16] < 0) {
                                        i16 = i14 + 1;
                                        if (bArr[i14] < 0) {
                                            i14 = i16 + 1;
                                            if (bArr[i16] < 0) {
                                                i16 = i14 + 1;
                                                if (bArr[i14] < 0) {
                                                    i14 = i16 + 1;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i14 = i16;
                    }
                    this.f3842j = i14;
                    return i10;
                }
            }
            return (int) L();
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
            if (r2[r0] < 0) goto L42;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public long K() {
            long j10;
            long j11;
            long j12;
            int i10;
            int i11 = this.f3842j;
            int i12 = this.f3840h;
            if (i12 != i11) {
                byte[] bArr = this.f3838f;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f3842j = i13;
                    return b10;
                } else if (i12 - i13 >= 9) {
                    int i14 = i13 + 1;
                    int i15 = b10 ^ (bArr[i13] << 7);
                    if (i15 >= 0) {
                        int i16 = i14 + 1;
                        int i17 = i15 ^ (bArr[i14] << 14);
                        if (i17 >= 0) {
                            i14 = i16;
                            j10 = i17 ^ 16256;
                        } else {
                            i14 = i16 + 1;
                            int i18 = i17 ^ (bArr[i16] << 21);
                            if (i18 < 0) {
                                i10 = i18 ^ (-2080896);
                            } else {
                                long j13 = i18;
                                int i19 = i14 + 1;
                                long j14 = j13 ^ (bArr[i14] << 28);
                                if (j14 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    i14 = i19 + 1;
                                    long j15 = j14 ^ (bArr[i19] << 35);
                                    if (j15 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i19 = i14 + 1;
                                        j14 = j15 ^ (bArr[i14] << 42);
                                        if (j14 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i14 = i19 + 1;
                                            j15 = j14 ^ (bArr[i19] << 49);
                                            if (j15 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                int i20 = i14 + 1;
                                                long j16 = (j15 ^ (bArr[i14] << 56)) ^ 71499008037633920L;
                                                i14 = j16 < 0 ? i20 + 1 : i20;
                                                j10 = j16;
                                            }
                                        }
                                    }
                                    j10 = j15 ^ j11;
                                }
                                j10 = j14 ^ j12;
                                i14 = i19;
                            }
                        }
                        this.f3842j = i14;
                        return j10;
                    }
                    i10 = i15 ^ (-128);
                    j10 = i10;
                    this.f3842j = i14;
                    return j10;
                }
            }
            return L();
        }

        long L() {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte F = F();
                j10 |= (F & Byte.MAX_VALUE) << i10;
                if ((F & 128) == 0) {
                    return j10;
                }
            }
            throw b0.e();
        }

        public void N() {
            int B;
            do {
                B = B();
                if (B == 0) {
                    return;
                }
            } while (E(B));
        }

        public void O(int i10) {
            if (i10 >= 0) {
                int i11 = this.f3840h;
                int i12 = this.f3842j;
                if (i10 <= i11 - i12) {
                    this.f3842j = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw b0.k();
            }
            throw b0.f();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void a(int i10) {
            if (this.f3844l != i10) {
                throw b0.a();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int d() {
            return this.f3842j - this.f3843k;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean e() {
            return this.f3842j == this.f3840h;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void k(int i10) {
            this.f3846n = i10;
            M();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int l(int i10) {
            if (i10 >= 0) {
                int d10 = i10 + d();
                int i11 = this.f3846n;
                if (d10 <= i11) {
                    this.f3846n = d10;
                    M();
                    return i11;
                }
                throw b0.k();
            }
            throw b0.f();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean m() {
            return K() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public h n() {
            int J = J();
            if (J > 0) {
                int i10 = this.f3840h;
                int i11 = this.f3842j;
                if (J <= i10 - i11) {
                    h M = (this.f3839g && this.f3845m) ? h.M(this.f3838f, i11, J) : h.v(this.f3838f, i11, J);
                    this.f3842j += J;
                    return M;
                }
            }
            return J == 0 ? h.f3818f : h.L(G(J));
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public double o() {
            return Double.longBitsToDouble(I());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int p() {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int q() {
            return H();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long r() {
            return I();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public float s() {
            return Float.intBitsToFloat(H());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int t() {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long u() {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int v() {
            return H();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long w() {
            return I();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int x() {
            return i.b(J());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long y() {
            return i.c(K());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public String z() {
            int J = J();
            if (J > 0) {
                int i10 = this.f3840h;
                int i11 = this.f3842j;
                if (J <= i10 - i11) {
                    String str = new String(this.f3838f, i11, J, a0.f3776a);
                    this.f3842j += J;
                    return str;
                }
            }
            if (J == 0) {
                return "";
            }
            if (J < 0) {
                throw b0.f();
            }
            throw b0.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c extends i {

        /* renamed from: f  reason: collision with root package name */
        private final InputStream f3847f;

        /* renamed from: g  reason: collision with root package name */
        private final byte[] f3848g;

        /* renamed from: h  reason: collision with root package name */
        private int f3849h;

        /* renamed from: i  reason: collision with root package name */
        private int f3850i;

        /* renamed from: j  reason: collision with root package name */
        private int f3851j;

        /* renamed from: k  reason: collision with root package name */
        private int f3852k;

        /* renamed from: l  reason: collision with root package name */
        private int f3853l;

        /* renamed from: m  reason: collision with root package name */
        private int f3854m;

        /* renamed from: n  reason: collision with root package name */
        private a f3855n;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public interface a {
            void a();
        }

        private c(InputStream inputStream, int i10) {
            super();
            this.f3854m = Integer.MAX_VALUE;
            this.f3855n = null;
            a0.b(inputStream, "input");
            this.f3847f = inputStream;
            this.f3848g = new byte[i10];
            this.f3849h = 0;
            this.f3851j = 0;
            this.f3853l = 0;
        }

        private h F(int i10) {
            byte[] I = I(i10);
            if (I != null) {
                return h.u(I);
            }
            int i11 = this.f3851j;
            int i12 = this.f3849h;
            int i13 = i12 - i11;
            this.f3853l += i12;
            this.f3851j = 0;
            this.f3849h = 0;
            List<byte[]> J = J(i10 - i13);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f3848g, i11, bArr, 0, i13);
            for (byte[] bArr2 : J) {
                System.arraycopy(bArr2, 0, bArr, i13, bArr2.length);
                i13 += bArr2.length;
            }
            return h.L(bArr);
        }

        private byte[] H(int i10, boolean z9) {
            byte[] I = I(i10);
            if (I != null) {
                return z9 ? (byte[]) I.clone() : I;
            }
            int i11 = this.f3851j;
            int i12 = this.f3849h;
            int i13 = i12 - i11;
            this.f3853l += i12;
            this.f3851j = 0;
            this.f3849h = 0;
            List<byte[]> J = J(i10 - i13);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f3848g, i11, bArr, 0, i13);
            for (byte[] bArr2 : J) {
                System.arraycopy(bArr2, 0, bArr, i13, bArr2.length);
                i13 += bArr2.length;
            }
            return bArr;
        }

        private byte[] I(int i10) {
            if (i10 == 0) {
                return a0.f3778c;
            }
            if (i10 >= 0) {
                int i11 = this.f3853l;
                int i12 = this.f3851j;
                int i13 = i11 + i12 + i10;
                if (i13 - this.f3835c <= 0) {
                    int i14 = this.f3854m;
                    if (i13 > i14) {
                        S((i14 - i11) - i12);
                        throw b0.k();
                    }
                    int i15 = this.f3849h - i12;
                    int i16 = i10 - i15;
                    if (i16 < 4096 || i16 <= this.f3847f.available()) {
                        byte[] bArr = new byte[i10];
                        System.arraycopy(this.f3848g, this.f3851j, bArr, 0, i15);
                        this.f3853l += this.f3849h;
                        this.f3851j = 0;
                        this.f3849h = 0;
                        while (i15 < i10) {
                            int read = this.f3847f.read(bArr, i15, i10 - i15);
                            if (read == -1) {
                                throw b0.k();
                            }
                            this.f3853l += read;
                            i15 += read;
                        }
                        return bArr;
                    }
                    return null;
                }
                throw b0.j();
            }
            throw b0.f();
        }

        private List<byte[]> J(int i10) {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int min = Math.min(i10, (int) RecognitionOptions.AZTEC);
                byte[] bArr = new byte[min];
                int i11 = 0;
                while (i11 < min) {
                    int read = this.f3847f.read(bArr, i11, min - i11);
                    if (read == -1) {
                        throw b0.k();
                    }
                    this.f3853l += read;
                    i11 += read;
                }
                i10 -= min;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void P() {
            int i10 = this.f3849h + this.f3850i;
            this.f3849h = i10;
            int i11 = this.f3853l + i10;
            int i12 = this.f3854m;
            if (i11 <= i12) {
                this.f3850i = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f3850i = i13;
            this.f3849h = i10 - i13;
        }

        private void Q(int i10) {
            if (X(i10)) {
                return;
            }
            if (i10 <= (this.f3835c - this.f3853l) - this.f3851j) {
                throw b0.k();
            }
            throw b0.j();
        }

        private void T(int i10) {
            if (i10 < 0) {
                throw b0.f();
            }
            int i11 = this.f3853l;
            int i12 = this.f3851j;
            int i13 = i11 + i12 + i10;
            int i14 = this.f3854m;
            if (i13 > i14) {
                S((i14 - i11) - i12);
                throw b0.k();
            }
            int i15 = 0;
            if (this.f3855n == null) {
                this.f3853l = i11 + i12;
                this.f3849h = 0;
                this.f3851j = 0;
                i15 = this.f3849h - i12;
                while (i15 < i10) {
                    try {
                        long j10 = i10 - i15;
                        long skip = this.f3847f.skip(j10);
                        int i16 = (skip > 0L ? 1 : (skip == 0L ? 0 : -1));
                        if (i16 < 0 || skip > j10) {
                            throw new IllegalStateException(this.f3847f.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                        } else if (i16 == 0) {
                            break;
                        } else {
                            i15 += (int) skip;
                        }
                    } finally {
                        this.f3853l += i15;
                        P();
                    }
                }
            }
            if (i15 >= i10) {
                return;
            }
            int i17 = this.f3849h;
            int i18 = i17 - this.f3851j;
            this.f3851j = i17;
            while (true) {
                Q(1);
                int i19 = i10 - i18;
                int i20 = this.f3849h;
                if (i19 <= i20) {
                    this.f3851j = i19;
                    return;
                } else {
                    i18 += i20;
                    this.f3851j = i20;
                }
            }
        }

        private void U() {
            if (this.f3849h - this.f3851j >= 10) {
                V();
            } else {
                W();
            }
        }

        private void V() {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f3848g;
                int i11 = this.f3851j;
                this.f3851j = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw b0.e();
        }

        private void W() {
            for (int i10 = 0; i10 < 10; i10++) {
                if (G() >= 0) {
                    return;
                }
            }
            throw b0.e();
        }

        private boolean X(int i10) {
            int i11 = this.f3851j;
            if (i11 + i10 <= this.f3849h) {
                throw new IllegalStateException("refillBuffer() called when " + i10 + " bytes were already available in buffer");
            }
            int i12 = this.f3835c;
            int i13 = this.f3853l;
            if (i10 <= (i12 - i13) - i11 && i13 + i11 + i10 <= this.f3854m) {
                a aVar = this.f3855n;
                if (aVar != null) {
                    aVar.a();
                }
                int i14 = this.f3851j;
                if (i14 > 0) {
                    int i15 = this.f3849h;
                    if (i15 > i14) {
                        byte[] bArr = this.f3848g;
                        System.arraycopy(bArr, i14, bArr, 0, i15 - i14);
                    }
                    this.f3853l += i14;
                    this.f3849h -= i14;
                    this.f3851j = 0;
                }
                InputStream inputStream = this.f3847f;
                byte[] bArr2 = this.f3848g;
                int i16 = this.f3849h;
                int read = inputStream.read(bArr2, i16, Math.min(bArr2.length - i16, (this.f3835c - this.f3853l) - i16));
                if (read == 0 || read < -1 || read > this.f3848g.length) {
                    throw new IllegalStateException(this.f3847f.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                } else if (read > 0) {
                    this.f3849h += read;
                    P();
                    if (this.f3849h >= i10) {
                        return true;
                    }
                    return X(i10);
                } else {
                    return false;
                }
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public String A() {
            byte[] H;
            int M = M();
            int i10 = this.f3851j;
            int i11 = this.f3849h;
            if (M <= i11 - i10 && M > 0) {
                H = this.f3848g;
                this.f3851j = i10 + M;
            } else if (M == 0) {
                return "";
            } else {
                if (M <= i11) {
                    Q(M);
                    H = this.f3848g;
                    this.f3851j = M + 0;
                } else {
                    H = H(M, false);
                }
                i10 = 0;
            }
            return s1.e(H, i10, M);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int B() {
            if (e()) {
                this.f3852k = 0;
                return 0;
            }
            int M = M();
            this.f3852k = M;
            if (t1.a(M) != 0) {
                return this.f3852k;
            }
            throw b0.b();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int C() {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long D() {
            return N();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean E(int i10) {
            int b10 = t1.b(i10);
            if (b10 == 0) {
                U();
                return true;
            } else if (b10 == 1) {
                S(8);
                return true;
            } else if (b10 == 2) {
                S(M());
                return true;
            } else if (b10 == 3) {
                R();
                a(t1.c(t1.a(i10), 4));
                return true;
            } else if (b10 != 4) {
                if (b10 == 5) {
                    S(4);
                    return true;
                }
                throw b0.d();
            } else {
                return false;
            }
        }

        public byte G() {
            if (this.f3851j == this.f3849h) {
                Q(1);
            }
            byte[] bArr = this.f3848g;
            int i10 = this.f3851j;
            this.f3851j = i10 + 1;
            return bArr[i10];
        }

        public int K() {
            int i10 = this.f3851j;
            if (this.f3849h - i10 < 4) {
                Q(4);
                i10 = this.f3851j;
            }
            byte[] bArr = this.f3848g;
            this.f3851j = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public long L() {
            int i10 = this.f3851j;
            if (this.f3849h - i10 < 8) {
                Q(8);
                i10 = this.f3851j;
            }
            byte[] bArr = this.f3848g;
            this.f3851j = i10 + 8;
            return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
            if (r2[r3] < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int M() {
            int i10;
            int i11 = this.f3851j;
            int i12 = this.f3849h;
            if (i12 != i11) {
                byte[] bArr = this.f3848g;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f3851j = i13;
                    return b10;
                } else if (i12 - i13 >= 9) {
                    int i14 = i13 + 1;
                    int i15 = b10 ^ (bArr[i13] << 7);
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i14 + 1;
                        int i17 = i15 ^ (bArr[i14] << 14);
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            i14 = i16 + 1;
                            int i18 = i17 ^ (bArr[i16] << 21);
                            if (i18 < 0) {
                                i10 = i18 ^ (-2080896);
                            } else {
                                i16 = i14 + 1;
                                byte b11 = bArr[i14];
                                i10 = (i18 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i14 = i16 + 1;
                                    if (bArr[i16] < 0) {
                                        i16 = i14 + 1;
                                        if (bArr[i14] < 0) {
                                            i14 = i16 + 1;
                                            if (bArr[i16] < 0) {
                                                i16 = i14 + 1;
                                                if (bArr[i14] < 0) {
                                                    i14 = i16 + 1;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i14 = i16;
                    }
                    this.f3851j = i14;
                    return i10;
                }
            }
            return (int) O();
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
            if (r2[r0] < 0) goto L42;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public long N() {
            long j10;
            long j11;
            long j12;
            int i10;
            int i11 = this.f3851j;
            int i12 = this.f3849h;
            if (i12 != i11) {
                byte[] bArr = this.f3848g;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f3851j = i13;
                    return b10;
                } else if (i12 - i13 >= 9) {
                    int i14 = i13 + 1;
                    int i15 = b10 ^ (bArr[i13] << 7);
                    if (i15 >= 0) {
                        int i16 = i14 + 1;
                        int i17 = i15 ^ (bArr[i14] << 14);
                        if (i17 >= 0) {
                            i14 = i16;
                            j10 = i17 ^ 16256;
                        } else {
                            i14 = i16 + 1;
                            int i18 = i17 ^ (bArr[i16] << 21);
                            if (i18 < 0) {
                                i10 = i18 ^ (-2080896);
                            } else {
                                long j13 = i18;
                                int i19 = i14 + 1;
                                long j14 = j13 ^ (bArr[i14] << 28);
                                if (j14 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    i14 = i19 + 1;
                                    long j15 = j14 ^ (bArr[i19] << 35);
                                    if (j15 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i19 = i14 + 1;
                                        j14 = j15 ^ (bArr[i14] << 42);
                                        if (j14 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i14 = i19 + 1;
                                            j15 = j14 ^ (bArr[i19] << 49);
                                            if (j15 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                int i20 = i14 + 1;
                                                long j16 = (j15 ^ (bArr[i14] << 56)) ^ 71499008037633920L;
                                                i14 = j16 < 0 ? i20 + 1 : i20;
                                                j10 = j16;
                                            }
                                        }
                                    }
                                    j10 = j15 ^ j11;
                                }
                                j10 = j14 ^ j12;
                                i14 = i19;
                            }
                        }
                        this.f3851j = i14;
                        return j10;
                    }
                    i10 = i15 ^ (-128);
                    j10 = i10;
                    this.f3851j = i14;
                    return j10;
                }
            }
            return O();
        }

        long O() {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte G = G();
                j10 |= (G & Byte.MAX_VALUE) << i10;
                if ((G & 128) == 0) {
                    return j10;
                }
            }
            throw b0.e();
        }

        public void R() {
            int B;
            do {
                B = B();
                if (B == 0) {
                    return;
                }
            } while (E(B));
        }

        public void S(int i10) {
            int i11 = this.f3849h;
            int i12 = this.f3851j;
            if (i10 > i11 - i12 || i10 < 0) {
                T(i10);
            } else {
                this.f3851j = i12 + i10;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void a(int i10) {
            if (this.f3852k != i10) {
                throw b0.a();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int d() {
            return this.f3853l + this.f3851j;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean e() {
            return this.f3851j == this.f3849h && !X(1);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void k(int i10) {
            this.f3854m = i10;
            P();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int l(int i10) {
            if (i10 >= 0) {
                int i11 = i10 + this.f3853l + this.f3851j;
                int i12 = this.f3854m;
                if (i11 <= i12) {
                    this.f3854m = i11;
                    P();
                    return i12;
                }
                throw b0.k();
            }
            throw b0.f();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean m() {
            return N() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public h n() {
            int M = M();
            int i10 = this.f3849h;
            int i11 = this.f3851j;
            if (M > i10 - i11 || M <= 0) {
                return M == 0 ? h.f3818f : F(M);
            }
            h v9 = h.v(this.f3848g, i11, M);
            this.f3851j += M;
            return v9;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public double o() {
            return Double.longBitsToDouble(L());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int p() {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int q() {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long r() {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public float s() {
            return Float.intBitsToFloat(K());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int t() {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long u() {
            return N();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int v() {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long w() {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int x() {
            return i.b(M());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long y() {
            return i.c(N());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public String z() {
            int M = M();
            if (M > 0) {
                int i10 = this.f3849h;
                int i11 = this.f3851j;
                if (M <= i10 - i11) {
                    String str = new String(this.f3848g, i11, M, a0.f3776a);
                    this.f3851j += M;
                    return str;
                }
            }
            if (M == 0) {
                return "";
            }
            if (M <= this.f3849h) {
                Q(M);
                String str2 = new String(this.f3848g, this.f3851j, M, a0.f3776a);
                this.f3851j += M;
                return str2;
            }
            return new String(H(M, false), a0.f3776a);
        }
    }

    private i() {
        this.f3834b = 100;
        this.f3835c = Integer.MAX_VALUE;
        this.f3837e = false;
    }

    public static int b(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long c(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static i f(InputStream inputStream) {
        return g(inputStream, RecognitionOptions.AZTEC);
    }

    public static i g(InputStream inputStream, int i10) {
        if (i10 > 0) {
            return inputStream == null ? h(a0.f3778c) : new c(inputStream, i10);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static i h(byte[] bArr) {
        return i(bArr, 0, bArr.length);
    }

    public static i i(byte[] bArr, int i10, int i11) {
        return j(bArr, i10, i11, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i j(byte[] bArr, int i10, int i11, boolean z9) {
        b bVar = new b(bArr, i10, i11, z9);
        try {
            bVar.l(i11);
            return bVar;
        } catch (b0 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public abstract String A();

    public abstract int B();

    public abstract int C();

    public abstract long D();

    public abstract boolean E(int i10);

    public abstract void a(int i10);

    public abstract int d();

    public abstract boolean e();

    public abstract void k(int i10);

    public abstract int l(int i10);

    public abstract boolean m();

    public abstract h n();

    public abstract double o();

    public abstract int p();

    public abstract int q();

    public abstract long r();

    public abstract float s();

    public abstract int t();

    public abstract long u();

    public abstract int v();

    public abstract long w();

    public abstract int x();

    public abstract long y();

    public abstract String z();
}
