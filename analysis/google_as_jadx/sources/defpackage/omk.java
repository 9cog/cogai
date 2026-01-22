package defpackage;
/* compiled from: PG */
/* renamed from: omk  reason: default package */
/* loaded from: classes.dex */
public final class omk extends oro {
    private final ThreadLocal b;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public omk(oeo oeoVar, oei oeiVar) {
        super(r0, oeiVar);
        oeo oeoVar2;
        if (oeoVar.get(oml.a) == null) {
            oeoVar2 = oeoVar.plus(oml.a);
        } else {
            oeoVar2 = oeoVar;
        }
        this.b = new ThreadLocal();
        if (!(oeiVar.e().get(oek.b) instanceof okd)) {
            Object b = oru.b(oeoVar, null);
            oru.c(oeoVar, b);
            R(oeoVar, b);
        }
    }

    public final void R(oeo oeoVar, Object obj) {
        this.threadLocalIsSet = true;
        this.b.set(new ocb(oeoVar, obj));
    }

    public final boolean S() {
        boolean z;
        if (this.threadLocalIsSet && this.b.get() == null) {
            z = true;
        } else {
            z = false;
        }
        this.b.remove();
        if (!z) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.oro, defpackage.oje
    public final void bL(Object obj) {
        if (this.threadLocalIsSet) {
            ocb ocbVar = (ocb) this.b.get();
            if (ocbVar != null) {
                oru.c((oeo) ocbVar.a, ocbVar.b);
            }
            this.b.remove();
        }
        Object Z = ogy.Z(obj, this.e);
        oei oeiVar = this.e;
        oeo e = oeiVar.e();
        omk omkVar = null;
        Object b = oru.b(e, null);
        if (b != oru.a) {
            omkVar = okb.c(oeiVar, e, b);
        }
        try {
            this.e.bN(Z);
            if (omkVar != null && !omkVar.S()) {
                return;
            }
            oru.c(e, b);
        } catch (Throwable th) {
            if (omkVar == null || omkVar.S()) {
                oru.c(e, b);
            }
            throw th;
        }
    }
}
