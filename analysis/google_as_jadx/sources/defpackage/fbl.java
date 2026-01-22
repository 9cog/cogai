package defpackage;
/* compiled from: PG */
/* renamed from: fbl  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class fbl implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ fbl(fbk fbkVar, ewl ewlVar, int i) {
        this.c = i;
        this.b = fbkVar;
        this.a = ewlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c != 0) {
            Object obj = this.a;
            ((fbk) this.b).a.c.add((ewq) obj);
            return;
        }
        boolean z = ((gaa) this.b).b;
        Object obj2 = this.a;
        if (z) {
            fbm fbmVar = (fbm) obj2;
            fbo fboVar = fbmVar.a;
            fboVar.a.f(ews.SHARESHEET, fboVar.d);
            fbmVar.a.i();
            return;
        }
        fbm fbmVar2 = (fbm) obj2;
        fbo fboVar2 = fbmVar2.a;
        fboVar2.a.j(ews.SHARESHEET, fboVar2.d);
        fbmVar2.a.c.clear();
    }

    public /* synthetic */ fbl(fbm fbmVar, gaa gaaVar, int i) {
        this.c = i;
        this.a = fbmVar;
        this.b = gaaVar;
    }
}
