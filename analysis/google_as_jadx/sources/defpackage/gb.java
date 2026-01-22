package defpackage;
/* compiled from: PG */
/* renamed from: gb  reason: default package */
/* loaded from: classes.dex */
public final class gb implements wz {
    int a;
    final /* synthetic */ gc b;
    private boolean c = false;

    /* JADX INFO: Access modifiers changed from: protected */
    public gb(gc gcVar) {
        this.b = gcVar;
    }

    @Override // defpackage.wz
    public final void a() {
        if (this.c) {
            return;
        }
        gc gcVar = this.b;
        gcVar.f = null;
        super/*android.view.ViewGroup*/.setVisibility(this.a);
    }

    @Override // defpackage.wz
    public final void b() {
        super/*android.view.ViewGroup*/.setVisibility(0);
        this.c = false;
    }

    @Override // defpackage.wz
    public final void c() {
        this.c = true;
    }

    public final void d(bdx bdxVar, int i) {
        this.b.f = bdxVar;
        this.a = i;
    }
}
