package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.b0;
import androidx.datastore.preferences.protobuf.k0;
import androidx.datastore.preferences.protobuf.t1;
import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class j implements f1 {

    /* renamed from: a  reason: collision with root package name */
    private final i f3863a;

    /* renamed from: b  reason: collision with root package name */
    private int f3864b;

    /* renamed from: c  reason: collision with root package name */
    private int f3865c;

    /* renamed from: d  reason: collision with root package name */
    private int f3866d = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3867a;

        static {
            int[] iArr = new int[t1.b.values().length];
            f3867a = iArr;
            try {
                iArr[t1.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3867a[t1.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3867a[t1.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3867a[t1.b.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3867a[t1.b.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3867a[t1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3867a[t1.b.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3867a[t1.b.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3867a[t1.b.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3867a[t1.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3867a[t1.b.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3867a[t1.b.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3867a[t1.b.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f3867a[t1.b.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f3867a[t1.b.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f3867a[t1.b.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f3867a[t1.b.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private j(i iVar) {
        i iVar2 = (i) a0.b(iVar, "input");
        this.f3863a = iVar2;
        iVar2.f3836d = this;
    }

    public static j Q(i iVar) {
        j jVar = iVar.f3836d;
        return jVar != null ? jVar : new j(iVar);
    }

    private Object R(t1.b bVar, Class<?> cls, p pVar) {
        switch (a.f3867a[bVar.ordinal()]) {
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

    private <T> T S(g1<T> g1Var, p pVar) {
        int i10 = this.f3865c;
        this.f3865c = t1.c(t1.a(this.f3864b), 4);
        try {
            T h10 = g1Var.h();
            g1Var.b(h10, this, pVar);
            g1Var.c(h10);
            if (this.f3864b == this.f3865c) {
                return h10;
            }
            throw b0.g();
        } finally {
            this.f3865c = i10;
        }
    }

    private <T> T T(g1<T> g1Var, p pVar) {
        i iVar;
        int C = this.f3863a.C();
        i iVar2 = this.f3863a;
        if (iVar2.f3833a < iVar2.f3834b) {
            int l10 = iVar2.l(C);
            T h10 = g1Var.h();
            this.f3863a.f3833a++;
            g1Var.b(h10, this, pVar);
            g1Var.c(h10);
            this.f3863a.a(0);
            iVar.f3833a--;
            this.f3863a.k(l10);
            return h10;
        }
        throw b0.h();
    }

    private void V(int i10) {
        if (this.f3863a.d() != i10) {
            throw b0.k();
        }
    }

    private void W(int i10) {
        if (t1.b(this.f3864b) != i10) {
            throw b0.d();
        }
    }

    private void X(int i10) {
        if ((i10 & 3) != 0) {
            throw b0.g();
        }
    }

    private void Y(int i10) {
        if ((i10 & 7) != 0) {
            throw b0.g();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int A() {
        int i10 = this.f3866d;
        if (i10 != 0) {
            this.f3864b = i10;
            this.f3866d = 0;
        } else {
            this.f3864b = this.f3863a.B();
        }
        int i11 = this.f3864b;
        if (i11 == 0 || i11 == this.f3865c) {
            return Integer.MAX_VALUE;
        }
        return t1.a(i11);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void B(List<String> list) {
        U(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void C(List<String> list) {
        U(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public h D() {
        W(2);
        return this.f3863a.n();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void E(List<Float> list) {
        int B;
        int B2;
        if (!(list instanceof w)) {
            int b10 = t1.b(this.f3864b);
            if (b10 == 2) {
                int C = this.f3863a.C();
                X(C);
                int d10 = this.f3863a.d() + C;
                do {
                    list.add(Float.valueOf(this.f3863a.s()));
                } while (this.f3863a.d() < d10);
                return;
            } else if (b10 != 5) {
                throw b0.d();
            } else {
                do {
                    list.add(Float.valueOf(this.f3863a.s()));
                    if (this.f3863a.e()) {
                        return;
                    }
                    B = this.f3863a.B();
                } while (B == this.f3864b);
                this.f3866d = B;
                return;
            }
        }
        w wVar = (w) list;
        int b11 = t1.b(this.f3864b);
        if (b11 == 2) {
            int C2 = this.f3863a.C();
            X(C2);
            int d11 = this.f3863a.d() + C2;
            do {
                wVar.s(this.f3863a.s());
            } while (this.f3863a.d() < d11);
        } else if (b11 != 5) {
            throw b0.d();
        } else {
            do {
                wVar.s(this.f3863a.s());
                if (this.f3863a.e()) {
                    return;
                }
                B2 = this.f3863a.B();
            } while (B2 == this.f3864b);
            this.f3866d = B2;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int F() {
        W(0);
        return this.f3863a.t();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.f1
    public <T> void G(List<T> list, g1<T> g1Var, p pVar) {
        int B;
        if (t1.b(this.f3864b) != 3) {
            throw b0.d();
        }
        int i10 = this.f3864b;
        do {
            list.add(S(g1Var, pVar));
            if (this.f3863a.e() || this.f3866d != 0) {
                return;
            }
            B = this.f3863a.B();
        } while (B == i10);
        this.f3866d = B;
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public boolean H() {
        int i10;
        if (this.f3863a.e() || (i10 = this.f3864b) == this.f3865c) {
            return false;
        }
        return this.f3863a.E(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int I() {
        W(5);
        return this.f3863a.v();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void J(List<h> list) {
        int B;
        if (t1.b(this.f3864b) != 2) {
            throw b0.d();
        }
        do {
            list.add(D());
            if (this.f3863a.e()) {
                return;
            }
            B = this.f3863a.B();
        } while (B == this.f3864b);
        this.f3866d = B;
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void K(List<Double> list) {
        int B;
        int B2;
        if (!(list instanceof m)) {
            int b10 = t1.b(this.f3864b);
            if (b10 == 1) {
                do {
                    list.add(Double.valueOf(this.f3863a.o()));
                    if (this.f3863a.e()) {
                        return;
                    }
                    B = this.f3863a.B();
                } while (B == this.f3864b);
                this.f3866d = B;
                return;
            } else if (b10 != 2) {
                throw b0.d();
            } else {
                int C = this.f3863a.C();
                Y(C);
                int d10 = this.f3863a.d() + C;
                do {
                    list.add(Double.valueOf(this.f3863a.o()));
                } while (this.f3863a.d() < d10);
                return;
            }
        }
        m mVar = (m) list;
        int b11 = t1.b(this.f3864b);
        if (b11 == 1) {
            do {
                mVar.s(this.f3863a.o());
                if (this.f3863a.e()) {
                    return;
                }
                B2 = this.f3863a.B();
            } while (B2 == this.f3864b);
            this.f3866d = B2;
        } else if (b11 != 2) {
            throw b0.d();
        } else {
            int C2 = this.f3863a.C();
            Y(C2);
            int d11 = this.f3863a.d() + C2;
            do {
                mVar.s(this.f3863a.o());
            } while (this.f3863a.d() < d11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.f1
    public <T> void L(List<T> list, g1<T> g1Var, p pVar) {
        int B;
        if (t1.b(this.f3864b) != 2) {
            throw b0.d();
        }
        int i10 = this.f3864b;
        do {
            list.add(T(g1Var, pVar));
            if (this.f3863a.e() || this.f3866d != 0) {
                return;
            }
            B = this.f3863a.B();
        } while (B == i10);
        this.f3866d = B;
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public long M() {
        W(0);
        return this.f3863a.u();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public String N() {
        W(2);
        return this.f3863a.A();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void O(List<Long> list) {
        int B;
        int B2;
        if (!(list instanceof i0)) {
            int b10 = t1.b(this.f3864b);
            if (b10 == 1) {
                do {
                    list.add(Long.valueOf(this.f3863a.r()));
                    if (this.f3863a.e()) {
                        return;
                    }
                    B = this.f3863a.B();
                } while (B == this.f3864b);
                this.f3866d = B;
                return;
            } else if (b10 != 2) {
                throw b0.d();
            } else {
                int C = this.f3863a.C();
                Y(C);
                int d10 = this.f3863a.d() + C;
                do {
                    list.add(Long.valueOf(this.f3863a.r()));
                } while (this.f3863a.d() < d10);
                return;
            }
        }
        i0 i0Var = (i0) list;
        int b11 = t1.b(this.f3864b);
        if (b11 == 1) {
            do {
                i0Var.u(this.f3863a.r());
                if (this.f3863a.e()) {
                    return;
                }
                B2 = this.f3863a.B();
            } while (B2 == this.f3864b);
            this.f3866d = B2;
        } else if (b11 != 2) {
            throw b0.d();
        } else {
            int C2 = this.f3863a.C();
            Y(C2);
            int d11 = this.f3863a.d() + C2;
            do {
                i0Var.u(this.f3863a.r());
            } while (this.f3863a.d() < d11);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public <T> T P(g1<T> g1Var, p pVar) {
        W(3);
        return (T) S(g1Var, pVar);
    }

    public void U(List<String> list, boolean z9) {
        int B;
        int B2;
        if (t1.b(this.f3864b) != 2) {
            throw b0.d();
        }
        if (!(list instanceof g0) || z9) {
            do {
                list.add(z9 ? N() : z());
                if (this.f3863a.e()) {
                    return;
                }
                B = this.f3863a.B();
            } while (B == this.f3864b);
            this.f3866d = B;
            return;
        }
        g0 g0Var = (g0) list;
        do {
            g0Var.j(D());
            if (this.f3863a.e()) {
                return;
            }
            B2 = this.f3863a.B();
        } while (B2 == this.f3864b);
        this.f3866d = B2;
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public <T> T a(g1<T> g1Var, p pVar) {
        W(2);
        return (T) T(g1Var, pVar);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void b(List<Integer> list) {
        int B;
        int d10;
        int B2;
        if (list instanceof z) {
            z zVar = (z) list;
            int b10 = t1.b(this.f3864b);
            if (b10 == 0) {
                do {
                    zVar.s(this.f3863a.x());
                    if (this.f3863a.e()) {
                        return;
                    }
                    B2 = this.f3863a.B();
                } while (B2 == this.f3864b);
                this.f3866d = B2;
                return;
            } else if (b10 != 2) {
                throw b0.d();
            } else {
                d10 = this.f3863a.d() + this.f3863a.C();
                do {
                    zVar.s(this.f3863a.x());
                } while (this.f3863a.d() < d10);
            }
        } else {
            int b11 = t1.b(this.f3864b);
            if (b11 == 0) {
                do {
                    list.add(Integer.valueOf(this.f3863a.x()));
                    if (this.f3863a.e()) {
                        return;
                    }
                    B = this.f3863a.B();
                } while (B == this.f3864b);
                this.f3866d = B;
                return;
            } else if (b11 != 2) {
                throw b0.d();
            } else {
                d10 = this.f3863a.d() + this.f3863a.C();
                do {
                    list.add(Integer.valueOf(this.f3863a.x()));
                } while (this.f3863a.d() < d10);
            }
        }
        V(d10);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public long c() {
        W(0);
        return this.f3863a.D();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public long d() {
        W(1);
        return this.f3863a.r();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public <T> T e(Class<T> cls, p pVar) {
        W(2);
        return (T) T(c1.a().d(cls), pVar);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void f(List<Integer> list) {
        int B;
        int B2;
        if (!(list instanceof z)) {
            int b10 = t1.b(this.f3864b);
            if (b10 == 2) {
                int C = this.f3863a.C();
                X(C);
                int d10 = this.f3863a.d() + C;
                do {
                    list.add(Integer.valueOf(this.f3863a.v()));
                } while (this.f3863a.d() < d10);
                return;
            } else if (b10 != 5) {
                throw b0.d();
            } else {
                do {
                    list.add(Integer.valueOf(this.f3863a.v()));
                    if (this.f3863a.e()) {
                        return;
                    }
                    B = this.f3863a.B();
                } while (B == this.f3864b);
                this.f3866d = B;
                return;
            }
        }
        z zVar = (z) list;
        int b11 = t1.b(this.f3864b);
        if (b11 == 2) {
            int C2 = this.f3863a.C();
            X(C2);
            int d11 = this.f3863a.d() + C2;
            do {
                zVar.s(this.f3863a.v());
            } while (this.f3863a.d() < d11);
        } else if (b11 != 5) {
            throw b0.d();
        } else {
            do {
                zVar.s(this.f3863a.v());
                if (this.f3863a.e()) {
                    return;
                }
                B2 = this.f3863a.B();
            } while (B2 == this.f3864b);
            this.f3866d = B2;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void g(List<Long> list) {
        int B;
        int d10;
        int B2;
        if (list instanceof i0) {
            i0 i0Var = (i0) list;
            int b10 = t1.b(this.f3864b);
            if (b10 == 0) {
                do {
                    i0Var.u(this.f3863a.y());
                    if (this.f3863a.e()) {
                        return;
                    }
                    B2 = this.f3863a.B();
                } while (B2 == this.f3864b);
                this.f3866d = B2;
                return;
            } else if (b10 != 2) {
                throw b0.d();
            } else {
                d10 = this.f3863a.d() + this.f3863a.C();
                do {
                    i0Var.u(this.f3863a.y());
                } while (this.f3863a.d() < d10);
            }
        } else {
            int b11 = t1.b(this.f3864b);
            if (b11 == 0) {
                do {
                    list.add(Long.valueOf(this.f3863a.y()));
                    if (this.f3863a.e()) {
                        return;
                    }
                    B = this.f3863a.B();
                } while (B == this.f3864b);
                this.f3866d = B;
                return;
            } else if (b11 != 2) {
                throw b0.d();
            } else {
                d10 = this.f3863a.d() + this.f3863a.C();
                do {
                    list.add(Long.valueOf(this.f3863a.y()));
                } while (this.f3863a.d() < d10);
            }
        }
        V(d10);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int h() {
        return this.f3864b;
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void i(List<Integer> list) {
        int B;
        int d10;
        int B2;
        if (list instanceof z) {
            z zVar = (z) list;
            int b10 = t1.b(this.f3864b);
            if (b10 == 0) {
                do {
                    zVar.s(this.f3863a.C());
                    if (this.f3863a.e()) {
                        return;
                    }
                    B2 = this.f3863a.B();
                } while (B2 == this.f3864b);
                this.f3866d = B2;
                return;
            } else if (b10 != 2) {
                throw b0.d();
            } else {
                d10 = this.f3863a.d() + this.f3863a.C();
                do {
                    zVar.s(this.f3863a.C());
                } while (this.f3863a.d() < d10);
            }
        } else {
            int b11 = t1.b(this.f3864b);
            if (b11 == 0) {
                do {
                    list.add(Integer.valueOf(this.f3863a.C()));
                    if (this.f3863a.e()) {
                        return;
                    }
                    B = this.f3863a.B();
                } while (B == this.f3864b);
                this.f3866d = B;
                return;
            } else if (b11 != 2) {
                throw b0.d();
            } else {
                d10 = this.f3863a.d() + this.f3863a.C();
                do {
                    list.add(Integer.valueOf(this.f3863a.C()));
                } while (this.f3863a.d() < d10);
            }
        }
        V(d10);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int j() {
        W(5);
        return this.f3863a.q();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public boolean k() {
        W(0);
        return this.f3863a.m();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public long l() {
        W(1);
        return this.f3863a.w();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void m(List<Long> list) {
        int B;
        int d10;
        int B2;
        if (list instanceof i0) {
            i0 i0Var = (i0) list;
            int b10 = t1.b(this.f3864b);
            if (b10 == 0) {
                do {
                    i0Var.u(this.f3863a.D());
                    if (this.f3863a.e()) {
                        return;
                    }
                    B2 = this.f3863a.B();
                } while (B2 == this.f3864b);
                this.f3866d = B2;
                return;
            } else if (b10 != 2) {
                throw b0.d();
            } else {
                d10 = this.f3863a.d() + this.f3863a.C();
                do {
                    i0Var.u(this.f3863a.D());
                } while (this.f3863a.d() < d10);
            }
        } else {
            int b11 = t1.b(this.f3864b);
            if (b11 == 0) {
                do {
                    list.add(Long.valueOf(this.f3863a.D()));
                    if (this.f3863a.e()) {
                        return;
                    }
                    B = this.f3863a.B();
                } while (B == this.f3864b);
                this.f3866d = B;
                return;
            } else if (b11 != 2) {
                throw b0.d();
            } else {
                d10 = this.f3863a.d() + this.f3863a.C();
                do {
                    list.add(Long.valueOf(this.f3863a.D()));
                } while (this.f3863a.d() < d10);
            }
        }
        V(d10);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public <T> T n(Class<T> cls, p pVar) {
        W(3);
        return (T) S(c1.a().d(cls), pVar);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int o() {
        W(0);
        return this.f3863a.C();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void p(List<Long> list) {
        int B;
        int d10;
        int B2;
        if (list instanceof i0) {
            i0 i0Var = (i0) list;
            int b10 = t1.b(this.f3864b);
            if (b10 == 0) {
                do {
                    i0Var.u(this.f3863a.u());
                    if (this.f3863a.e()) {
                        return;
                    }
                    B2 = this.f3863a.B();
                } while (B2 == this.f3864b);
                this.f3866d = B2;
                return;
            } else if (b10 != 2) {
                throw b0.d();
            } else {
                d10 = this.f3863a.d() + this.f3863a.C();
                do {
                    i0Var.u(this.f3863a.u());
                } while (this.f3863a.d() < d10);
            }
        } else {
            int b11 = t1.b(this.f3864b);
            if (b11 == 0) {
                do {
                    list.add(Long.valueOf(this.f3863a.u()));
                    if (this.f3863a.e()) {
                        return;
                    }
                    B = this.f3863a.B();
                } while (B == this.f3864b);
                this.f3866d = B;
                return;
            } else if (b11 != 2) {
                throw b0.d();
            } else {
                d10 = this.f3863a.d() + this.f3863a.C();
                do {
                    list.add(Long.valueOf(this.f3863a.u()));
                } while (this.f3863a.d() < d10);
            }
        }
        V(d10);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void q(List<Long> list) {
        int B;
        int B2;
        if (!(list instanceof i0)) {
            int b10 = t1.b(this.f3864b);
            if (b10 == 1) {
                do {
                    list.add(Long.valueOf(this.f3863a.w()));
                    if (this.f3863a.e()) {
                        return;
                    }
                    B = this.f3863a.B();
                } while (B == this.f3864b);
                this.f3866d = B;
                return;
            } else if (b10 != 2) {
                throw b0.d();
            } else {
                int C = this.f3863a.C();
                Y(C);
                int d10 = this.f3863a.d() + C;
                do {
                    list.add(Long.valueOf(this.f3863a.w()));
                } while (this.f3863a.d() < d10);
                return;
            }
        }
        i0 i0Var = (i0) list;
        int b11 = t1.b(this.f3864b);
        if (b11 == 1) {
            do {
                i0Var.u(this.f3863a.w());
                if (this.f3863a.e()) {
                    return;
                }
                B2 = this.f3863a.B();
            } while (B2 == this.f3864b);
            this.f3866d = B2;
        } else if (b11 != 2) {
            throw b0.d();
        } else {
            int C2 = this.f3863a.C();
            Y(C2);
            int d11 = this.f3863a.d() + C2;
            do {
                i0Var.u(this.f3863a.w());
            } while (this.f3863a.d() < d11);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void r(List<Integer> list) {
        int B;
        int d10;
        int B2;
        if (list instanceof z) {
            z zVar = (z) list;
            int b10 = t1.b(this.f3864b);
            if (b10 == 0) {
                do {
                    zVar.s(this.f3863a.t());
                    if (this.f3863a.e()) {
                        return;
                    }
                    B2 = this.f3863a.B();
                } while (B2 == this.f3864b);
                this.f3866d = B2;
                return;
            } else if (b10 != 2) {
                throw b0.d();
            } else {
                d10 = this.f3863a.d() + this.f3863a.C();
                do {
                    zVar.s(this.f3863a.t());
                } while (this.f3863a.d() < d10);
            }
        } else {
            int b11 = t1.b(this.f3864b);
            if (b11 == 0) {
                do {
                    list.add(Integer.valueOf(this.f3863a.t()));
                    if (this.f3863a.e()) {
                        return;
                    }
                    B = this.f3863a.B();
                } while (B == this.f3864b);
                this.f3866d = B;
                return;
            } else if (b11 != 2) {
                throw b0.d();
            } else {
                d10 = this.f3863a.d() + this.f3863a.C();
                do {
                    list.add(Integer.valueOf(this.f3863a.t()));
                } while (this.f3863a.d() < d10);
            }
        }
        V(d10);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public double readDouble() {
        W(1);
        return this.f3863a.o();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public float readFloat() {
        W(5);
        return this.f3863a.s();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void s(List<Integer> list) {
        int B;
        int d10;
        int B2;
        if (list instanceof z) {
            z zVar = (z) list;
            int b10 = t1.b(this.f3864b);
            if (b10 == 0) {
                do {
                    zVar.s(this.f3863a.p());
                    if (this.f3863a.e()) {
                        return;
                    }
                    B2 = this.f3863a.B();
                } while (B2 == this.f3864b);
                this.f3866d = B2;
                return;
            } else if (b10 != 2) {
                throw b0.d();
            } else {
                d10 = this.f3863a.d() + this.f3863a.C();
                do {
                    zVar.s(this.f3863a.p());
                } while (this.f3863a.d() < d10);
            }
        } else {
            int b11 = t1.b(this.f3864b);
            if (b11 == 0) {
                do {
                    list.add(Integer.valueOf(this.f3863a.p()));
                    if (this.f3863a.e()) {
                        return;
                    }
                    B = this.f3863a.B();
                } while (B == this.f3864b);
                this.f3866d = B;
                return;
            } else if (b11 != 2) {
                throw b0.d();
            } else {
                d10 = this.f3863a.d() + this.f3863a.C();
                do {
                    list.add(Integer.valueOf(this.f3863a.p()));
                } while (this.f3863a.d() < d10);
            }
        }
        V(d10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.f1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <K, V> void t(Map<K, V> map, k0.a<K, V> aVar, p pVar) {
        W(2);
        int l10 = this.f3863a.l(this.f3863a.C());
        Object obj = aVar.f3909b;
        Object obj2 = aVar.f3911d;
        while (true) {
            try {
                int A = A();
                if (A == Integer.MAX_VALUE || this.f3863a.e()) {
                    break;
                } else if (A == 1) {
                    obj = R(aVar.f3908a, null, null);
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
                    obj2 = R(aVar.f3910c, aVar.f3911d.getClass(), pVar);
                }
            } finally {
                this.f3863a.k(l10);
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int u() {
        W(0);
        return this.f3863a.p();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void v(List<Integer> list) {
        int B;
        int B2;
        if (!(list instanceof z)) {
            int b10 = t1.b(this.f3864b);
            if (b10 == 2) {
                int C = this.f3863a.C();
                X(C);
                int d10 = this.f3863a.d() + C;
                do {
                    list.add(Integer.valueOf(this.f3863a.q()));
                } while (this.f3863a.d() < d10);
                return;
            } else if (b10 != 5) {
                throw b0.d();
            } else {
                do {
                    list.add(Integer.valueOf(this.f3863a.q()));
                    if (this.f3863a.e()) {
                        return;
                    }
                    B = this.f3863a.B();
                } while (B == this.f3864b);
                this.f3866d = B;
                return;
            }
        }
        z zVar = (z) list;
        int b11 = t1.b(this.f3864b);
        if (b11 == 2) {
            int C2 = this.f3863a.C();
            X(C2);
            int d11 = this.f3863a.d() + C2;
            do {
                zVar.s(this.f3863a.q());
            } while (this.f3863a.d() < d11);
        } else if (b11 != 5) {
            throw b0.d();
        } else {
            do {
                zVar.s(this.f3863a.q());
                if (this.f3863a.e()) {
                    return;
                }
                B2 = this.f3863a.B();
            } while (B2 == this.f3864b);
            this.f3866d = B2;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int w() {
        W(0);
        return this.f3863a.x();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public long x() {
        W(0);
        return this.f3863a.y();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void y(List<Boolean> list) {
        int B;
        int d10;
        int B2;
        if (list instanceof f) {
            f fVar = (f) list;
            int b10 = t1.b(this.f3864b);
            if (b10 == 0) {
                do {
                    fVar.u(this.f3863a.m());
                    if (this.f3863a.e()) {
                        return;
                    }
                    B2 = this.f3863a.B();
                } while (B2 == this.f3864b);
                this.f3866d = B2;
                return;
            } else if (b10 != 2) {
                throw b0.d();
            } else {
                d10 = this.f3863a.d() + this.f3863a.C();
                do {
                    fVar.u(this.f3863a.m());
                } while (this.f3863a.d() < d10);
            }
        } else {
            int b11 = t1.b(this.f3864b);
            if (b11 == 0) {
                do {
                    list.add(Boolean.valueOf(this.f3863a.m()));
                    if (this.f3863a.e()) {
                        return;
                    }
                    B = this.f3863a.B();
                } while (B == this.f3864b);
                this.f3866d = B;
                return;
            } else if (b11 != 2) {
                throw b0.d();
            } else {
                d10 = this.f3863a.d() + this.f3863a.C();
                do {
                    list.add(Boolean.valueOf(this.f3863a.m()));
                } while (this.f3863a.d() < d10);
            }
        }
        V(d10);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public String z() {
        W(2);
        return this.f3863a.z();
    }
}
