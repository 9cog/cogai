package defpackage;

import j$.util.function.BiConsumer$CC;
import j$.util.stream.Collector;
import java.util.function.BiConsumer;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: lec  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class lec implements BiConsumer {
    public final /* synthetic */ Function a;
    public final /* synthetic */ Function b;
    private final /* synthetic */ int c;

    public /* synthetic */ lec(Function function, Function function2, int i) {
        this.c = i;
        this.a = function;
        this.b = function2;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        if (this.c != 0) {
            Collector collector = led.a;
            ((lgu) obj).h(this.a.apply(obj2), this.b.apply(obj2));
            return;
        }
        Collector collector2 = led.a;
        ((lia) obj).b(this.a.apply(obj2), this.b.apply(obj2));
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        if (this.c != 0) {
            return BiConsumer$CC.$default$andThen(this, biConsumer);
        }
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }
}
