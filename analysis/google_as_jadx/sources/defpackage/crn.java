package defpackage;

import j$.util.function.Function$CC;
import java.util.Locale;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: crn  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class crn implements Function {
    public final /* synthetic */ csh a;
    private final /* synthetic */ int b;

    public /* synthetic */ crn(csh cshVar, int i) {
        this.b = i;
        this.a = cshVar;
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
            Locale locale = (Locale) obj;
            lmy lmyVar = new lmy(locale);
            csh cshVar = this.a;
            return lys.g(maf.q(cshVar.a(lmyVar)), new crz(locale, 3), cshVar.e);
        }
        Locale locale2 = (Locale) obj;
        String a = ctc.a(locale2);
        csh cshVar2 = this.a;
        return lys.h(maf.q(cshVar2.c.d(a, cshVar2.e)), new csb(cshVar2, locale2, 2), cshVar2.e);
    }

    public final /* synthetic */ Function compose(Function function) {
        if (this.b != 0) {
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
