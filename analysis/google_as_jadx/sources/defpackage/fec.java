package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: fec  reason: default package */
/* loaded from: classes.dex */
public final class fec implements fdc {
    private final hdy a;

    public fec(hdy hdyVar) {
        ogo.e(hdyVar, "appPredictionConfigReader");
        this.a = hdyVar;
    }

    @Override // defpackage.fdc
    public final ewx e(ewx ewxVar) {
        List list;
        ogo.e(ewxVar, "predictionUpdate");
        if (ewd.h.contains(ewxVar.a) && ((!"widgets".equals(ewxVar.a) || ((fjw) this.a.f()).e) && (!"widgets_hub".equals(ewxVar.a) || ((fjw) this.a.f()).c))) {
            if ("widgets_hub".equals(ewxVar.a)) {
                list = ewd.y;
            } else {
                list = ewd.z;
            }
            obr.aH(ewxVar.b, new feb(list));
        }
        return ewxVar;
    }
}
