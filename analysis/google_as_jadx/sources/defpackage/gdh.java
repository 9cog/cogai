package defpackage;

import j$.util.Collection;
import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: gdh  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gdh implements Function {
    private final /* synthetic */ int a;

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Function$CC.$default$andThen(this, function);
                }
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
                if (i != 2) {
                    lph lphVar = gdt.a;
                    return Collection.EL.stream((lgq) obj);
                }
                return ((fnp) obj).d;
            }
            lph lphVar2 = gdt.a;
            return (fnp) ((mns) obj).m();
        }
        return ((gce) obj).b();
    }

    public final /* synthetic */ Function compose(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
