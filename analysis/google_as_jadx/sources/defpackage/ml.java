package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ml  reason: default package */
/* loaded from: classes.dex */
public final class ml extends xa {
    final /* synthetic */ int a;
    final /* synthetic */ mm b;
    private boolean c = false;

    public ml(mm mmVar, int i) {
        this.b = mmVar;
        this.a = i;
    }

    @Override // defpackage.xa, defpackage.wz
    public final void a() {
        if (!this.c) {
            mm mmVar = this.b;
            mmVar.a.setVisibility(this.a);
        }
    }

    @Override // defpackage.xa, defpackage.wz
    public final void b() {
        this.b.a.setVisibility(0);
    }

    @Override // defpackage.xa, defpackage.wz
    public final void c() {
        this.c = true;
    }
}
