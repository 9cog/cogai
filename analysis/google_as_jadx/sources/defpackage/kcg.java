package defpackage;
/* compiled from: PG */
/* renamed from: kcg  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class kcg implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ kcg(kcj kcjVar, kbg kbgVar, int i) {
        this.c = i;
        this.a = kcjVar;
        this.b = kbgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c != 0) {
            kcj kcjVar = (kcj) this.b;
            kcjVar.f.b(kcjVar.b((mvj) this.a));
            return;
        }
        kcj kcjVar2 = (kcj) this.a;
        kcjVar2.f.a(kcjVar2.b, (kbg) this.b);
    }

    public /* synthetic */ kcg(kcj kcjVar, mvj mvjVar, int i) {
        this.c = i;
        this.b = kcjVar;
        this.a = mvjVar;
    }
}
