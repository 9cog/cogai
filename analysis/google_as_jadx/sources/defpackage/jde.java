package defpackage;
/* compiled from: PG */
/* renamed from: jde  reason: default package */
/* loaded from: classes.dex */
public final class jde extends ogp implements ofx {
    final /* synthetic */ jfy a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jde(jfy jfyVar, int i) {
        super(2);
        this.b = i;
        this.a = jfyVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                iyx iyxVar = (iyx) obj;
                ico icoVar = (ico) obj2;
                ogo.e(iyxVar, "request");
                ogo.e(icoVar, "stream");
                return new jcy(iyxVar, icoVar, this.a);
            }
            iyx iyxVar2 = (iyx) obj;
            ico icoVar2 = (ico) obj2;
            ogo.e(iyxVar2, "request");
            ogo.e(icoVar2, "stream");
            return new jco(iyxVar2, icoVar2, this.a);
        }
        iyx iyxVar3 = (iyx) obj;
        ico icoVar3 = (ico) obj2;
        ogo.e(iyxVar3, "request");
        ogo.e(icoVar3, "stream");
        return new jct(iyxVar3, icoVar3, this.a);
    }
}
