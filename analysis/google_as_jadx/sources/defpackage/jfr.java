package defpackage;

import j$.util.Map;
import j$.util.function.Function$CC;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: jfr  reason: default package */
/* loaded from: classes.dex */
public final class jfr implements iyw {
    private final izd a;
    private final Map b;
    private final izb c;
    private final ico d;

    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map, java.lang.Object] */
    public jfr(izd izdVar, jes jesVar, Map map) {
        ico icoVar;
        ogo.e(izdVar, "dataTypeDescriptor");
        ogo.e(jesVar, "entityStreamProvider");
        this.a = izdVar;
        this.b = map;
        this.c = new izz(izdVar, jaa.c, map.keySet());
        ohn ohnVar = izdVar.d;
        synchronized (jesVar.a) {
            ?? r4 = jesVar.b;
            final jft jftVar = jft.a;
            icoVar = (ico) Map.EL.computeIfAbsent(r4, ohnVar, new Function() { // from class: jfs
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return oft.this.a(obj);
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
        }
        ogo.d(icoVar, "synchronized(...)");
        this.d = icoVar;
    }

    @Override // defpackage.iyw
    public final iyt a(iyx iyxVar) {
        Object obj = this.b.get(iyxVar.c);
        if (obj != null) {
            return (iyt) ((ofx) obj).a(iyxVar, this.d);
        }
        Objects.toString(iyxVar);
        throw new IllegalArgumentException("No connection builder found for ".concat(iyxVar.toString()));
    }

    @Override // defpackage.iyw
    public final /* synthetic */ iyt b(iyx iyxVar) {
        return hie.o(this, iyxVar);
    }

    @Override // defpackage.iyw
    public final izb c() {
        return this.c;
    }
}
