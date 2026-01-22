package j$.util.stream;

import j$.util.C0053e;
import j$.util.Map;
import j$.util.function.BiFunction$CC;
import j$.util.function.Function$CC;
import j$.util.stream.IntStream;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
/* renamed from: j$.util.stream.n  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0137n implements BiFunction, Function {
    public final /* synthetic */ int a;
    public Function b;

    public /* synthetic */ C0137n() {
        this.a = 2;
    }

    public /* synthetic */ BiFunction andThen(Function function) {
        return BiFunction$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        switch (this.a) {
            case 1:
                Map map = (Map) obj;
                Set set = Collectors.a;
                Map.EL.b(map, new C0137n(this.b, 0));
                return map;
            default:
                Object apply = this.b.apply(obj);
                if (apply == null) {
                    return null;
                }
                if (apply instanceof Stream) {
                    return C0146o3.j((Stream) apply);
                }
                if (AbstractC0097f.D(apply)) {
                    return C0141n3.j(AbstractC0097f.t(apply));
                }
                if (apply instanceof IntStream) {
                    return C0128l0.j((IntStream) apply);
                }
                if (AbstractC0097f.w(apply)) {
                    return IntStream.VivifiedWrapper.convert(AbstractC0097f.r(apply));
                }
                if (apply instanceof DoubleStream) {
                    return K.j((DoubleStream) apply);
                }
                if (j$.util.T.D(apply)) {
                    return J.j(AbstractC0097f.q(apply));
                }
                if (apply instanceof InterfaceC0177v0) {
                    return C0172u0.j((InterfaceC0177v0) apply);
                }
                if (AbstractC0097f.B(apply)) {
                    return C0167t0.j(AbstractC0097f.s(apply));
                }
                C0053e.a("java.util.stream.*Stream", apply.getClass());
                throw null;
        }
    }

    public /* synthetic */ Function compose(Function function) {
        switch (this.a) {
            case 1:
                return Function$CC.$default$compose(this, function);
            default:
                return Function$CC.$default$compose(this, function);
        }
    }

    public /* synthetic */ C0137n(Function function, int i) {
        this.a = i;
        this.b = function;
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public /* synthetic */ Function mo39andThen(Function function) {
        switch (this.a) {
            case 1:
                return Function$CC.$default$andThen(this, function);
            default:
                return Function$CC.$default$andThen(this, function);
        }
    }

    @Override // java.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        Set set = Collectors.a;
        return this.b.apply(obj2);
    }
}
