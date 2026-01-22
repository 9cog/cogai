package defpackage;

import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: guz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class guz implements Function {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ guz(Object obj, int i) {
        this.b = i;
        this.a = obj;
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

    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.Map, java.lang.Object] */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i;
        int i2 = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                Map.Entry entry = (Map.Entry) obj;
                Locale locale = (Locale) entry.getKey();
                String c = clu.c((Locale) entry.getKey());
                cll cllVar = (cll) entry.getValue();
                gvl gvlVar = (gvl) this.a;
                Optional p = gvlVar.p(c);
                Map map = gvlVar.p;
                Objects.requireNonNull(map);
                int i3 = 0;
                long longValue = ((Long) p.map(new guz(map, 0)).orElse(0L)).longValue();
                if (cllVar == cll.DOWNLOADING) {
                    i3 = 1;
                } else if (cllVar == cll.DOWNLOADED) {
                    i3 = 2;
                }
                if (true != gvlVar.n.t().contains(locale)) {
                    i = 2;
                } else {
                    i = 18;
                }
                gse a = gsf.a();
                a.d(c);
                a.g(i3);
                a.f(longValue);
                a.b(2);
                a.h(i);
                return a.a();
            }
            Locale locale2 = (Locale) ((Map.Entry) obj).getKey();
            return Long.valueOf(((gvl) this.a).m.s());
        }
        return (Long) this.a.get((Locale) obj);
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
