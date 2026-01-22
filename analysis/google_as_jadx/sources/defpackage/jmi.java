package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: jmi  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jmi implements Function {
    private final /* synthetic */ int a;

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        int i = this.a;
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
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                return ((jlw) obj).f();
            }
            return ((jlw) obj).d();
        }
        return ((jlw) obj).c();
    }

    public final /* synthetic */ Function compose(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                return Function$CC.$default$compose(this, function);
            }
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
