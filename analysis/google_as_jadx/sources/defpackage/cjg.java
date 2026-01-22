package defpackage;

import android.content.Context;
import j$.util.Collection;
import j$.util.stream.Collectors;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cjg  reason: default package */
/* loaded from: classes.dex */
public final class cjg extends ciw {
    private final lgq a;
    private final Context b;

    public cjg(Context context, cje cjeVar) {
        this.b = context;
        this.a = cjeVar.e;
    }

    @Override // defpackage.ciw
    public final cix a() {
        int i = lgq.d;
        lgl lglVar = new lgl();
        int i2 = 0;
        while (true) {
            lgq lgqVar = this.a;
            if (i2 >= ((lmc) lgqVar).c) {
                break;
            }
            cjd cjdVar = (cjd) lgqVar.get(i2);
            if (!cjdVar.b(this.b)) {
                lglVar.h(cjdVar.a());
            }
            i2++;
        }
        lgq f = lglVar.f();
        if (f.isEmpty()) {
            return cix.b();
        }
        return cix.a(String.format(Locale.US, "Missing required permissions: %s", Collection.EL.stream(f).collect(Collectors.joining(", "))));
    }
}
