package defpackage;
/* compiled from: PG */
/* renamed from: ep  reason: default package */
/* loaded from: classes.dex */
final class ep extends xa {
    final /* synthetic */ eq a;
    private boolean b = false;
    private int c = 0;

    public ep(eq eqVar) {
        this.a = eqVar;
    }

    @Override // defpackage.xa, defpackage.wz
    public final void a() {
        int i = this.c + 1;
        this.c = i;
        if (i == this.a.a.size()) {
            wz wzVar = this.a.b;
            if (wzVar != null) {
                wzVar.a();
            }
            this.c = 0;
            this.b = false;
            this.a.c = false;
        }
    }

    @Override // defpackage.xa, defpackage.wz
    public final void b() {
        if (!this.b) {
            this.b = true;
            wz wzVar = this.a.b;
            if (wzVar != null) {
                wzVar.b();
            }
        }
    }
}
