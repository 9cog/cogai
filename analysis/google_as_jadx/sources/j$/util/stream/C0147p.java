package j$.util.stream;

import j$.util.function.Function$CC;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
/* renamed from: j$.util.stream.p  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0147p implements Supplier, Function {
    public final /* synthetic */ Collector a;

    public /* synthetic */ C0147p(Collector collector) {
        this.a = collector;
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public /* synthetic */ Function mo39andThen(Function function) {
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        C0166t c0166t = (C0166t) obj;
        Set set = Collectors.a;
        Collector collector = this.a;
        return new C0166t(collector.finisher().apply(c0166t.a), collector.finisher().apply(c0166t.b));
    }

    public /* synthetic */ Function compose(Function function) {
        return Function$CC.$default$compose(this, function);
    }

    @Override // java.util.function.Supplier
    public Object get() {
        Set set = Collectors.a;
        Collector collector = this.a;
        return new C0166t(collector.supplier().get(), collector.supplier().get());
    }
}
