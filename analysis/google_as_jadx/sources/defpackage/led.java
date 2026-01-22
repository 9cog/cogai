package defpackage;

import j$.util.function.BiConsumer$CC;
import j$.util.stream.Collector;
import j$.util.stream.Collectors;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: led  reason: default package */
/* loaded from: classes.dex */
public final class led {
    public static final Collector a = Collector.CC.of(new lea(1), new BiConsumer() { // from class: leb
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            int i = r1;
            if (i != 0) {
                if (i != 1) {
                    ((bdy) obj).l((llu) obj2);
                    return;
                } else {
                    ((lgl) obj).h(obj2);
                    return;
                }
            }
            ((lhx) obj).c(obj2);
        }

        public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
            int i = r1;
            if (i != 0) {
                if (i != 1) {
                    return BiConsumer$CC.$default$andThen(this, biConsumer);
                }
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            }
            return BiConsumer$CC.$default$andThen(this, biConsumer);
        }
    }, new ldy(0), new ldz(0), new Collector.Characteristics[0]);
    public static final Collector b = Collector.CC.of(new lea(0), new BiConsumer() { // from class: leb
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            int i = r1;
            if (i != 0) {
                if (i != 1) {
                    ((bdy) obj).l((llu) obj2);
                    return;
                } else {
                    ((lgl) obj).h(obj2);
                    return;
                }
            }
            ((lhx) obj).c(obj2);
        }

        public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
            int i = r1;
            if (i != 0) {
                if (i != 1) {
                    return BiConsumer$CC.$default$andThen(this, biConsumer);
                }
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            }
            return BiConsumer$CC.$default$andThen(this, biConsumer);
        }
    }, new ldy(2), new ldz(2), new Collector.Characteristics[0]);

    static {
        Collector.CC.of(new lea(2), new BiConsumer() { // from class: leb
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        ((bdy) obj).l((llu) obj2);
                        return;
                    } else {
                        ((lgl) obj).h(obj2);
                        return;
                    }
                }
                ((lhx) obj).c(obj2);
            }

            public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return BiConsumer$CC.$default$andThen(this, biConsumer);
                    }
                    return BiConsumer$CC.$default$andThen(this, biConsumer);
                }
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            }
        }, new ldy(1), new ldz(1), new Collector.Characteristics[0]);
    }

    public static Collector a(Function function, Function function2) {
        hgz.at(function);
        hgz.at(function2);
        return Collector.CC.of(new lea(3), new lec(function, function2, 1), new ldy(3), new ldz(3), new Collector.Characteristics[0]);
    }

    public static Collector b(Function function, Function function2, BinaryOperator binaryOperator) {
        return Collectors.collectingAndThen(Collectors.toMap(function, function2, binaryOperator, new lea(5)), new ldz(5));
    }

    public static Collector c(Function function, Function function2) {
        a.x(function2, "valueFunction");
        return Collector.CC.of(new lea(4), new lec(function, function2, 0), new ldy(4), new ldz(4), new Collector.Characteristics[0]);
    }
}
