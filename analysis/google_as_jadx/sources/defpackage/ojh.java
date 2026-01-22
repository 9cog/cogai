package defpackage;
/* compiled from: PG */
/* renamed from: ojh  reason: default package */
/* loaded from: classes.dex */
public final class ojh implements ojn {
    private final ojg[] a;

    public ojh(ojg[] ojgVarArr) {
        this.a = ojgVarArr;
    }

    public final void a() {
        int i = 0;
        while (true) {
            ojg[] ojgVarArr = this.a;
            if (i < ojgVarArr.length) {
                oku okuVar = ojgVarArr[i].a;
                if (okuVar == null) {
                    ogo.h("handle");
                    okuVar = null;
                }
                okuVar.bC();
                i++;
            } else {
                return;
            }
        }
    }

    @Override // defpackage.ojn
    public final void b(Throwable th) {
        a();
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + "]";
    }
}
