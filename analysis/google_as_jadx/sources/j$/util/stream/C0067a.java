package j$.util.stream;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.C0053e;
import j$.util.Spliterator;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.DoubleFunction;
import java.util.function.Function;
import java.util.function.LongFunction;
import java.util.function.Supplier;
/* renamed from: j$.util.stream.a  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0067a implements Supplier, Function, Consumer, BooleanSupplier, DoubleFunction, LongFunction {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ C0067a(int i) {
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public void accept(Object obj) {
        switch (this.a) {
            case 3:
                ((InterfaceC0199z2) this.b).accept((InterfaceC0199z2) obj);
                return;
            default:
                ((ArrayList) this.b).add(obj);
                return;
        }
    }

    public /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.a) {
            case 3:
                return Consumer$CC.$default$andThen(this, consumer);
            default:
                return Consumer$CC.$default$andThen(this, consumer);
        }
    }

    @Override // java.util.function.DoubleFunction
    public Object apply(double d) {
        Object apply = ((DoubleFunction) this.b).apply(d);
        if (apply == null) {
            return null;
        }
        if (apply instanceof DoubleStream) {
            return K.j((DoubleStream) apply);
        }
        if (j$.util.T.D(apply)) {
            return J.j(AbstractC0097f.q(apply));
        }
        C0053e.a("java.util.stream.DoubleStream", apply.getClass());
        throw null;
    }

    public /* synthetic */ Function compose(Function function) {
        return Function$CC.$default$compose(this, function);
    }

    @Override // java.util.function.Supplier
    public Object get() {
        switch (this.a) {
            case 0:
                return ((AbstractC0073b) this.b).I();
            case 1:
            default:
                return (Spliterator) this.b;
            case 2:
                Set set = Collectors.a;
                return new j$.util.q0((CharSequence) this.b);
        }
    }

    @Override // java.util.function.BooleanSupplier
    public boolean getAsBoolean() {
        switch (this.a) {
            case 4:
                D3 d3 = (D3) this.b;
                return d3.d.tryAdvance(d3.e);
            case Barcode.PRODUCT /* 5 */:
                F3 f3 = (F3) this.b;
                return f3.d.tryAdvance(f3.e);
            case Barcode.SMS /* 6 */:
                H3 h3 = (H3) this.b;
                return h3.d.tryAdvance(h3.e);
            default:
                W3 w3 = (W3) this.b;
                return w3.d.tryAdvance(w3.e);
        }
    }

    public /* synthetic */ C0067a(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public /* synthetic */ Function mo39andThen(Function function) {
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.LongFunction
    public Object apply(long j) {
        Object apply = ((LongFunction) this.b).apply(j);
        if (apply == null) {
            return null;
        }
        if (apply instanceof InterfaceC0177v0) {
            return C0172u0.j((InterfaceC0177v0) apply);
        }
        if (AbstractC0097f.B(apply)) {
            return C0167t0.j(AbstractC0097f.s(apply));
        }
        C0053e.a("java.util.stream.LongStream", apply.getClass());
        throw null;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Set set = Collectors.a;
        return ((Supplier) this.b).get();
    }
}
