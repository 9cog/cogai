package defpackage;
/* compiled from: PG */
/* renamed from: net  reason: default package */
/* loaded from: classes.dex */
public final class net implements jio {
    private final jin a;
    private nku b = new nku(null);

    public net(jin jinVar) {
        this.a = jinVar;
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ Object a() {
        nku nkuVar = this.b;
        this.b = new nku(null);
        return nkuVar;
    }

    @Override // defpackage.jio
    public final String b() {
        return "Legibility";
    }

    @Override // defpackage.jio
    public final String[] c() {
        return new String[]{"Legibility__enable_legibility"};
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ void d() {
        jin jinVar = this.a;
        this.b.a = jinVar.b("Legibility__enable_legibility", false);
    }
}
