package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.b0;
import androidx.datastore.preferences.protobuf.k0;
import androidx.datastore.preferences.protobuf.t1;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
abstract class e implements f1 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3795a;

        static {
            int[] iArr = new int[t1.b.values().length];
            f3795a = iArr;
            try {
                iArr[t1.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3795a[t1.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3795a[t1.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3795a[t1.b.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3795a[t1.b.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3795a[t1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3795a[t1.b.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3795a[t1.b.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3795a[t1.b.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3795a[t1.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3795a[t1.b.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3795a[t1.b.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3795a[t1.b.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f3795a[t1.b.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f3795a[t1.b.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f3795a[t1.b.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f3795a[t1.b.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class b extends e {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f3796a;

        /* renamed from: b  reason: collision with root package name */
        private final byte[] f3797b;

        /* renamed from: c  reason: collision with root package name */
        private int f3798c;

        /* renamed from: d  reason: collision with root package name */
        private final int f3799d;

        /* renamed from: e  reason: collision with root package name */
        private int f3800e;

        /* renamed from: f  reason: collision with root package name */
        private int f3801f;

        /* renamed from: g  reason: collision with root package name */
        private int f3802g;

        public b(ByteBuffer byteBuffer, boolean z9) {
            super(null);
            this.f3796a = z9;
            this.f3797b = byteBuffer.array();
            int arrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            this.f3798c = arrayOffset;
            this.f3799d = arrayOffset;
            this.f3800e = byteBuffer.arrayOffset() + byteBuffer.limit();
        }

        private boolean R() {
            return this.f3798c == this.f3800e;
        }

        private byte S() {
            int i10 = this.f3798c;
            if (i10 != this.f3800e) {
                byte[] bArr = this.f3797b;
                this.f3798c = i10 + 1;
                return bArr[i10];
            }
            throw b0.k();
        }

        private Object T(t1.b bVar, Class<?> cls, p pVar) {
            switch (a.f3795a[bVar.ordinal()]) {
                case 1:
                    return Boolean.valueOf(k());
                case 2:
                    return D();
                case 3:
                    return Double.valueOf(readDouble());
                case 4:
                    return Integer.valueOf(u());
                case 5:
                    return Integer.valueOf(j());
                case 6:
                    return Long.valueOf(d());
                case 7:
                    return Float.valueOf(readFloat());
                case 8:
                    return Integer.valueOf(F());
                case 9:
                    return Long.valueOf(M());
                case 10:
                    return e(cls, pVar);
                case 11:
                    return Integer.valueOf(I());
                case 12:
                    return Long.valueOf(l());
                case 13:
                    return Integer.valueOf(w());
                case 14:
                    return Long.valueOf(x());
                case 15:
                    return N();
                case 16:
                    return Integer.valueOf(o());
                case 17:
                    return Long.valueOf(c());
                default:
                    throw new RuntimeException("unsupported field type.");
            }
        }

        private <T> T U(g1<T> g1Var, p pVar) {
            int i10 = this.f3802g;
            this.f3802g = t1.c(t1.a(this.f3801f), 4);
            try {
                T h10 = g1Var.h();
                g1Var.b(h10, this, pVar);
                g1Var.c(h10);
                if (this.f3801f == this.f3802g) {
                    return h10;
                }
                throw b0.g();
            } finally {
                this.f3802g = i10;
            }
        }

        private int V() {
            f0(4);
            return W();
        }

        private int W() {
            int i10 = this.f3798c;
            byte[] bArr = this.f3797b;
            this.f3798c = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        private long X() {
            f0(8);
            return Y();
        }

        private long Y() {
            int i10 = this.f3798c;
            byte[] bArr = this.f3797b;
            this.f3798c = i10 + 8;
            return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
        }

        private <T> T Z(g1<T> g1Var, p pVar) {
            int c02 = c0();
            f0(c02);
            int i10 = this.f3800e;
            int i11 = this.f3798c + c02;
            this.f3800e = i11;
            try {
                T h10 = g1Var.h();
                g1Var.b(h10, this, pVar);
                g1Var.c(h10);
                if (this.f3798c == i11) {
                    return h10;
                }
                throw b0.g();
            } finally {
                this.f3800e = i10;
            }
        }

        private int c0() {
            int i10;
            int i11 = this.f3798c;
            int i12 = this.f3800e;
            if (i12 != i11) {
                byte[] bArr = this.f3797b;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f3798c = i13;
                    return b10;
                } else if (i12 - i13 < 9) {
                    return (int) e0();
                } else {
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
                                                    if (bArr[i16] < 0) {
                                                        throw b0.e();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i14 = i16;
                    }
                    this.f3798c = i14;
                    return i10;
                }
            }
            throw b0.k();
        }

        private long e0() {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte S = S();
                j10 |= (S & Byte.MAX_VALUE) << i10;
                if ((S & 128) == 0) {
                    return j10;
                }
            }
            throw b0.e();
        }

        private void f0(int i10) {
            if (i10 < 0 || i10 > this.f3800e - this.f3798c) {
                throw b0.k();
            }
        }

        private void g0(int i10) {
            if (this.f3798c != i10) {
                throw b0.k();
            }
        }

        private void h0(int i10) {
            if (t1.b(this.f3801f) != i10) {
                throw b0.d();
            }
        }

        private void i0(int i10) {
            f0(i10);
            this.f3798c += i10;
        }

        private void j0() {
            int i10 = this.f3802g;
            this.f3802g = t1.c(t1.a(this.f3801f), 4);
            while (A() != Integer.MAX_VALUE && H()) {
            }
            if (this.f3801f != this.f3802g) {
                throw b0.g();
            }
            this.f3802g = i10;
        }

        private void k0() {
            int i10 = this.f3800e;
            int i11 = this.f3798c;
            if (i10 - i11 >= 10) {
                byte[] bArr = this.f3797b;
                int i12 = 0;
                while (i12 < 10) {
                    int i13 = i11 + 1;
                    if (bArr[i11] >= 0) {
                        this.f3798c = i13;
                        return;
                    } else {
                        i12++;
                        i11 = i13;
                    }
                }
            }
            l0();
        }

        private void l0() {
            for (int i10 = 0; i10 < 10; i10++) {
                if (S() >= 0) {
                    return;
                }
            }
            throw b0.e();
        }

        private void m0(int i10) {
            f0(i10);
            if ((i10 & 3) != 0) {
                throw b0.g();
            }
        }

        private void n0(int i10) {
            f0(i10);
            if ((i10 & 7) != 0) {
                throw b0.g();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public int A() {
            if (R()) {
                return Integer.MAX_VALUE;
            }
            int c02 = c0();
            this.f3801f = c02;
            if (c02 == this.f3802g) {
                return Integer.MAX_VALUE;
            }
            return t1.a(c02);
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void B(List<String> list) {
            b0(list, false);
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void C(List<String> list) {
            b0(list, true);
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public h D() {
            h0(2);
            int c02 = c0();
            if (c02 == 0) {
                return h.f3818f;
            }
            f0(c02);
            h M = this.f3796a ? h.M(this.f3797b, this.f3798c, c02) : h.v(this.f3797b, this.f3798c, c02);
            this.f3798c += c02;
            return M;
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void E(List<Float> list) {
            int i10;
            int i11;
            if (!(list instanceof w)) {
                int b10 = t1.b(this.f3801f);
                if (b10 == 2) {
                    int c02 = c0();
                    m0(c02);
                    int i12 = this.f3798c + c02;
                    while (this.f3798c < i12) {
                        list.add(Float.valueOf(Float.intBitsToFloat(W())));
                    }
                    return;
                } else if (b10 != 5) {
                    throw b0.d();
                } else {
                    do {
                        list.add(Float.valueOf(readFloat()));
                        if (R()) {
                            return;
                        }
                        i10 = this.f3798c;
                    } while (c0() == this.f3801f);
                    this.f3798c = i10;
                    return;
                }
            }
            w wVar = (w) list;
            int b11 = t1.b(this.f3801f);
            if (b11 == 2) {
                int c03 = c0();
                m0(c03);
                int i13 = this.f3798c + c03;
                while (this.f3798c < i13) {
                    wVar.s(Float.intBitsToFloat(W()));
                }
            } else if (b11 != 5) {
                throw b0.d();
            } else {
                do {
                    wVar.s(readFloat());
                    if (R()) {
                        return;
                    }
                    i11 = this.f3798c;
                } while (c0() == this.f3801f);
                this.f3798c = i11;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public int F() {
            h0(0);
            return c0();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.f1
        public <T> void G(List<T> list, g1<T> g1Var, p pVar) {
            int i10;
            if (t1.b(this.f3801f) != 3) {
                throw b0.d();
            }
            int i11 = this.f3801f;
            do {
                list.add(U(g1Var, pVar));
                if (R()) {
                    return;
                }
                i10 = this.f3798c;
            } while (c0() == i11);
            this.f3798c = i10;
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public boolean H() {
            int i10;
            int i11;
            if (R() || (i10 = this.f3801f) == this.f3802g) {
                return false;
            }
            int b10 = t1.b(i10);
            if (b10 == 0) {
                k0();
                return true;
            }
            if (b10 == 1) {
                i11 = 8;
            } else if (b10 == 2) {
                i11 = c0();
            } else if (b10 == 3) {
                j0();
                return true;
            } else if (b10 != 5) {
                throw b0.d();
            } else {
                i11 = 4;
            }
            i0(i11);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public int I() {
            h0(5);
            return V();
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void J(List<h> list) {
            int i10;
            if (t1.b(this.f3801f) != 2) {
                throw b0.d();
            }
            do {
                list.add(D());
                if (R()) {
                    return;
                }
                i10 = this.f3798c;
            } while (c0() == this.f3801f);
            this.f3798c = i10;
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void K(List<Double> list) {
            int i10;
            int i11;
            if (!(list instanceof m)) {
                int b10 = t1.b(this.f3801f);
                if (b10 == 1) {
                    do {
                        list.add(Double.valueOf(readDouble()));
                        if (R()) {
                            return;
                        }
                        i10 = this.f3798c;
                    } while (c0() == this.f3801f);
                    this.f3798c = i10;
                    return;
                } else if (b10 != 2) {
                    throw b0.d();
                } else {
                    int c02 = c0();
                    n0(c02);
                    int i12 = this.f3798c + c02;
                    while (this.f3798c < i12) {
                        list.add(Double.valueOf(Double.longBitsToDouble(Y())));
                    }
                    return;
                }
            }
            m mVar = (m) list;
            int b11 = t1.b(this.f3801f);
            if (b11 == 1) {
                do {
                    mVar.s(readDouble());
                    if (R()) {
                        return;
                    }
                    i11 = this.f3798c;
                } while (c0() == this.f3801f);
                this.f3798c = i11;
            } else if (b11 != 2) {
                throw b0.d();
            } else {
                int c03 = c0();
                n0(c03);
                int i13 = this.f3798c + c03;
                while (this.f3798c < i13) {
                    mVar.s(Double.longBitsToDouble(Y()));
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.f1
        public <T> void L(List<T> list, g1<T> g1Var, p pVar) {
            int i10;
            if (t1.b(this.f3801f) != 2) {
                throw b0.d();
            }
            int i11 = this.f3801f;
            do {
                list.add(Z(g1Var, pVar));
                if (R()) {
                    return;
                }
                i10 = this.f3798c;
            } while (c0() == i11);
            this.f3798c = i10;
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public long M() {
            h0(0);
            return d0();
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public String N() {
            return a0(true);
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void O(List<Long> list) {
            int i10;
            int i11;
            if (!(list instanceof i0)) {
                int b10 = t1.b(this.f3801f);
                if (b10 == 1) {
                    do {
                        list.add(Long.valueOf(d()));
                        if (R()) {
                            return;
                        }
                        i10 = this.f3798c;
                    } while (c0() == this.f3801f);
                    this.f3798c = i10;
                    return;
                } else if (b10 != 2) {
                    throw b0.d();
                } else {
                    int c02 = c0();
                    n0(c02);
                    int i12 = this.f3798c + c02;
                    while (this.f3798c < i12) {
                        list.add(Long.valueOf(Y()));
                    }
                    return;
                }
            }
            i0 i0Var = (i0) list;
            int b11 = t1.b(this.f3801f);
            if (b11 == 1) {
                do {
                    i0Var.u(d());
                    if (R()) {
                        return;
                    }
                    i11 = this.f3798c;
                } while (c0() == this.f3801f);
                this.f3798c = i11;
            } else if (b11 != 2) {
                throw b0.d();
            } else {
                int c03 = c0();
                n0(c03);
                int i13 = this.f3798c + c03;
                while (this.f3798c < i13) {
                    i0Var.u(Y());
                }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public <T> T P(g1<T> g1Var, p pVar) {
            h0(3);
            return (T) U(g1Var, pVar);
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public <T> T a(g1<T> g1Var, p pVar) {
            h0(2);
            return (T) Z(g1Var, pVar);
        }

        public String a0(boolean z9) {
            h0(2);
            int c02 = c0();
            if (c02 == 0) {
                return "";
            }
            f0(c02);
            if (z9) {
                byte[] bArr = this.f3797b;
                int i10 = this.f3798c;
                if (!s1.n(bArr, i10, i10 + c02)) {
                    throw b0.c();
                }
            }
            String str = new String(this.f3797b, this.f3798c, c02, a0.f3776a);
            this.f3798c += c02;
            return str;
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void b(List<Integer> list) {
            int i10;
            int i11;
            if (!(list instanceof z)) {
                int b10 = t1.b(this.f3801f);
                if (b10 != 0) {
                    if (b10 != 2) {
                        throw b0.d();
                    }
                    int c02 = this.f3798c + c0();
                    while (this.f3798c < c02) {
                        list.add(Integer.valueOf(i.b(c0())));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(w()));
                    if (R()) {
                        return;
                    }
                    i10 = this.f3798c;
                } while (c0() == this.f3801f);
                this.f3798c = i10;
                return;
            }
            z zVar = (z) list;
            int b11 = t1.b(this.f3801f);
            if (b11 != 0) {
                if (b11 != 2) {
                    throw b0.d();
                }
                int c03 = this.f3798c + c0();
                while (this.f3798c < c03) {
                    zVar.s(i.b(c0()));
                }
                return;
            }
            do {
                zVar.s(w());
                if (R()) {
                    return;
                }
                i11 = this.f3798c;
            } while (c0() == this.f3801f);
            this.f3798c = i11;
        }

        public void b0(List<String> list, boolean z9) {
            int i10;
            int i11;
            if (t1.b(this.f3801f) != 2) {
                throw b0.d();
            }
            if (!(list instanceof g0) || z9) {
                do {
                    list.add(a0(z9));
                    if (R()) {
                        return;
                    }
                    i10 = this.f3798c;
                } while (c0() == this.f3801f);
                this.f3798c = i10;
                return;
            }
            g0 g0Var = (g0) list;
            do {
                g0Var.j(D());
                if (R()) {
                    return;
                }
                i11 = this.f3798c;
            } while (c0() == this.f3801f);
            this.f3798c = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public long c() {
            h0(0);
            return d0();
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public long d() {
            h0(1);
            return X();
        }

        public long d0() {
            long j10;
            long j11;
            long j12;
            int i10;
            int i11 = this.f3798c;
            int i12 = this.f3800e;
            if (i12 != i11) {
                byte[] bArr = this.f3797b;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f3798c = i13;
                    return b10;
                } else if (i12 - i13 < 9) {
                    return e0();
                } else {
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
                                                if (j16 < 0) {
                                                    i14 = i20 + 1;
                                                    if (bArr[i20] < 0) {
                                                        throw b0.e();
                                                    }
                                                } else {
                                                    i14 = i20;
                                                }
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
                        this.f3798c = i14;
                        return j10;
                    }
                    i10 = i15 ^ (-128);
                    j10 = i10;
                    this.f3798c = i14;
                    return j10;
                }
            }
            throw b0.k();
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public <T> T e(Class<T> cls, p pVar) {
            h0(2);
            return (T) Z(c1.a().d(cls), pVar);
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void f(List<Integer> list) {
            int i10;
            int i11;
            if (!(list instanceof z)) {
                int b10 = t1.b(this.f3801f);
                if (b10 == 2) {
                    int c02 = c0();
                    m0(c02);
                    int i12 = this.f3798c + c02;
                    while (this.f3798c < i12) {
                        list.add(Integer.valueOf(W()));
                    }
                    return;
                } else if (b10 != 5) {
                    throw b0.d();
                } else {
                    do {
                        list.add(Integer.valueOf(I()));
                        if (R()) {
                            return;
                        }
                        i10 = this.f3798c;
                    } while (c0() == this.f3801f);
                    this.f3798c = i10;
                    return;
                }
            }
            z zVar = (z) list;
            int b11 = t1.b(this.f3801f);
            if (b11 == 2) {
                int c03 = c0();
                m0(c03);
                int i13 = this.f3798c + c03;
                while (this.f3798c < i13) {
                    zVar.s(W());
                }
            } else if (b11 != 5) {
                throw b0.d();
            } else {
                do {
                    zVar.s(I());
                    if (R()) {
                        return;
                    }
                    i11 = this.f3798c;
                } while (c0() == this.f3801f);
                this.f3798c = i11;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void g(List<Long> list) {
            int i10;
            int i11;
            if (!(list instanceof i0)) {
                int b10 = t1.b(this.f3801f);
                if (b10 != 0) {
                    if (b10 != 2) {
                        throw b0.d();
                    }
                    int c02 = this.f3798c + c0();
                    while (this.f3798c < c02) {
                        list.add(Long.valueOf(i.c(d0())));
                    }
                    return;
                }
                do {
                    list.add(Long.valueOf(x()));
                    if (R()) {
                        return;
                    }
                    i10 = this.f3798c;
                } while (c0() == this.f3801f);
                this.f3798c = i10;
                return;
            }
            i0 i0Var = (i0) list;
            int b11 = t1.b(this.f3801f);
            if (b11 != 0) {
                if (b11 != 2) {
                    throw b0.d();
                }
                int c03 = this.f3798c + c0();
                while (this.f3798c < c03) {
                    i0Var.u(i.c(d0()));
                }
                return;
            }
            do {
                i0Var.u(x());
                if (R()) {
                    return;
                }
                i11 = this.f3798c;
            } while (c0() == this.f3801f);
            this.f3798c = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public int h() {
            return this.f3801f;
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void i(List<Integer> list) {
            int i10;
            int i11;
            if (!(list instanceof z)) {
                int b10 = t1.b(this.f3801f);
                if (b10 != 0) {
                    if (b10 != 2) {
                        throw b0.d();
                    }
                    int c02 = this.f3798c + c0();
                    while (this.f3798c < c02) {
                        list.add(Integer.valueOf(c0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(o()));
                    if (R()) {
                        return;
                    }
                    i10 = this.f3798c;
                } while (c0() == this.f3801f);
                this.f3798c = i10;
                return;
            }
            z zVar = (z) list;
            int b11 = t1.b(this.f3801f);
            if (b11 != 0) {
                if (b11 != 2) {
                    throw b0.d();
                }
                int c03 = this.f3798c + c0();
                while (this.f3798c < c03) {
                    zVar.s(c0());
                }
                return;
            }
            do {
                zVar.s(o());
                if (R()) {
                    return;
                }
                i11 = this.f3798c;
            } while (c0() == this.f3801f);
            this.f3798c = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public int j() {
            h0(5);
            return V();
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public boolean k() {
            h0(0);
            return c0() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public long l() {
            h0(1);
            return X();
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void m(List<Long> list) {
            int i10;
            int c02;
            int i11;
            if (list instanceof i0) {
                i0 i0Var = (i0) list;
                int b10 = t1.b(this.f3801f);
                if (b10 == 0) {
                    do {
                        i0Var.u(c());
                        if (R()) {
                            return;
                        }
                        i11 = this.f3798c;
                    } while (c0() == this.f3801f);
                    this.f3798c = i11;
                    return;
                } else if (b10 != 2) {
                    throw b0.d();
                } else {
                    c02 = this.f3798c + c0();
                    while (this.f3798c < c02) {
                        i0Var.u(d0());
                    }
                }
            } else {
                int b11 = t1.b(this.f3801f);
                if (b11 == 0) {
                    do {
                        list.add(Long.valueOf(c()));
                        if (R()) {
                            return;
                        }
                        i10 = this.f3798c;
                    } while (c0() == this.f3801f);
                    this.f3798c = i10;
                    return;
                } else if (b11 != 2) {
                    throw b0.d();
                } else {
                    c02 = this.f3798c + c0();
                    while (this.f3798c < c02) {
                        list.add(Long.valueOf(d0()));
                    }
                }
            }
            g0(c02);
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public <T> T n(Class<T> cls, p pVar) {
            h0(3);
            return (T) U(c1.a().d(cls), pVar);
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public int o() {
            h0(0);
            return c0();
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void p(List<Long> list) {
            int i10;
            int c02;
            int i11;
            if (list instanceof i0) {
                i0 i0Var = (i0) list;
                int b10 = t1.b(this.f3801f);
                if (b10 == 0) {
                    do {
                        i0Var.u(M());
                        if (R()) {
                            return;
                        }
                        i11 = this.f3798c;
                    } while (c0() == this.f3801f);
                    this.f3798c = i11;
                    return;
                } else if (b10 != 2) {
                    throw b0.d();
                } else {
                    c02 = this.f3798c + c0();
                    while (this.f3798c < c02) {
                        i0Var.u(d0());
                    }
                }
            } else {
                int b11 = t1.b(this.f3801f);
                if (b11 == 0) {
                    do {
                        list.add(Long.valueOf(M()));
                        if (R()) {
                            return;
                        }
                        i10 = this.f3798c;
                    } while (c0() == this.f3801f);
                    this.f3798c = i10;
                    return;
                } else if (b11 != 2) {
                    throw b0.d();
                } else {
                    c02 = this.f3798c + c0();
                    while (this.f3798c < c02) {
                        list.add(Long.valueOf(d0()));
                    }
                }
            }
            g0(c02);
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void q(List<Long> list) {
            int i10;
            int i11;
            if (!(list instanceof i0)) {
                int b10 = t1.b(this.f3801f);
                if (b10 == 1) {
                    do {
                        list.add(Long.valueOf(l()));
                        if (R()) {
                            return;
                        }
                        i10 = this.f3798c;
                    } while (c0() == this.f3801f);
                    this.f3798c = i10;
                    return;
                } else if (b10 != 2) {
                    throw b0.d();
                } else {
                    int c02 = c0();
                    n0(c02);
                    int i12 = this.f3798c + c02;
                    while (this.f3798c < i12) {
                        list.add(Long.valueOf(Y()));
                    }
                    return;
                }
            }
            i0 i0Var = (i0) list;
            int b11 = t1.b(this.f3801f);
            if (b11 == 1) {
                do {
                    i0Var.u(l());
                    if (R()) {
                        return;
                    }
                    i11 = this.f3798c;
                } while (c0() == this.f3801f);
                this.f3798c = i11;
            } else if (b11 != 2) {
                throw b0.d();
            } else {
                int c03 = c0();
                n0(c03);
                int i13 = this.f3798c + c03;
                while (this.f3798c < i13) {
                    i0Var.u(Y());
                }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void r(List<Integer> list) {
            int i10;
            int c02;
            int i11;
            if (list instanceof z) {
                z zVar = (z) list;
                int b10 = t1.b(this.f3801f);
                if (b10 == 0) {
                    do {
                        zVar.s(F());
                        if (R()) {
                            return;
                        }
                        i11 = this.f3798c;
                    } while (c0() == this.f3801f);
                    this.f3798c = i11;
                    return;
                } else if (b10 != 2) {
                    throw b0.d();
                } else {
                    c02 = this.f3798c + c0();
                    while (this.f3798c < c02) {
                        zVar.s(c0());
                    }
                }
            } else {
                int b11 = t1.b(this.f3801f);
                if (b11 == 0) {
                    do {
                        list.add(Integer.valueOf(F()));
                        if (R()) {
                            return;
                        }
                        i10 = this.f3798c;
                    } while (c0() == this.f3801f);
                    this.f3798c = i10;
                    return;
                } else if (b11 != 2) {
                    throw b0.d();
                } else {
                    c02 = this.f3798c + c0();
                    while (this.f3798c < c02) {
                        list.add(Integer.valueOf(c0()));
                    }
                }
            }
            g0(c02);
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public double readDouble() {
            h0(1);
            return Double.longBitsToDouble(X());
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public float readFloat() {
            h0(5);
            return Float.intBitsToFloat(V());
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void s(List<Integer> list) {
            int i10;
            int i11;
            if (!(list instanceof z)) {
                int b10 = t1.b(this.f3801f);
                if (b10 != 0) {
                    if (b10 != 2) {
                        throw b0.d();
                    }
                    int c02 = this.f3798c + c0();
                    while (this.f3798c < c02) {
                        list.add(Integer.valueOf(c0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(u()));
                    if (R()) {
                        return;
                    }
                    i10 = this.f3798c;
                } while (c0() == this.f3801f);
                this.f3798c = i10;
                return;
            }
            z zVar = (z) list;
            int b11 = t1.b(this.f3801f);
            if (b11 != 0) {
                if (b11 != 2) {
                    throw b0.d();
                }
                int c03 = this.f3798c + c0();
                while (this.f3798c < c03) {
                    zVar.s(c0());
                }
                return;
            }
            do {
                zVar.s(u());
                if (R()) {
                    return;
                }
                i11 = this.f3798c;
            } while (c0() == this.f3801f);
            this.f3798c = i11;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.f1
        public <K, V> void t(Map<K, V> map, k0.a<K, V> aVar, p pVar) {
            h0(2);
            int c02 = c0();
            f0(c02);
            int i10 = this.f3800e;
            this.f3800e = this.f3798c + c02;
            try {
                Object obj = aVar.f3909b;
                Object obj2 = aVar.f3911d;
                while (true) {
                    int A = A();
                    if (A == Integer.MAX_VALUE) {
                        map.put(obj, obj2);
                        return;
                    } else if (A == 1) {
                        obj = T(aVar.f3908a, null, null);
                    } else if (A != 2) {
                        try {
                            if (!H()) {
                                throw new b0("Unable to parse map entry.");
                                break;
                            }
                        } catch (b0.a unused) {
                            if (!H()) {
                                throw new b0("Unable to parse map entry.");
                            }
                        }
                    } else {
                        obj2 = T(aVar.f3910c, aVar.f3911d.getClass(), pVar);
                    }
                }
            } finally {
                this.f3800e = i10;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public int u() {
            h0(0);
            return c0();
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void v(List<Integer> list) {
            int i10;
            int i11;
            if (!(list instanceof z)) {
                int b10 = t1.b(this.f3801f);
                if (b10 == 2) {
                    int c02 = c0();
                    m0(c02);
                    int i12 = this.f3798c + c02;
                    while (this.f3798c < i12) {
                        list.add(Integer.valueOf(W()));
                    }
                    return;
                } else if (b10 != 5) {
                    throw b0.d();
                } else {
                    do {
                        list.add(Integer.valueOf(j()));
                        if (R()) {
                            return;
                        }
                        i10 = this.f3798c;
                    } while (c0() == this.f3801f);
                    this.f3798c = i10;
                    return;
                }
            }
            z zVar = (z) list;
            int b11 = t1.b(this.f3801f);
            if (b11 == 2) {
                int c03 = c0();
                m0(c03);
                int i13 = this.f3798c + c03;
                while (this.f3798c < i13) {
                    zVar.s(W());
                }
            } else if (b11 != 5) {
                throw b0.d();
            } else {
                do {
                    zVar.s(j());
                    if (R()) {
                        return;
                    }
                    i11 = this.f3798c;
                } while (c0() == this.f3801f);
                this.f3798c = i11;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public int w() {
            h0(0);
            return i.b(c0());
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public long x() {
            h0(0);
            return i.c(d0());
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public void y(List<Boolean> list) {
            int i10;
            int c02;
            int i11;
            if (list instanceof f) {
                f fVar = (f) list;
                int b10 = t1.b(this.f3801f);
                if (b10 == 0) {
                    do {
                        fVar.u(k());
                        if (R()) {
                            return;
                        }
                        i11 = this.f3798c;
                    } while (c0() == this.f3801f);
                    this.f3798c = i11;
                    return;
                } else if (b10 != 2) {
                    throw b0.d();
                } else {
                    c02 = this.f3798c + c0();
                    while (this.f3798c < c02) {
                        fVar.u(c0() != 0);
                    }
                }
            } else {
                int b11 = t1.b(this.f3801f);
                if (b11 == 0) {
                    do {
                        list.add(Boolean.valueOf(k()));
                        if (R()) {
                            return;
                        }
                        i10 = this.f3798c;
                    } while (c0() == this.f3801f);
                    this.f3798c = i10;
                    return;
                } else if (b11 != 2) {
                    throw b0.d();
                } else {
                    c02 = this.f3798c + c0();
                    while (this.f3798c < c02) {
                        list.add(Boolean.valueOf(c0() != 0));
                    }
                }
            }
            g0(c02);
        }

        @Override // androidx.datastore.preferences.protobuf.f1
        public String z() {
            return a0(false);
        }
    }

    private e() {
    }

    /* synthetic */ e(a aVar) {
        this();
    }

    public static e Q(ByteBuffer byteBuffer, boolean z9) {
        if (byteBuffer.hasArray()) {
            return new b(byteBuffer, z9);
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }
}
