package defpackage;

import j$.util.Collection;
import j$.util.function.BiFunction$CC;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.util.Locale;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: gvb  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gvb implements lzc {
    public final /* synthetic */ gvl a;
    private final /* synthetic */ int b;

    public /* synthetic */ gvb(gvl gvlVar, int i) {
        this.b = i;
        this.a = gvlVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                Void r6 = (Void) obj;
                gvl gvlVar = this.a;
                gvlVar.p.clear();
                gvlVar.p.putAll((Map) Collection.EL.stream(gvlVar.o.entrySet()).collect(Collectors.toMap(new Function() { // from class: guv
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return (Locale) ((Map.Entry) obj2).getKey();
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }, new guz(gvlVar, 1), new BinaryOperator() { // from class: guy
                    public final /* synthetic */ BiFunction andThen(Function function) {
                        return BiFunction$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj2, Object obj3) {
                        Long l = (Long) obj2;
                        Long l2 = (Long) obj3;
                        int i2 = gvl.q;
                        return l;
                    }
                }, new gvc(1))));
                return mai.a;
            }
            Void r62 = (Void) obj;
            gvl gvlVar2 = this.a;
            return lys.h(maf.q(gvlVar2.o()), new gvb(gvlVar2, 2), gvlVar2.b);
        }
        gvl gvlVar3 = this.a;
        gvlVar3.o.clear();
        gvlVar3.o.putAll((lgy) obj);
        return mai.a;
    }
}
