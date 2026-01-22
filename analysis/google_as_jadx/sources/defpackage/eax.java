package defpackage;

import j$.util.Collection;
import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: eax  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class eax implements Function {
    private final /* synthetic */ int a;

    public /* synthetic */ eax(int i) {
        this.a = i;
    }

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
            return ((bon) obj).b();
        }
        return Collection.EL.stream((java.util.Collection) obj);
    }

    public final /* synthetic */ Function compose(Function function) {
        if (this.a != 0) {
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
