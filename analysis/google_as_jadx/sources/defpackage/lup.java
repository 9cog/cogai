package defpackage;

import j$.util.function.Function$CC;
import java.util.function.BiFunction;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: lup  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class lup implements Function {
    public final /* synthetic */ BiFunction a;
    public final /* synthetic */ luq b;

    public /* synthetic */ lup(luq luqVar, BiFunction biFunction) {
        this.b = luqVar;
        this.a = biFunction;
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        BiFunction biFunction = this.a;
        luq luqVar = this.b;
        return biFunction.apply(luqVar.c.apply(obj), luqVar.d.apply(obj));
    }

    public final /* synthetic */ Function compose(Function function) {
        return Function$CC.$default$compose(this, function);
    }
}
