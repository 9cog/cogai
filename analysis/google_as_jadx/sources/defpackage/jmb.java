package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: jmb  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jmb implements Function {
    public final /* synthetic */ jkz a;
    private final /* synthetic */ int b;

    public /* synthetic */ jmb(jkz jkzVar, int i) {
        this.b = i;
        this.a = jkzVar;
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
            return this.a.h((jkw) obj);
        }
        return this.a.b((jkw) obj);
    }

    public final /* synthetic */ Function compose(Function function) {
        if (this.b != 0) {
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
