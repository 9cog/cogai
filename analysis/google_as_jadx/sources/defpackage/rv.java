package defpackage;
/* compiled from: PG */
/* renamed from: rv  reason: default package */
/* loaded from: classes.dex */
public final class rv extends ru {
    public int m;

    public rv(sc scVar) {
        super(scVar);
        int i;
        if (true != (scVar instanceof rz)) {
            i = 3;
        } else {
            i = 2;
        }
        this.l = i;
    }

    @Override // defpackage.ru
    public final void c(int i) {
        if (!this.i) {
            this.i = true;
            this.f = i;
            for (rs rsVar : this.j) {
                rsVar.f();
            }
        }
    }
}
