package defpackage;
/* compiled from: PG */
/* renamed from: ok  reason: default package */
/* loaded from: classes.dex */
public final class ok extends og {
    final /* synthetic */ ol a;
    final /* synthetic */ String b;
    final /* synthetic */ op c;

    public ok(ol olVar, String str, op opVar) {
        this.a = olVar;
        this.b = str;
        this.c = opVar;
    }

    @Override // defpackage.og
    public final void a() {
        this.a.d(this.b);
    }

    @Override // defpackage.og
    public final void b(Object obj) {
        Object obj2 = this.a.b.get(this.b);
        if (obj2 != null) {
            int intValue = ((Number) obj2).intValue();
            ol olVar = this.a;
            olVar.d.add(this.b);
            try {
                this.a.f(intValue, this.c, obj);
                return;
            } catch (Exception e) {
                ol olVar2 = this.a;
                olVar2.d.remove(this.b);
                throw e;
            }
        }
        op opVar = this.c;
        throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + opVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
    }
}
