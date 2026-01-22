package defpackage;

import j$.util.function.BiFunction$CC;
import java.util.AbstractMap;
import java.util.function.BiFunction;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: lui  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class lui implements BiFunction {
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
            return obj2;
        }
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }
}
