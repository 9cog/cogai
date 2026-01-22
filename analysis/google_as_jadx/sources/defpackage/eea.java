package defpackage;
/* compiled from: PG */
/* renamed from: eea  reason: default package */
/* loaded from: classes.dex */
public final class eea implements ecy {
    public final hmg a = new hmg((Object) (-1));
    private final edu b;

    private eea(iwp iwpVar) {
        this.b = new edu(iwpVar);
    }

    public static eea g(iwp iwpVar, final bqt bqtVar) {
        final eea eeaVar = new eea(iwpVar);
        edu eduVar = eeaVar.b;
        eduVar.e.e(new hel() { // from class: edy
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                eea eeaVar2 = eea.this;
                edz edzVar = new edz(eeaVar2, num);
                bqt bqtVar2 = bqtVar;
                if (!bqtVar2.a(edzVar)) {
                    eeaVar2.a.f(num);
                    bqtVar2.b();
                }
            }
        });
        return eeaVar;
    }

    @Override // defpackage.ecy
    public final iwp a() {
        return this.b.c;
    }

    @Override // defpackage.ecy
    public final synchronized void b(String str) {
        this.b.b(str);
    }

    @Override // defpackage.ecy
    public final synchronized void c(int i) {
        this.b.c(i);
    }

    @Override // defpackage.ecy
    public final boolean d(int i) {
        if (i != -1 && this.b.d(i)) {
            return true;
        }
        return false;
    }

    @Override // defpackage.eda
    public final String e() {
        return this.b.b;
    }

    @Override // defpackage.eda
    public final hmg f() {
        return this.a;
    }
}
