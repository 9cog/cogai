package defpackage;
/* compiled from: PG */
/* renamed from: olo  reason: default package */
/* loaded from: classes.dex */
public class olo extends olt implements olm {
    private final boolean a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public olo() {
        super(true);
        ojs ojsVar;
        olt e;
        ojs ojsVar2;
        boolean z = true;
        I(null);
        ojr E = E();
        if (E instanceof ojs) {
            ojsVar = (ojs) E;
        } else {
            ojsVar = null;
        }
        if (ojsVar != null && (e = ojsVar.e()) != null) {
            while (!e.bz()) {
                ojr E2 = e.E();
                if (E2 instanceof ojs) {
                    ojsVar2 = (ojs) E2;
                } else {
                    ojsVar2 = null;
                }
                if (ojsVar2 != null) {
                    e = ojsVar2.e();
                    if (e == null) {
                    }
                }
            }
            this.a = z;
        }
        z = false;
        this.a = z;
    }

    @Override // defpackage.olt
    public final boolean bA() {
        return true;
    }

    @Override // defpackage.olt
    public final boolean bz() {
        return this.a;
    }
}
