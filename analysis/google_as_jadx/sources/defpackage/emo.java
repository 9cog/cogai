package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: emo  reason: default package */
/* loaded from: classes.dex */
public final class emo implements aaq {
    final /* synthetic */ emp a;

    public emo(emp empVar) {
        this.a = empVar;
    }

    @Override // defpackage.aaq
    public final void c() {
        emp empVar = this.a;
        cu cuVar = empVar.e;
        if (cuVar != null && cuVar.isShowing()) {
            cuVar.dismiss();
        }
        empVar.a.d(empVar.c);
        empVar.e = null;
        empVar.f = null;
        emj emjVar = (emj) empVar.b;
        emjVar.i = null;
        if (emjVar.g == null) {
            return;
        }
        emjVar.c.unbindService(emjVar.f);
    }

    @Override // defpackage.aaq
    public final /* synthetic */ void b() {
    }

    @Override // defpackage.aaq
    public final /* synthetic */ void d() {
    }

    @Override // defpackage.aaq
    public final /* synthetic */ void e() {
    }

    @Override // defpackage.aaq
    public final /* synthetic */ void f() {
    }

    @Override // defpackage.aaq
    public final /* synthetic */ void a(abc abcVar) {
    }
}
