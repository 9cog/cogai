package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: epn  reason: default package */
/* loaded from: classes.dex */
public final class epn extends iwp {
    private final hdy d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public epn(hdy hdyVar, oeo oeoVar, Set set, okn oknVar) {
        super(oeoVar, set, oknVar);
        ogo.e(hdyVar, "configReader");
        ogo.e(oeoVar, "coroutineContext");
        ogo.e(set, "configs");
        this.d = hdyVar;
    }

    @Override // defpackage.iwp
    public final void a(String str, ijf ijfVar, ofx ofxVar) {
        if (((eox) this.d.f()).a) {
            super.a(str, ijfVar, ofxVar);
            return;
        }
        ((lpe) fme.a.f()).v("Not downloading superpack '%s': downloading disabled", str);
        ofxVar.a(null, new epo());
    }
}
