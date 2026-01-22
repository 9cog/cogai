package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: bya  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class bya implements Function {
    public final /* synthetic */ oft a;
    private final /* synthetic */ int b;

    public /* synthetic */ bya(oft oftVar, int i) {
        this.b = i;
        this.a = oftVar;
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        if (this.b != 0) {
            return Function$CC.$default$andThen(this, function);
        }
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        if (this.b != 0) {
            lph lphVar = byl.a;
            return this.a.a(obj);
        }
        return this.a.a(obj);
    }

    public final /* synthetic */ Function compose(Function function) {
        if (this.b != 0) {
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
