package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: fvz  reason: default package */
/* loaded from: classes.dex */
public final class fvz implements hdy {
    public final Set a;
    private final ekz b;
    private final edk c;
    private final edn d;
    private final edq e;

    public fvz(edh edhVar, jio jioVar, ekz ekzVar, edk edkVar, Set set, edn ednVar, edq edqVar) {
        ogo.e(edhVar, "configFlagReader");
        ogo.e(jioVar, "conversationsFlagsBase");
        ogo.e(ekzVar, "settingsReader");
        ogo.e(edkVar, "pecanConfigMerger");
        ogo.e(set, "featureFlagConfigs");
        this.b = ekzVar;
        this.c = edkVar;
        this.a = set;
        this.d = ednVar;
        this.e = edqVar;
    }

    @Override // defpackage.hdy
    public final /* bridge */ /* synthetic */ Object f() {
        edn ednVar = this.d;
        Object d = this.b.d();
        Object f = ednVar.f();
        ogo.d(f, "getConfig(...)");
        return (fvw) this.c.a(d, f);
    }

    @Override // defpackage.hdy
    public final void g(hel helVar) {
        this.e.g(helVar);
    }
}
