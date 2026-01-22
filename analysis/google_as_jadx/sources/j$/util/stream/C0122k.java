package j$.util.stream;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.C0201t;
import j$.util.C0202u;
import j$.util.Map;
import j$.util.Objects;
import j$.util.function.BiConsumer$CC;
import j$.util.function.BiFunction$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.LongFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;
/* renamed from: j$.util.stream.k  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0122k implements BinaryOperator, Function, BiConsumer, ObjDoubleConsumer, Supplier, LongFunction, IntFunction {
    public final /* synthetic */ int a;

    public /* synthetic */ C0122k(int i) {
        this.a = i;
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        switch (this.a) {
            case Barcode.TEXT /* 7 */:
                double[] dArr = (double[]) obj;
                double[] dArr2 = (double[]) obj2;
                Collectors.a(dArr, dArr2[0]);
                Collectors.a(dArr, dArr2[1]);
                dArr[2] = dArr[2] + dArr2[2];
                return;
            case Barcode.WIFI /* 9 */:
                double[] dArr3 = (double[]) obj;
                double[] dArr4 = (double[]) obj2;
                Collectors.a(dArr3, dArr4[0]);
                Collectors.a(dArr3, dArr4[1]);
                dArr3[2] = dArr3[2] + dArr4[2];
                dArr3[3] = dArr3[3] + dArr4[3];
                return;
            case 24:
                ((Collection) obj).add(obj2);
                return;
            case 26:
                ((List) obj).add(obj2);
                return;
            default:
                ((Set) obj).add(obj2);
                return;
        }
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        switch (this.a) {
            case Barcode.TEXT /* 7 */:
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            case Barcode.WIFI /* 9 */:
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            case 24:
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            case 26:
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            default:
                return BiConsumer$CC.$default$andThen(this, biConsumer);
        }
    }

    @Override // java.util.function.LongFunction
    public Object apply(long j) {
        switch (this.a) {
            case 15:
                return F0.G(j);
            case 16:
            default:
                return F0.O(j);
            case 17:
                return F0.N(j);
        }
    }

    public /* synthetic */ Function compose(Function function) {
        switch (this.a) {
            case 3:
                return Function$CC.$default$compose(this, function);
            default:
                return Function$CC.$default$compose(this, function);
        }
    }

    @Override // java.util.function.Supplier
    public Object get() {
        switch (this.a) {
            case Barcode.CALENDAR_EVENT /* 11 */:
                return new Object();
            case Barcode.DRIVER_LICENSE /* 12 */:
                return new Object();
            case Barcode.BOARDING_PASS /* 13 */:
                return new Object();
            case 14:
                return new Object();
            case 23:
                return new C0201t();
            case 25:
                return new ArrayList();
            case 27:
                return new C0202u();
            default:
                return new HashSet();
        }
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        switch (this.a) {
            case 3:
                Set set = Collectors.a;
                return j$.desugar.sun.nio.fs.g.b(((List) obj).toArray());
            default:
                Set set2 = Collectors.a;
                return obj;
        }
    }

    @Override // java.util.function.IntFunction
    public Object apply(int i) {
        return new Object[i];
    }

    public /* synthetic */ BiFunction andThen(Function function) {
        switch (this.a) {
            case 0:
                return BiFunction$CC.$default$andThen(this, function);
            case 1:
                return BiFunction$CC.$default$andThen(this, function);
            case 2:
                return BiFunction$CC.$default$andThen(this, function);
            case 4:
                return BiFunction$CC.$default$andThen(this, function);
            case Barcode.SMS /* 6 */:
                return BiFunction$CC.$default$andThen(this, function);
            case 16:
                return BiFunction$CC.$default$andThen(this, function);
            case 18:
                return BiFunction$CC.$default$andThen(this, function);
            case 20:
                return BiFunction$CC.$default$andThen(this, function);
            default:
                return BiFunction$CC.$default$andThen(this, function);
        }
    }

    @Override // java.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map map = (Map) obj;
                Set set = Collectors.a;
                for (Map.Entry entry : ((Map) obj2).entrySet()) {
                    Object key = entry.getKey();
                    Object requireNonNull = Objects.requireNonNull(entry.getValue());
                    Object putIfAbsent = Map.EL.putIfAbsent(map, key, requireNonNull);
                    if (putIfAbsent != null) {
                        throw new IllegalStateException(String.format("Duplicate key %s (attempted merging values %s and %s)", key, putIfAbsent, requireNonNull));
                    }
                }
                return map;
            case 1:
                Collection collection = (Collection) obj;
                Set set2 = Collectors.a;
                collection.addAll((Collection) obj2);
                return collection;
            case 2:
                List list = (List) obj;
                Set set3 = Collectors.a;
                list.addAll((List) obj2);
                return list;
            case 4:
                List list2 = (List) obj;
                Set set4 = Collectors.a;
                list2.addAll((List) obj2);
                return list2;
            case Barcode.SMS /* 6 */:
                Set set5 = (Set) obj;
                Set set6 = (Set) obj2;
                Set set7 = Collectors.a;
                if (set5.size() < set6.size()) {
                    set6.addAll(set5);
                    return set6;
                }
                set5.addAll(set6);
                return set5;
            case 16:
                return new T0((L0) obj, (L0) obj2);
            case 18:
                return new T0((N0) obj, (N0) obj2);
            case 20:
                return new T0((P0) obj, (P0) obj2);
            default:
                return new T0((R0) obj, (R0) obj2);
        }
    }

    @Override // java.util.function.ObjDoubleConsumer
    public void accept(Object obj, double d) {
        double[] dArr = (double[]) obj;
        switch (this.a) {
            case 8:
                dArr[2] = dArr[2] + 1.0d;
                Collectors.a(dArr, d);
                dArr[3] = dArr[3] + d;
                return;
            default:
                Collectors.a(dArr, d);
                dArr[2] = dArr[2] + d;
                return;
        }
    }

    @Override // java.util.function.Function
    /* renamed from: andThen  reason: collision with other method in class */
    public /* synthetic */ Function mo39andThen(Function function) {
        switch (this.a) {
            case 3:
                return Function$CC.$default$andThen(this, function);
            default:
                return Function$CC.$default$andThen(this, function);
        }
    }
}
