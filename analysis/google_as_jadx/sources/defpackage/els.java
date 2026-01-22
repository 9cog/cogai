package defpackage;
/* compiled from: PG */
/* renamed from: els  reason: default package */
/* loaded from: classes.dex */
public final class els extends elw {
    private final int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public els(int i, String str, int i2) {
        super(i, str);
        ogo.e(str, "key");
        this.c = i2;
    }

    @Override // defpackage.elw
    /* renamed from: a */
    public final Integer b() {
        return Integer.valueOf(this.c);
    }

    @Override // defpackage.elw
    public final void c(eln elnVar) {
        ogo.e(elnVar, "callback");
        elnVar.g(this.a, this.b, b().intValue());
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.elw
    public final elw d(ftc ftcVar) {
        ogo.e(ftcVar, "manager");
        int intValue = b().intValue();
        String str = this.b;
        ogo.e(str, "key");
        int i = this.a;
        ekh ekhVar = (ekh) ftcVar.a.get(Integer.valueOf(i));
        if (ekhVar != null) {
            if (true != (ekhVar instanceof ekf)) {
                ekhVar = null;
            }
            ekf ekfVar = (ekf) ekhVar;
            if (ekfVar != null) {
                int d = ekfVar.d(str, intValue);
                return new els(this.a, this.b, d);
            }
            int i2 = ogx.a;
            ogj ogjVar = new ogj(ekf.class);
            throw new IllegalArgumentException("Delegate registered with id: " + i + " is does not implement " + ogjVar);
        }
        throw new IllegalArgumentException(a.ak(i, "No delegate registered with id: "));
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.elw
    public final void e(ftc ftcVar) {
        ogo.e(ftcVar, "manager");
        int intValue = b().intValue();
        String str = this.b;
        ogo.e(str, "key");
        int i = this.a;
        ekh ekhVar = (ekh) ftcVar.a.get(Integer.valueOf(i));
        if (ekhVar != null) {
            if (true != (ekhVar instanceof ekf)) {
                ekhVar = null;
            }
            ekf ekfVar = (ekf) ekhVar;
            if (ekfVar != null) {
                ekfVar.e(str, intValue);
                return;
            }
            int i2 = ogx.a;
            ogj ogjVar = new ogj(ekf.class);
            throw new IllegalArgumentException("Delegate registered with id: " + i + " is does not implement " + ogjVar);
        }
        throw new IllegalArgumentException(a.ak(i, "No delegate registered with id: "));
    }
}
