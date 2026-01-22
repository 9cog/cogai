package defpackage;
/* compiled from: PG */
/* renamed from: iic  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iic implements ihn {
    public final /* synthetic */ String a;
    public final /* synthetic */ Throwable b;
    private final /* synthetic */ int c;

    public /* synthetic */ iic(String str, Throwable th, int i) {
        this.c = i;
        this.a = str;
        this.b = th;
    }

    @Override // defpackage.ihn
    public final void a(Object obj) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                ((iki) obj).p(this.a, this.b);
                return;
            }
            ((iki) obj).n(this.a, this.b);
            return;
        }
        ((iki) obj).c(this.a, this.b);
    }
}
