package defpackage;

import j$.util.function.Function$CC;
import java.util.AbstractMap;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: luj  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class luj implements Function {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ luj(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                return Function$CC.$default$andThen(this, function);
            }
            return Function$CC.$default$andThen(this, function);
        }
        return Function$CC.$default$andThen(this, function);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.function.Function] */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.b;
        if (i != 0) {
            ?? r2 = this.a;
            if (i != 1) {
                return r2.apply(obj);
            }
            return new AbstractMap.SimpleImmutableEntry(obj, r2);
        }
        return new AbstractMap.SimpleImmutableEntry(this.a, obj);
    }

    public final /* synthetic */ Function compose(Function function) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                return Function$CC.$default$compose(this, function);
            }
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
