package defpackage;

import android.util.ArrayMap;
import j$.util.Collection;
import j$.util.function.Consumer$CC;
import java.util.Map;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: exj  reason: default package */
/* loaded from: classes.dex */
public final class exj implements bnv, hel {
    private static final lhz a;
    private static final lhz b;
    private static final lic c;
    private final Map d = new ArrayMap();
    private final hdy e;
    private final ofi f;

    static {
        lhz L = lhz.L("home", "GEL", "overview", "OVERVIEW_GEL");
        a = L;
        lhx lhxVar = new lhx();
        lhxVar.i(L);
        lhxVar.h("hotseat", "HOTSEAT_GEL", "share", "search");
        lhz f = lhxVar.f();
        b = f;
        lia liaVar = new lia();
        liaVar.i(bnu.REFLECTION, L);
        liaVar.i(bnu.ECHO, f);
        c = liaVar.a();
    }

    public exj(hdy hdyVar, ofi ofiVar) {
        this.e = hdyVar;
        this.f = ofiVar;
        Collection.EL.forEach(b, new Consumer() { // from class: exh
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                exj.this.d((String) obj, bnu.ECHO);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        hdyVar.g(this);
        c();
    }

    @Override // defpackage.bnv
    public final lgy b() {
        return lgy.h(this.d);
    }

    @Override // defpackage.bnv
    public final void c() {
        final bnu bnuVar;
        exb exbVar = (exb) this.e.f();
        if (!((Boolean) this.f.a()).booleanValue()) {
            bnuVar = exbVar.d;
        } else {
            bnuVar = bnu.ECHO;
        }
        Collection.EL.stream(a).forEach(new Consumer() { // from class: exi
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                exj.this.d((String) obj, bnuVar);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    public final void d(String str, bnu bnuVar) {
        if (c.w(bnuVar, str)) {
            this.d.put(str, bnuVar);
        }
    }

    @Override // defpackage.hel
    public final /* bridge */ /* synthetic */ void m(Object obj, Object obj2) {
        if (((exb) obj2).d != ((exb) obj).d) {
            c();
        }
    }
}
