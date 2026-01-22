package j$.util.stream;

import j$.util.C0201t;
import j$.util.Objects;
import j$.util.OptionalDouble;
import j$.util.Spliterator;
import j$.util.Spliterators;
import java.util.Iterator;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.IntFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public abstract class G extends AbstractC0073b implements DoubleStream {
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(AbstractC0073b abstractC0073b, int i, int i2) {
        super(abstractC0073b, i);
        this.l = i2;
    }

    @Override // j$.util.stream.AbstractC0073b
    final R0 B(AbstractC0073b abstractC0073b, Spliterator spliterator, boolean z, IntFunction intFunction) {
        return F0.C(abstractC0073b, spliterator, z);
    }

    @Override // j$.util.stream.AbstractC0073b
    final boolean D(Spliterator spliterator, InterfaceC0199z2 interfaceC0199z2) {
        DoubleConsumer c0186x;
        boolean n;
        if (spliterator instanceof j$.util.P) {
            j$.util.P p = (j$.util.P) spliterator;
            if (interfaceC0199z2 instanceof DoubleConsumer) {
                c0186x = (DoubleConsumer) interfaceC0199z2;
            } else if (!AbstractC0090d4.a) {
                Objects.requireNonNull(interfaceC0199z2);
                c0186x = new C0186x(interfaceC0199z2);
            } else {
                AbstractC0090d4.a(AbstractC0073b.class, "using DoubleStream.adapt(Sink<Double> s)");
                throw null;
            }
            do {
                n = interfaceC0199z2.n();
                if (n) {
                    break;
                }
            } while (p.tryAdvance(c0186x));
            return n;
        } else if (AbstractC0090d4.a) {
            AbstractC0090d4.a(AbstractC0073b.class, "using DoubleStream.adapt(Spliterator<Double> s)");
            throw null;
        } else {
            throw new UnsupportedOperationException("DoubleStream.adapt(Spliterator<Double> s)");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final EnumC0170t3 E() {
        return EnumC0170t3.DOUBLE_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final J0 J(long j, IntFunction intFunction) {
        return F0.G(j);
    }

    @Override // j$.util.stream.AbstractC0073b
    final boolean M() {
        switch (this.l) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // j$.util.stream.AbstractC0073b
    final Spliterator Q(AbstractC0073b abstractC0073b, Supplier supplier, boolean z) {
        return new AbstractC0175u3(abstractC0073b, supplier, z);
    }

    @Override // j$.util.stream.DoubleStream
    public final DoubleStream a() {
        int i = E4.a;
        Objects.requireNonNull(null);
        return new G(this, E4.a, 0);
    }

    @Override // j$.util.stream.DoubleStream
    public final OptionalDouble average() {
        double[] dArr = (double[]) collect(new C0152q(9), new C0122k(8), new C0122k(9));
        if (dArr[2] > 0.0d) {
            Set set = Collectors.a;
            double d = dArr[0] + dArr[1];
            double d2 = dArr[dArr.length - 1];
            if (Double.isNaN(d) && Double.isInfinite(d2)) {
                d = d2;
            }
            return OptionalDouble.d(d / dArr[2]);
        }
        return OptionalDouble.a();
    }

    @Override // j$.util.stream.DoubleStream
    public final DoubleStream b() {
        Objects.requireNonNull(null);
        return new B(this, EnumC0165s3.t, 2);
    }

    @Override // j$.util.stream.DoubleStream
    public final Stream boxed() {
        return new A(this, 0, new C0152q(12), 0);
    }

    @Override // j$.util.stream.DoubleStream
    public final DoubleStream c() {
        int i = E4.a;
        Objects.requireNonNull(null);
        return new G(this, E4.b, 0);
    }

    @Override // j$.util.stream.DoubleStream
    public final Object collect(Supplier supplier, ObjDoubleConsumer objDoubleConsumer, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        C0191y c0191y = new C0191y(biConsumer, 0);
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(objDoubleConsumer);
        Objects.requireNonNull(c0191y);
        return x(new N1(EnumC0170t3.DOUBLE_VALUE, c0191y, objDoubleConsumer, supplier, 1));
    }

    @Override // j$.util.stream.DoubleStream
    public final long count() {
        return ((Long) x(new P1(1))).longValue();
    }

    @Override // j$.util.stream.DoubleStream
    public final DoubleStream d() {
        Objects.requireNonNull(null);
        return new B(this, EnumC0165s3.p | EnumC0165s3.n, 0);
    }

    @Override // j$.util.stream.DoubleStream
    public final DoubleStream distinct() {
        return ((AbstractC0159r2) boxed()).distinct().mapToDouble(new C0152q(13));
    }

    @Override // j$.util.stream.DoubleStream
    public final DoubleStream e(C0067a c0067a) {
        Objects.requireNonNull(c0067a);
        return new F(this, EnumC0165s3.p | EnumC0165s3.n | EnumC0165s3.t, c0067a, 0);
    }

    @Override // j$.util.stream.DoubleStream
    public final OptionalDouble findAny() {
        return (OptionalDouble) x(M.d);
    }

    @Override // j$.util.stream.DoubleStream
    public final OptionalDouble findFirst() {
        return (OptionalDouble) x(M.c);
    }

    @Override // j$.util.stream.DoubleStream
    public final void forEach(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        x(new T(doubleConsumer, false));
    }

    @Override // j$.util.stream.DoubleStream
    public final void forEachOrdered(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        x(new T(doubleConsumer, true));
    }

    @Override // j$.util.stream.DoubleStream
    public final boolean h() {
        return ((Boolean) x(F0.P(C0.ALL))).booleanValue();
    }

    @Override // j$.util.stream.DoubleStream
    public final InterfaceC0177v0 i() {
        Objects.requireNonNull(null);
        return new D(this, EnumC0165s3.p | EnumC0165s3.n, 0);
    }

    @Override // j$.util.stream.DoubleStream
    public final DoubleStream limit(long j) {
        if (j >= 0) {
            return K2.e(this, 0L, j);
        }
        throw new IllegalArgumentException(Long.toString(j));
    }

    @Override // j$.util.stream.DoubleStream
    public final boolean m() {
        return ((Boolean) x(F0.P(C0.ANY))).booleanValue();
    }

    @Override // j$.util.stream.DoubleStream
    public final Stream mapToObj(DoubleFunction doubleFunction) {
        Objects.requireNonNull(doubleFunction);
        return new A(this, EnumC0165s3.p | EnumC0165s3.n, doubleFunction, 0);
    }

    @Override // j$.util.stream.DoubleStream
    public final OptionalDouble max() {
        return reduce(new C0152q(15));
    }

    @Override // j$.util.stream.DoubleStream
    public final OptionalDouble min() {
        return reduce(new C0152q(8));
    }

    @Override // j$.util.stream.AbstractC0073b, j$.util.stream.BaseStream
    public final /* bridge */ /* synthetic */ DoubleStream parallel() {
        switch (this.l) {
            case 0:
                parallel();
                return this;
            default:
                parallel();
                return this;
        }
    }

    @Override // j$.util.stream.DoubleStream
    public final DoubleStream peek(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        return new F(this, doubleConsumer);
    }

    @Override // j$.util.stream.DoubleStream
    public final IntStream q() {
        Objects.requireNonNull(null);
        return new C(this, EnumC0165s3.p | EnumC0165s3.n, 0);
    }

    @Override // j$.util.stream.DoubleStream
    public final double reduce(double d, DoubleBinaryOperator doubleBinaryOperator) {
        Objects.requireNonNull(doubleBinaryOperator);
        return ((Double) x(new R1(EnumC0170t3.DOUBLE_VALUE, doubleBinaryOperator, d))).doubleValue();
    }

    @Override // j$.util.stream.AbstractC0073b, j$.util.stream.BaseStream
    public final /* bridge */ /* synthetic */ DoubleStream sequential() {
        switch (this.l) {
            case 0:
                sequential();
                return this;
            default:
                sequential();
                return this;
        }
    }

    @Override // j$.util.stream.DoubleStream
    public final DoubleStream skip(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            if (i == 0) {
                return this;
            }
            return K2.e(this, j, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j));
    }

    @Override // j$.util.stream.DoubleStream
    public final DoubleStream sorted() {
        return new G(this, EnumC0165s3.q | EnumC0165s3.o, 0);
    }

    @Override // j$.util.stream.DoubleStream
    public final double sum() {
        double[] dArr = (double[]) collect(new C0152q(16), new C0122k(10), new C0122k(7));
        Set set = Collectors.a;
        double d = dArr[0] + dArr[1];
        double d2 = dArr[dArr.length - 1];
        if (Double.isNaN(d) && Double.isInfinite(d2)) {
            return d2;
        }
        return d;
    }

    @Override // j$.util.stream.DoubleStream
    public final C0201t summaryStatistics() {
        return (C0201t) collect(new C0122k(23), new C0152q(10), new C0152q(11));
    }

    @Override // j$.util.stream.DoubleStream
    public final double[] toArray() {
        return (double[]) F0.J((L0) A(new C0152q(14))).d();
    }

    @Override // j$.util.stream.BaseStream
    public final BaseStream unordered() {
        if (!H()) {
            return this;
        }
        return new B(this, EnumC0165s3.r, 1);
    }

    @Override // j$.util.stream.DoubleStream
    public final boolean w() {
        return ((Boolean) x(F0.P(C0.NONE))).booleanValue();
    }

    @Override // j$.util.stream.BaseStream
    /* renamed from: iterator */
    public final Iterator<Double> iterator2() {
        return Spliterators.f(spliterator());
    }

    @Override // j$.util.stream.AbstractC0073b, j$.util.stream.BaseStream
    public final j$.util.P spliterator() {
        Spliterator spliterator = super.spliterator();
        if (spliterator instanceof j$.util.P) {
            return (j$.util.P) spliterator;
        }
        if (AbstractC0090d4.a) {
            AbstractC0090d4.a(AbstractC0073b.class, "using DoubleStream.adapt(Spliterator<Double> s)");
            throw null;
        }
        throw new UnsupportedOperationException("DoubleStream.adapt(Spliterator<Double> s)");
    }

    @Override // j$.util.stream.DoubleStream
    public final OptionalDouble reduce(DoubleBinaryOperator doubleBinaryOperator) {
        Objects.requireNonNull(doubleBinaryOperator);
        return (OptionalDouble) x(new L1(EnumC0170t3.DOUBLE_VALUE, doubleBinaryOperator, 1));
    }
}
