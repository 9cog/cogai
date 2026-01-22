package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: bxe  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class bxe implements Function {
    private final /* synthetic */ int a;

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        if (this.a != 0) {
            return Function$CC.$default$andThen(this, function);
        }
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        if (this.a != 0) {
            lph lphVar = bxf.a;
            return ((bob) obj).a();
        }
        lph lphVar2 = bxf.a;
        return ((bob) obj).c();
    }

    public final /* synthetic */ Function compose(Function function) {
        if (this.a != 0) {
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
