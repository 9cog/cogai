package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nu  reason: default package */
/* loaded from: classes.dex */
public final class nu implements aba, my {
    final /* synthetic */ nx a;
    private final aaz b;
    private final nq c;
    private my d;

    public nu(nx nxVar, aaz aazVar, nq nqVar) {
        ogo.e(aazVar, "lifecycle");
        ogo.e(nqVar, "onBackPressedCallback");
        this.a = nxVar;
        this.b = aazVar;
        this.c = nqVar;
        aazVar.a(this);
    }

    @Override // defpackage.aba
    public final void a(abc abcVar, aax aaxVar) {
        if (aaxVar == aax.ON_START) {
            nx nxVar = this.a;
            nq nqVar = this.c;
            ogo.e(nqVar, "onBackPressedCallback");
            nxVar.a.add(nqVar);
            nv nvVar = new nv(nxVar, nqVar);
            nqVar.e(nvVar);
            nxVar.e();
            nqVar.d = new nw(nxVar, 0);
            this.d = nvVar;
        } else if (aaxVar == aax.ON_STOP) {
            my myVar = this.d;
            if (myVar != null) {
                myVar.b();
            }
        } else if (aaxVar == aax.ON_DESTROY) {
            b();
        }
    }

    @Override // defpackage.my
    public final void b() {
        this.b.d(this);
        this.c.f(this);
        my myVar = this.d;
        if (myVar != null) {
            myVar.b();
        }
        this.d = null;
    }
}
