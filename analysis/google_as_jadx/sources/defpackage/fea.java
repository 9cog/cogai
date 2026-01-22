package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: fea  reason: default package */
/* loaded from: classes.dex */
public final class fea implements fdc {
    public final boolean a;
    private final ofi b;

    public fea(ofi ofiVar, boolean z) {
        this.b = ofiVar;
        this.a = z;
    }

    @Override // defpackage.fdc
    public final ewx e(ewx ewxVar) {
        ogo.e(ewxVar, "predictionUpdate");
        obr.aH(ewxVar.b, new fdz(this, (Set) this.b.a()));
        return ewxVar;
    }

    public /* synthetic */ fea(ofi ofiVar) {
        this(ofiVar, false);
    }
}
