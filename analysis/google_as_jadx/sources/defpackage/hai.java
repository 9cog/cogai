package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: hai  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hai implements Function {
    public final /* synthetic */ hao a;
    private final /* synthetic */ int b;

    public /* synthetic */ hai(hao haoVar, int i) {
        this.b = i;
        this.a = haoVar;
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
            return this.a.c((hdg) obj);
        }
        return this.a.b((hal) obj);
    }

    public final /* synthetic */ Function compose(Function function) {
        if (this.b != 0) {
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
