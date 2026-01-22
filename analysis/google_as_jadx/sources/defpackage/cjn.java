package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;
import java.util.function.UnaryOperator;
/* compiled from: PG */
/* renamed from: cjn  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cjn implements UnaryOperator {
    public final /* synthetic */ cjp a;
    private final /* synthetic */ int b;

    public /* synthetic */ cjn(cjp cjpVar, int i) {
        this.b = i;
        this.a = cjpVar;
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
                lhz lhzVar = (lhz) obj;
                if (lhzVar == null) {
                    return cju.b(((cjk) this.a.b.f()).b);
                }
                return lhzVar;
            }
            lhz lhzVar2 = (lhz) obj;
            if (lhzVar2 == null) {
                return cju.b(((cjk) this.a.b.f()).a);
            }
            return lhzVar2;
        }
        lhz lhzVar3 = (lhz) obj;
        if (lhzVar3 == null) {
            return cju.b(((cjk) this.a.b.f()).c);
        }
        return lhzVar3;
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
