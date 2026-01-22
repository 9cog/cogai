package defpackage;
/* compiled from: PG */
/* renamed from: crv  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class crv implements lzb {
    public final /* synthetic */ csh a;
    private final /* synthetic */ int b;

    public /* synthetic */ crv(csh cshVar, int i) {
        this.b = i;
        this.a = cshVar;
    }

    @Override // defpackage.lzb
    public final man a() {
        int i = this.b;
        if (i != 0) {
            fhq fhqVar = this.a.j;
            if (i != 1) {
                return fhqVar.d(cre.BACKGROUND);
            }
            return fhqVar.d(cre.FOREGROUND);
        }
        return this.a.j.d(cre.BACKGROUND);
    }
}
