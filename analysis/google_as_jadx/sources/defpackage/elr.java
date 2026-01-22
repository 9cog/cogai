package defpackage;
/* compiled from: PG */
/* renamed from: elr  reason: default package */
/* loaded from: classes.dex */
public final class elr extends elw {
    private final boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public elr(int i, String str, boolean z) {
        super(i, str);
        ogo.e(str, "key");
        this.c = z;
    }

    @Override // defpackage.elw
    /* renamed from: a */
    public final Boolean b() {
        return Boolean.valueOf(this.c);
    }

    @Override // defpackage.elw
    public final void c(eln elnVar) {
        ogo.e(elnVar, "callback");
        elnVar.e(this.a, this.b, b().booleanValue());
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.elw
    public final elw d(ftc ftcVar) {
        ogo.e(ftcVar, "manager");
        boolean booleanValue = b().booleanValue();
        String str = this.b;
        ogo.e(str, "key");
        int i = this.a;
        ekh ekhVar = (ekh) ftcVar.a.get(Integer.valueOf(i));
        if (ekhVar != null) {
            if (true != (ekhVar instanceof ekb)) {
                ekhVar = null;
            }
            ekb ekbVar = (ekb) ekhVar;
            if (ekbVar != null) {
                boolean c = ekbVar.c(str, booleanValue);
                return new elr(this.a, this.b, c);
            }
            int i2 = ogx.a;
            ogj ogjVar = new ogj(ekb.class);
            throw new IllegalArgumentException("Delegate registered with id: " + i + " is does not implement " + ogjVar);
        }
        throw new IllegalArgumentException(a.ak(i, "No delegate registered with id: "));
    }

    @Override // defpackage.elw
    public final void e(ftc ftcVar) {
        ogo.e(ftcVar, "manager");
        ftcVar.B(this.a, this.b, b().booleanValue());
    }
}
