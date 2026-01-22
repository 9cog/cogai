package defpackage;

import j$.time.Duration;
import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: fax  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class fax implements Function {
    public final /* synthetic */ oft a;
    private final /* synthetic */ int b;

    public /* synthetic */ fax(oft oftVar, int i) {
        this.b = i;
        this.a = oftVar;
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

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                Duration duration = fbc.a;
                return this.a.a(obj);
            }
            Duration duration2 = fbc.a;
            return this.a.a(obj);
        }
        Duration duration3 = fbc.a;
        return this.a.a(obj);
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
