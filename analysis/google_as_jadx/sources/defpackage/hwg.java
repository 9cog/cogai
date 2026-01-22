package defpackage;
/* compiled from: PG */
/* renamed from: hwg  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hwg implements lzc {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ hwg(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                Void r4 = (Void) obj;
                return mgb.H((Throwable) this.a);
            }
            Void r42 = (Void) obj;
            return ((hxj) this.a).o();
        }
        Void r43 = (Void) obj;
        int i2 = iey.a;
        hxj hxjVar = (hxj) this.a;
        iba ibaVar = hxjVar.d;
        return knj.D(ibaVar.e(), new iau(ibaVar, hxjVar.h, 1), ibaVar.j);
    }
}
