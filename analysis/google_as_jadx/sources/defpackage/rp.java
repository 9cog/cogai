package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: rp  reason: default package */
/* loaded from: classes.dex */
public class rp extends ri {
    public ArrayList aI = new ArrayList();

    @Override // defpackage.ri
    public final void S(iru iruVar) {
        super.S(iruVar);
        int size = this.aI.size();
        for (int i = 0; i < size; i++) {
            ((ri) this.aI.get(i)).S(iruVar);
        }
    }

    public void T() {
        ArrayList arrayList = this.aI;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ri riVar = (ri) this.aI.get(i);
                if (riVar instanceof rp) {
                    ((rp) riVar).T();
                }
            }
        }
    }

    public final void Y(ri riVar) {
        this.aI.remove(riVar);
        riVar.s();
    }

    @Override // defpackage.ri
    public void s() {
        this.aI.clear();
        super.s();
    }
}
