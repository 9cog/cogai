package o3;

import android.content.Context;
import z2.a;
import z2.e;
/* loaded from: classes.dex */
public final class s extends z2.e implements t3.l {
    public s(Context context) {
        super(context, i.f12295l, a.d.f16769a, e.a.f16782c);
    }

    @Override // t3.l
    public final w3.l<t3.h> b(final t3.g gVar) {
        return j(com.google.android.gms.common.api.internal.g.a().b(new a3.i() { // from class: o3.t
            @Override // a3.i
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                w3.m mVar = (w3.m) obj2;
                e0 e0Var = (e0) obj;
                t3.g gVar2 = t3.g.this;
                b3.r.b(gVar2 != null, "locationSettingsRequest can't be null");
                ((g1) e0Var.C()).h1(gVar2, new v(mVar), null);
            }
        }).e(2426).a());
    }
}
