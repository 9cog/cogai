package defpackage;
/* compiled from: PG */
/* renamed from: oje  reason: default package */
/* loaded from: classes.dex */
public class oje extends olt implements olm, oei, okh, okn {
    public final oeo a;

    public oje(oeo oeoVar, boolean z) {
        super(z);
        I((olm) oeoVar.get(olm.c));
        this.a = oeoVar.plus(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.olt
    public final String a() {
        return String.valueOf(okl.a(this)).concat(" was cancelled");
    }

    @Override // defpackage.olt
    public String b() {
        okf okfVar;
        String str;
        String str2 = null;
        if (okk.a) {
            oeo oeoVar = this.a;
            if (((okf) oeoVar.get(okf.b)) != null) {
                okg okgVar = (okg) oeoVar.get(okg.b);
                if (okgVar != null) {
                    str = okgVar.a;
                } else {
                    str = "coroutine";
                }
                str2 = str + "#" + okfVar.a;
            }
        }
        if (str2 == null) {
            return okl.a(this);
        }
        return "\"" + str2 + "\":" + okl.a(this);
    }

    @Override // defpackage.okh
    public final oeo bJ() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void bL(Object obj) {
        bR(obj);
    }

    @Override // defpackage.olt
    public final void bM(Throwable th) {
        ogy.Y(this.a, th);
    }

    @Override // defpackage.oei
    public final void bN(Object obj) {
        Object C = C(ogy.aa(obj));
        if (C == olu.b) {
            return;
        }
        bL(C);
    }

    @Override // defpackage.okn
    public final Object bO() {
        return A();
    }

    @Override // defpackage.oei
    public final oeo e() {
        return this.a;
    }

    @Override // defpackage.olt
    protected final void k(Object obj) {
        if (obj instanceof ojv) {
            ojv ojvVar = (ojv) obj;
            i(ojvVar.b, ojvVar.c.b());
            return;
        }
        j(obj);
    }

    @Override // defpackage.okn
    public final Object l(oei oeiVar) {
        return y(oeiVar);
    }

    protected void j(Object obj) {
    }

    protected void i(Throwable th, boolean z) {
    }
}
