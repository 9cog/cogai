package defpackage;
/* compiled from: PG */
/* renamed from: iif  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iif implements ihn {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ iif(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.ihn
    public final void a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                ((iki) obj).o((String) this.a);
                return;
            } else {
                ((iki) obj).d((String) this.a);
                return;
            }
        }
        ((iki) obj).e((Throwable) this.a);
    }
}
