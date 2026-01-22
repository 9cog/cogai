package j$.util.stream;

import j$.util.Map;
import j$.util.function.BiFunction$CC;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
/* renamed from: j$.util.stream.o  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0142o implements BinaryOperator {
    public final /* synthetic */ int a;
    public final /* synthetic */ BinaryOperator b;

    public /* synthetic */ C0142o(BinaryOperator binaryOperator, int i) {
        this.a = i;
        this.b = binaryOperator;
    }

    public final /* synthetic */ BiFunction andThen(Function function) {
        switch (this.a) {
            case 0:
                return BiFunction$CC.$default$andThen(this, function);
            default:
                return BiFunction$CC.$default$andThen(this, function);
        }
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        BinaryOperator binaryOperator = this.b;
        switch (this.a) {
            case 0:
                C0166t c0166t = (C0166t) obj;
                C0166t c0166t2 = (C0166t) obj2;
                Set set = Collectors.a;
                return new C0166t(binaryOperator.apply(c0166t.a, c0166t2.a), binaryOperator.apply(c0166t.b, c0166t2.b));
            default:
                Map map = (Map) obj;
                Set set2 = Collectors.a;
                for (Map.Entry entry : ((Map) obj2).entrySet()) {
                    Map.EL.a(map, entry.getKey(), entry.getValue(), binaryOperator);
                }
                return map;
        }
    }
}
