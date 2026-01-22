package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: cne  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cne implements cnl {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ cne(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.cnl
    public final void a(cky ckyVar) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                ckyVar.b.k(((Locale) ((cnq) this.a).n.get()).toLanguageTag());
                return;
            }
            lph lphVar = cnq.a;
            ckyVar.b.k(((Locale) this.a).toLanguageTag());
            return;
        }
        ((cnq) this.a).u(Locale.forLanguageTag(ckyVar.b.f()));
    }
}
