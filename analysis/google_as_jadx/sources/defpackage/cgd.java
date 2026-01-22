package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: cgd  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cgd implements Function {
    private final /* synthetic */ int a;

    public /* synthetic */ cgd(int i) {
        this.a = i;
    }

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
                return ((cgh) obj).b;
            }
            cgh cghVar = (cgh) obj;
            dim dimVar = new dim(null, null);
            dimVar.e(cghVar.a);
            dimVar.d(cghVar.b);
            dimVar.g(cghVar.d);
            dimVar.f(cghVar.c);
            return dimVar.c();
        }
        return (cfc) ((obt) obj).a();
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
