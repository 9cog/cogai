package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: dew  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dew implements Function {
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
                lph lphVar = dfc.a;
                return ((String[]) obj)[1];
            }
            lph lphVar2 = dfc.a;
            return ((mii) obj).b.toString();
        }
        lph lphVar3 = dfc.a;
        String str = ((String[]) obj)[0];
        return "\\b" + str + "\\b";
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
