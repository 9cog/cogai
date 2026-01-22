package defpackage;

import android.text.TextUtils;
import j$.time.Instant;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: grt  reason: default package */
/* loaded from: classes.dex */
public final class grt implements grr {
    public static final lph a = fmg.a;
    public final nzn b;
    private final Executor c;
    private String d;
    private dre e;
    private final String f = "";

    public grt(nzn nznVar, Executor executor) {
        this.b = nznVar;
        this.c = executor;
    }

    private final void c(man manVar) {
        mgb.Q(manVar, new grs(), this.c);
    }

    @Override // defpackage.grr
    public final void a(grq grqVar, String str) {
        if (grqVar == grq.IS_ENABLED) {
            if (!TextUtils.isEmpty(this.d) && !TextUtils.equals(this.d, str)) {
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/translate/logging/impl/FALoggerImpl", "onConfigChanged", 157, "FALoggerImpl.java")).v("      delete %s", str);
                c(((drg) this.b.K(drg.class)).b(this.d));
            }
            this.d = str;
        } else if (grqVar == grq.LANG_DELETED) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/translate/logging/impl/FALoggerImpl", "onConfigChanged", 166, "FALoggerImpl.java")).v("      delete %s", str);
            c(((drg) this.b.K(drg.class)).a(str));
        }
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/translate/logging/impl/FALoggerImpl", "logConfigEvent", 269, "FALoggerImpl.java")).K("      logConfigEvent: %s, %s %s", this.f, grqVar.name(), str);
        new drf(Instant.now().toEpochMilli(), grqVar, str);
        c(((drg) this.b.K(drg.class)).d());
    }

    @Override // defpackage.grr
    public final void b(String str, grp grpVar, gro groVar) {
        this.d = str;
        dre dreVar = new dre(Instant.now().toEpochMilli(), str, grpVar, groVar);
        dre dreVar2 = this.e;
        if (dreVar2 != null && ogo.i(dreVar.b, dreVar2.b) && ogo.i(dreVar.c, dreVar2.c) && ogo.i(dreVar.d, dreVar2.d) && dreVar.e == dreVar2.e && dreVar.f == dreVar2.f && ogo.i(dreVar.g, dreVar2.g) && Math.abs(dreVar.a - dreVar2.a) < 500) {
            return;
        }
        this.e = dreVar;
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/translate/logging/impl/FALoggerImpl", "logChipEvent", 72, "FALoggerImpl.java")).N("      logChipEvent: %s, %s, %s->%s %s %s", this.f, "", "", str, grpVar.name(), groVar.name());
        c(((drg) this.b.K(drg.class)).c());
    }
}
