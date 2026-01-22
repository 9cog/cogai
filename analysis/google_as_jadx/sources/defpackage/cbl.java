package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: cbl  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cbl implements Function {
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
            return Integer.valueOf(((gat) cbn.b.getOrDefault((bog) obj, gat.SR_NONE)).m);
        }
        return Long.valueOf(((gas) cbn.a.getOrDefault((caw) obj, gas.RF_NONE)).h);
    }

    public final /* synthetic */ Function compose(Function function) {
        if (this.a != 0) {
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
