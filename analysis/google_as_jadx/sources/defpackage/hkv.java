package defpackage;

import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hkv  reason: default package */
/* loaded from: classes.dex */
public final class hkv implements hlj {
    public final hjo a;
    public final hki b;
    final /* synthetic */ hkw e;
    public hmh f = null;
    public Set c = null;
    public boolean d = false;

    public hkv(hkw hkwVar, hjo hjoVar, hki hkiVar) {
        this.e = hkwVar;
        this.a = hjoVar;
        this.b = hkiVar;
    }

    @Override // defpackage.hlj
    public final void a(his hisVar) {
        this.e.k.post(new hku(this, hisVar));
    }

    public final void b(his hisVar) {
        hks hksVar = (hks) this.e.j.get(this.b);
        if (hksVar != null) {
            hksVar.l(hisVar);
        }
    }

    public final void c() {
        hmh hmhVar;
        if (this.d && (hmhVar = this.f) != null) {
            this.a.l(hmhVar, this.c);
        }
    }
}
