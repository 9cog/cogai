package defpackage;

import j$.util.Collection;
import j$.util.function.BiFunction$CC;
import j$.util.stream.Collectors;
import java.util.List;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: cro  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cro implements kza {
    private final /* synthetic */ int a;

    public /* synthetic */ cro(int i) {
        this.a = i;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        lph lphVar = csh.a;
                        return (Long) Collection.EL.stream((List) obj).reduce(0L, new BinaryOperator() { // from class: csa
                            public final /* synthetic */ BiFunction andThen(Function function) {
                                if (r1 != 0) {
                                    return BiFunction$CC.$default$andThen(this, function);
                                }
                                return BiFunction$CC.$default$andThen(this, function);
                            }

                            @Override // java.util.function.BiFunction
                            public final Object apply(Object obj2, Object obj3) {
                                if (r1 != 0) {
                                    lph lphVar2 = csh.a;
                                    return Long.valueOf(((Long) obj2).longValue() + ((Long) obj3).longValue());
                                }
                                return Boolean.valueOf(((Boolean) obj2).booleanValue() & ((Boolean) obj3).booleanValue());
                            }
                        });
                    }
                    List list = (List) obj;
                    lph lphVar2 = csh.a;
                    return null;
                }
                List list2 = (List) obj;
                lph lphVar3 = csh.a;
                return null;
            }
            lph lphVar4 = csh.a;
            return (Boolean) Collection.EL.stream((List) obj).reduce(new BinaryOperator() { // from class: csa
                public final /* synthetic */ BiFunction andThen(Function function) {
                    if (r1 != 0) {
                        return BiFunction$CC.$default$andThen(this, function);
                    }
                    return BiFunction$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.BiFunction
                public final Object apply(Object obj2, Object obj3) {
                    if (r1 != 0) {
                        lph lphVar22 = csh.a;
                        return Long.valueOf(((Long) obj2).longValue() + ((Long) obj3).longValue());
                    }
                    return Boolean.valueOf(((Boolean) obj2).booleanValue() & ((Boolean) obj3).booleanValue());
                }
            }).orElse(false);
        }
        lph lphVar5 = csh.a;
        return (Set) Collection.EL.stream((List) obj).filter(new crx(1)).map(new crp(0)).collect(Collectors.toCollection(new crq(1)));
    }
}
