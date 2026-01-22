package j$.util.stream;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.C0201t;
import j$.util.C0202u;
import j$.util.C0204w;
import j$.util.Optional;
import j$.util.OptionalDouble;
import j$.util.OptionalInt;
import j$.util.OptionalLong;
import j$.util.function.BiConsumer$CC;
import j$.util.function.BiFunction$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleFunction;
import java.util.function.Function;
import java.util.function.IntBinaryOperator;
import java.util.function.IntFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
/* renamed from: j$.util.stream.q  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0152q implements Supplier, BiConsumer, BinaryOperator, Function, DoubleBinaryOperator, ObjDoubleConsumer, DoubleFunction, ToDoubleFunction, IntFunction, Predicate, ToIntFunction, IntBinaryOperator, ObjIntConsumer {
    public final /* synthetic */ int a;

    public /* synthetic */ C0152q(int i) {
        this.a = i;
    }

    @Override // java.util.function.ObjDoubleConsumer
    public void accept(Object obj, double d) {
        ((C0201t) obj).accept(d);
    }

    public /* synthetic */ Predicate and(Predicate predicate) {
        switch (this.a) {
            case 17:
                return Predicate$CC.$default$and(this, predicate);
            case 18:
                return Predicate$CC.$default$and(this, predicate);
            case 19:
                return Predicate$CC.$default$and(this, predicate);
            default:
                return Predicate$CC.$default$and(this, predicate);
        }
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        switch (this.a) {
            case 1:
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            case Barcode.SMS /* 6 */:
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            case Barcode.TEXT /* 7 */:
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            case Barcode.CALENDAR_EVENT /* 11 */:
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            default:
                return BiConsumer$CC.$default$andThen(this, biConsumer);
        }
    }

    @Override // java.util.function.DoubleFunction
    public Object apply(double d) {
        return Double.valueOf(d);
    }

    @Override // java.util.function.DoubleBinaryOperator
    public double applyAsDouble(double d, double d2) {
        switch (this.a) {
            case 8:
                return Math.min(d, d2);
            default:
                return Math.max(d, d2);
        }
    }

    @Override // java.util.function.IntBinaryOperator
    public int applyAsInt(int i, int i2) {
        switch (this.a) {
            case 25:
                return Math.min(i, i2);
            case 28:
                return i + i2;
            default:
                return Math.max(i, i2);
        }
    }

    public /* synthetic */ Function compose(Function function) {
        return Function$CC.$default$compose(this, function);
    }

    @Override // java.util.function.Supplier
    public Object get() {
        switch (this.a) {
            case 0:
                return new C0204w();
            case 4:
                return new HashMap();
            case Barcode.PRODUCT /* 5 */:
                return new LinkedHashSet();
            case Barcode.WIFI /* 9 */:
                return new double[4];
            default:
                return new double[3];
        }
    }

    public /* synthetic */ Predicate negate() {
        switch (this.a) {
            case 17:
                return Predicate$CC.$default$negate(this);
            case 18:
                return Predicate$CC.$default$negate(this);
            case 19:
                return Predicate$CC.$default$negate(this);
            default:
                return Predicate$CC.$default$negate(this);
        }
    }

    public /* synthetic */ Predicate or(Predicate predicate) {
        switch (this.a) {
            case 17:
                return Predicate$CC.$default$or(this, predicate);
            case 18:
                return Predicate$CC.$default$or(this, predicate);
            case 19:
                return Predicate$CC.$default$or(this, predicate);
            default:
                return Predicate$CC.$default$or(this, predicate);
        }
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        switch (this.a) {
            case 17:
                return ((OptionalDouble) obj).c();
            case 18:
                return ((OptionalInt) obj).c();
            case 19:
                return ((OptionalLong) obj).isPresent();
            default:
                return ((Optional) obj).isPresent();
        }
    }

    @Override // java.util.function.ObjIntConsumer
    public void accept(Object obj, int i) {
        ((C0202u) obj).accept(i);
    }

    @Override // java.util.function.IntFunction
    public Object apply(int i) {
        switch (this.a) {
            case 14:
                return new Double[i];
            case 21:
                return new Object[i];
            case 22:
                return new Integer[i];
            default:
                return Integer.valueOf(i);
        }
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 1:
                ((j$.util.q0) obj).a((CharSequence) obj2);
                return;
            case Barcode.SMS /* 6 */:
                ((LinkedHashSet) obj).add(obj2);
                return;
            case Barcode.TEXT /* 7 */:
                ((LinkedHashSet) obj).addAll((LinkedHashSet) obj2);
                return;
            case Barcode.CALENDAR_EVENT /* 11 */:
                ((C0201t) obj).b((C0201t) obj2);
                return;
            default:
                ((C0202u) obj).b((C0202u) obj2);
                return;
        }
    }

    @Override // java.util.function.ToDoubleFunction
    public double applyAsDouble(Object obj) {
        return ((Double) obj).doubleValue();
    }

    @Override // java.util.function.ToIntFunction
    public int applyAsInt(Object obj) {
        return ((Integer) obj).intValue();
    }

    public /* synthetic */ BiFunction andThen(Function function) {
        return BiFunction$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        return ((j$.util.q0) obj).toString();
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public /* synthetic */ Function mo39andThen(Function function) {
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        j$.util.q0 q0Var = (j$.util.q0) obj;
        q0Var.d((j$.util.q0) obj2);
        return q0Var;
    }
}
