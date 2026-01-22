package defpackage;

import j$.util.function.Function$CC;
import java.util.Locale;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: crp  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class crp implements Function {
    private final /* synthetic */ int a;

    public /* synthetic */ crp(int i) {
        this.a = i;
    }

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
                    return Locale.forLanguageTag((String) obj);
                }
                lph lphVar = csh.a;
                String b = ((ino) obj).n().b("locale", "illegal_locale");
                if (b == null) {
                    return "illegal_locale";
                }
                return b;
            }
            return ctc.a((Locale) obj);
        }
        return ((csf) obj).a;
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
