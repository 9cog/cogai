package defpackage;

import java.util.ArrayList;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fxn  reason: default package */
/* loaded from: classes.dex */
public final class fxn implements jad {
    private final Set a;

    public fxn(Set set) {
        ogo.e(set, "chronicleLabels");
        Set aW = obr.aW(new Class[]{dpt.class, dqb.class, dqa.class, dpv.class, dpw.class, dpp.class, dpe.class, dos.class, dpa.class, dpi.class});
        ArrayList arrayList = new ArrayList();
        lnq it = ((lmi) set).iterator();
        if (!it.hasNext()) {
            this.a = obr.z(aW, obr.ax(arrayList));
        } else {
            dqe dqeVar = (dqe) it.next();
            throw null;
        }
    }

    @Override // defpackage.jad
    public final /* synthetic */ Set c() {
        return hjl.x(this);
    }

    @Override // defpackage.jad
    public final Set d() {
        return this.a;
    }
}
