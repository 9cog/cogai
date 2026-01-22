package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: gpm  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gpm implements Function {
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
            lph lphVar = gpp.a;
            return Integer.valueOf(((inc) obj).a());
        }
        return ((ins) obj).b;
    }

    public final /* synthetic */ Function compose(Function function) {
        if (this.a != 0) {
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
