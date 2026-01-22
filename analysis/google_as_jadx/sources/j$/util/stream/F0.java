package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.LongConsumer;
import java.util.function.Predicate;
/* loaded from: classes2.dex */
public abstract /* synthetic */ class F0 implements InterfaceC0072a4 {
    private static final C0124k1 a = new Object();
    private static final N0 b = new Object();
    private static final P0 c = new Object();
    private static final L0 d = new Object();
    private static final int[] e = new int[0];
    private static final long[] f = new long[0];
    private static final double[] g = new double[0];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Type inference failed for: r0v1, types: [j$.util.stream.J0, j$.util.stream.k3] */
    /* JADX WARN: Type inference failed for: r0v3, types: [j$.util.stream.J0, j$.util.stream.U0] */
    public static J0 A(long j, IntFunction intFunction) {
        if (j >= 0 && j < 2147483639) {
            return new U0(j, intFunction);
        }
        return new C0126k3();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [j$.util.stream.X0, java.util.function.LongFunction, java.lang.Object] */
    public static R0 B(AbstractC0073b abstractC0073b, Spliterator spliterator, boolean z, IntFunction intFunction) {
        long C = abstractC0073b.C(spliterator);
        if (C >= 0 && spliterator.hasCharacteristics(16384)) {
            if (C < 2147483639) {
                Object[] objArr = (Object[]) intFunction.apply((int) C);
                new C1(spliterator, abstractC0073b, objArr).invoke();
                return new U0(objArr);
            }
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        ?? obj = new Object();
        obj.a = intFunction;
        R0 r0 = (R0) new Y0(abstractC0073b, spliterator, obj, new C0122k(21)).invoke();
        if (z) {
            return I(r0, intFunction);
        }
        return r0;
    }

    public static L0 C(AbstractC0073b abstractC0073b, Spliterator spliterator, boolean z) {
        long C = abstractC0073b.C(spliterator);
        if (C >= 0 && spliterator.hasCharacteristics(16384)) {
            if (C < 2147483639) {
                double[] dArr = new double[(int) C];
                new C0198z1(spliterator, abstractC0073b, dArr).invoke();
                return new C0093e1(dArr);
            }
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        L0 l0 = (L0) new Y0(abstractC0073b, spliterator, new C0122k(15), new C0122k(16)).invoke();
        if (z) {
            return J(l0);
        }
        return l0;
    }

    public static N0 D(AbstractC0073b abstractC0073b, Spliterator spliterator, boolean z) {
        long C = abstractC0073b.C(spliterator);
        if (C >= 0 && spliterator.hasCharacteristics(16384)) {
            if (C < 2147483639) {
                int[] iArr = new int[(int) C];
                new A1(spliterator, abstractC0073b, iArr).invoke();
                return new C0139n1(iArr);
            }
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        N0 n0 = (N0) new Y0(abstractC0073b, spliterator, new C0122k(17), new C0122k(18)).invoke();
        if (z) {
            return K(n0);
        }
        return n0;
    }

    public static P0 E(AbstractC0073b abstractC0073b, Spliterator spliterator, boolean z) {
        long C = abstractC0073b.C(spliterator);
        if (C >= 0 && spliterator.hasCharacteristics(16384)) {
            if (C < 2147483639) {
                long[] jArr = new long[(int) C];
                new B1(spliterator, abstractC0073b, jArr).invoke();
                return new C0183w1(jArr);
            }
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        P0 p0 = (P0) new Y0(abstractC0073b, spliterator, new C0122k(19), new C0122k(20)).invoke();
        if (z) {
            return L(p0);
        }
        return p0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static T0 F(EnumC0170t3 enumC0170t3, R0 r0, R0 r02) {
        int i = S0.a[enumC0170t3.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new T0((L0) r0, (L0) r02);
                    }
                    throw new IllegalStateException("Unknown shape ".concat(String.valueOf(enumC0170t3)));
                }
                return new T0((P0) r0, (P0) r02);
            }
            return new T0((N0) r0, (N0) r02);
        }
        return new T0(r0, r02);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Type inference failed for: r0v1, types: [j$.util.stream.j3, j$.util.stream.G0] */
    /* JADX WARN: Type inference failed for: r0v3, types: [j$.util.stream.G0, j$.util.stream.e1] */
    public static G0 G(long j) {
        if (j >= 0 && j < 2147483639) {
            return new C0093e1(j);
        }
        return new AbstractC0121j3();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static AbstractC0129l1 H(EnumC0170t3 enumC0170t3) {
        int i = S0.a[enumC0170t3.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return (AbstractC0129l1) d;
                    }
                    throw new IllegalStateException("Unknown shape ".concat(String.valueOf(enumC0170t3)));
                }
                return (AbstractC0129l1) c;
            }
            return (AbstractC0129l1) b;
        }
        return a;
    }

    public static R0 I(R0 r0, IntFunction intFunction) {
        if (r0.r() > 0) {
            long count = r0.count();
            if (count < 2147483639) {
                Object[] objArr = (Object[]) intFunction.apply((int) count);
                new H1(r0, objArr, 1).invoke();
                return new U0(objArr);
            }
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        return r0;
    }

    public static L0 J(L0 l0) {
        if (l0.r() > 0) {
            long count = l0.count();
            if (count < 2147483639) {
                double[] dArr = new double[(int) count];
                new H1(l0, dArr, 0).invoke();
                return new C0093e1(dArr);
            }
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        return l0;
    }

    public static N0 K(N0 n0) {
        if (n0.r() > 0) {
            long count = n0.count();
            if (count < 2147483639) {
                int[] iArr = new int[(int) count];
                new H1(n0, iArr, 0).invoke();
                return new C0139n1(iArr);
            }
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        return n0;
    }

    public static P0 L(P0 p0) {
        if (p0.r() > 0) {
            long count = p0.count();
            if (count < 2147483639) {
                long[] jArr = new long[(int) count];
                new H1(p0, jArr, 0).invoke();
                return new C0183w1(jArr);
            }
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        return p0;
    }

    public static C0137n M(Function function) {
        C0137n c0137n = new C0137n();
        c0137n.b = function;
        return c0137n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Type inference failed for: r0v1, types: [j$.util.stream.H0, j$.util.stream.j3] */
    /* JADX WARN: Type inference failed for: r0v3, types: [j$.util.stream.H0, j$.util.stream.n1] */
    public static H0 N(long j) {
        if (j >= 0 && j < 2147483639) {
            return new C0139n1(j);
        }
        return new AbstractC0121j3();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Type inference failed for: r0v1, types: [j$.util.stream.I0, j$.util.stream.j3] */
    /* JADX WARN: Type inference failed for: r0v3, types: [j$.util.stream.I0, j$.util.stream.w1] */
    public static I0 O(long j) {
        if (j >= 0 && j < 2147483639) {
            return new C0183w1(j);
        }
        return new AbstractC0121j3();
    }

    public static D0 P(C0 c0) {
        Objects.requireNonNull(null);
        Objects.requireNonNull(c0);
        return new D0(EnumC0170t3.DOUBLE_VALUE, c0, new C0182w0(c0, 1));
    }

    public static D0 Q(C0 c0, IntPredicate intPredicate) {
        Objects.requireNonNull(intPredicate);
        Objects.requireNonNull(c0);
        return new D0(EnumC0170t3.INT_VALUE, c0, new C0127l(2, c0, intPredicate));
    }

    public static D0 R(C0 c0) {
        Objects.requireNonNull(null);
        Objects.requireNonNull(c0);
        return new D0(EnumC0170t3.LONG_VALUE, c0, new C0182w0(c0, 0));
    }

    public static D0 S(C0 c0, Predicate predicate) {
        Objects.requireNonNull(predicate);
        Objects.requireNonNull(c0);
        return new D0(EnumC0170t3.REFERENCE, c0, new C0127l(3, c0, predicate));
    }

    public static void a() {
        throw new IllegalStateException("called wrong accept method");
    }

    public static void e(InterfaceC0184w2 interfaceC0184w2, Double d2) {
        if (!AbstractC0090d4.a) {
            interfaceC0184w2.accept(d2.doubleValue());
        } else {
            AbstractC0090d4.a(interfaceC0184w2.getClass(), "{0} calling Sink.OfDouble.accept(Double)");
            throw null;
        }
    }

    public static void g(InterfaceC0189x2 interfaceC0189x2, Integer num) {
        if (!AbstractC0090d4.a) {
            interfaceC0189x2.accept(num.intValue());
        } else {
            AbstractC0090d4.a(interfaceC0189x2.getClass(), "{0} calling Sink.OfInt.accept(Integer)");
            throw null;
        }
    }

    public static void i(InterfaceC0194y2 interfaceC0194y2, Long l) {
        if (!AbstractC0090d4.a) {
            interfaceC0194y2.accept(l.longValue());
        } else {
            AbstractC0090d4.a(interfaceC0194y2.getClass(), "{0} calling Sink.OfLong.accept(Long)");
            throw null;
        }
    }

    public static void k() {
        throw new IllegalStateException("called wrong accept method");
    }

    public static void l() {
        throw new IllegalStateException("called wrong accept method");
    }

    public static Object[] m(Q0 q0, IntFunction intFunction) {
        if (!AbstractC0090d4.a) {
            if (q0.count() < 2147483639) {
                Object[] objArr = (Object[]) intFunction.apply((int) q0.count());
                q0.i(objArr, 0);
                return objArr;
            }
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        AbstractC0090d4.a(q0.getClass(), "{0} calling Node.OfPrimitive.asArray");
        throw null;
    }

    public static void n(L0 l0, Double[] dArr, int i) {
        if (!AbstractC0090d4.a) {
            double[] dArr2 = (double[]) l0.d();
            for (int i2 = 0; i2 < dArr2.length; i2++) {
                dArr[i + i2] = Double.valueOf(dArr2[i2]);
            }
            return;
        }
        AbstractC0090d4.a(l0.getClass(), "{0} calling Node.OfDouble.copyInto(Double[], int)");
        throw null;
    }

    public static void o(N0 n0, Integer[] numArr, int i) {
        if (!AbstractC0090d4.a) {
            int[] iArr = (int[]) n0.d();
            for (int i2 = 0; i2 < iArr.length; i2++) {
                numArr[i + i2] = Integer.valueOf(iArr[i2]);
            }
            return;
        }
        AbstractC0090d4.a(n0.getClass(), "{0} calling Node.OfInt.copyInto(Integer[], int)");
        throw null;
    }

    public static void p(P0 p0, Long[] lArr, int i) {
        if (!AbstractC0090d4.a) {
            long[] jArr = (long[]) p0.d();
            for (int i2 = 0; i2 < jArr.length; i2++) {
                lArr[i + i2] = Long.valueOf(jArr[i2]);
            }
            return;
        }
        AbstractC0090d4.a(p0.getClass(), "{0} calling Node.OfInt.copyInto(Long[], int)");
        throw null;
    }

    public static void q(L0 l0, Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            l0.e((DoubleConsumer) consumer);
        } else if (!AbstractC0090d4.a) {
            ((j$.util.P) l0.spliterator()).forEachRemaining(consumer);
        } else {
            AbstractC0090d4.a(l0.getClass(), "{0} calling Node.OfLong.forEachRemaining(Consumer)");
            throw null;
        }
    }

    public static void r(N0 n0, Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            n0.e((IntConsumer) consumer);
        } else if (!AbstractC0090d4.a) {
            ((Spliterator.OfInt) n0.spliterator()).forEachRemaining(consumer);
        } else {
            AbstractC0090d4.a(n0.getClass(), "{0} calling Node.OfInt.forEachRemaining(Consumer)");
            throw null;
        }
    }

    public static void s(P0 p0, Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            p0.e((LongConsumer) consumer);
        } else if (!AbstractC0090d4.a) {
            ((j$.util.W) p0.spliterator()).forEachRemaining(consumer);
        } else {
            AbstractC0090d4.a(p0.getClass(), "{0} calling Node.OfLong.forEachRemaining(Consumer)");
            throw null;
        }
    }

    public static L0 t(L0 l0, long j, long j2) {
        if (j == 0 && j2 == l0.count()) {
            return l0;
        }
        long j3 = j2 - j;
        j$.util.P p = (j$.util.P) l0.spliterator();
        G0 G = G(j3);
        G.l(j3);
        for (int i = 0; i < j && p.tryAdvance((DoubleConsumer) new K0(0)); i++) {
        }
        if (j2 == l0.count()) {
            p.forEachRemaining((DoubleConsumer) G);
        } else {
            for (int i2 = 0; i2 < j3 && p.tryAdvance((DoubleConsumer) G); i2++) {
            }
        }
        G.k();
        return G.a();
    }

    public static N0 u(N0 n0, long j, long j2) {
        if (j == 0 && j2 == n0.count()) {
            return n0;
        }
        long j3 = j2 - j;
        Spliterator.OfInt ofInt = (Spliterator.OfInt) n0.spliterator();
        H0 N = N(j3);
        N.l(j3);
        for (int i = 0; i < j && ofInt.tryAdvance((IntConsumer) new M0(0)); i++) {
        }
        if (j2 == n0.count()) {
            ofInt.forEachRemaining((IntConsumer) N);
        } else {
            for (int i2 = 0; i2 < j3 && ofInt.tryAdvance((IntConsumer) N); i2++) {
            }
        }
        N.k();
        return N.a();
    }

    public static P0 v(P0 p0, long j, long j2) {
        if (j == 0 && j2 == p0.count()) {
            return p0;
        }
        long j3 = j2 - j;
        j$.util.W w = (j$.util.W) p0.spliterator();
        I0 O = O(j3);
        O.l(j3);
        for (int i = 0; i < j && w.tryAdvance((LongConsumer) new O0(0)); i++) {
        }
        if (j2 == p0.count()) {
            w.forEachRemaining((LongConsumer) O);
        } else {
            for (int i2 = 0; i2 < j3 && w.tryAdvance((LongConsumer) O); i2++) {
            }
        }
        O.k();
        return O.a();
    }

    public static R0 w(R0 r0, long j, long j2, IntFunction intFunction) {
        if (j == 0 && j2 == r0.count()) {
            return r0;
        }
        Spliterator spliterator = r0.spliterator();
        long j3 = j2 - j;
        J0 A = A(j3, intFunction);
        A.l(j3);
        for (int i = 0; i < j && spliterator.tryAdvance(new C0080c0(14)); i++) {
        }
        if (j2 == r0.count()) {
            spliterator.forEachRemaining(A);
        } else {
            for (int i2 = 0; i2 < j3 && spliterator.tryAdvance(A); i2++) {
            }
        }
        A.k();
        return A.a();
    }

    public abstract InterfaceC0088d2 T();

    @Override // j$.util.stream.InterfaceC0072a4
    public Object b(AbstractC0073b abstractC0073b, Spliterator spliterator) {
        InterfaceC0088d2 T = T();
        abstractC0073b.R(spliterator, T);
        return T.get();
    }

    @Override // j$.util.stream.InterfaceC0072a4
    public Object c(AbstractC0073b abstractC0073b, Spliterator spliterator) {
        return ((InterfaceC0088d2) new C0125k2(this, abstractC0073b, spliterator).invoke()).get();
    }

    @Override // j$.util.stream.InterfaceC0072a4
    public /* synthetic */ int d() {
        return 0;
    }
}
