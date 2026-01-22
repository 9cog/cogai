package defpackage;

import j$.util.function.BiFunction$CC;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: cbm  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cbm implements BinaryOperator {
    private final /* synthetic */ int a;

    public final /* synthetic */ BiFunction andThen(Function function) {
        if (this.a != 0) {
            return BiFunction$CC.$default$andThen(this, function);
        }
        return BiFunction$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        if (this.a != 0) {
            lge lgeVar = cbn.a;
            return Integer.valueOf(((Integer) obj).intValue() | ((Integer) obj2).intValue());
        }
        return Long.valueOf(((Long) obj).longValue() + ((Long) obj2).longValue());
    }
}
