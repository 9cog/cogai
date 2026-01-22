package defpackage;
/* compiled from: PG */
/* renamed from: elt  reason: default package */
/* loaded from: classes.dex */
public final class elt extends elw {
    private final long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public elt(int i, String str, long j) {
        super(i, str);
        ogo.e(str, "key");
        this.c = j;
    }

    @Override // defpackage.elw
    /* renamed from: a */
    public final Long b() {
        return Long.valueOf(this.c);
    }

    @Override // defpackage.elw
    public final void c(eln elnVar) {
        ogo.e(elnVar, "callback");
        elnVar.h(this.a, this.b, b().longValue());
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.elw
    public final elw d(ftc ftcVar) {
        ogo.e(ftcVar, "manager");
        long longValue = b().longValue();
        String str = this.b;
        ogo.e(str, "key");
        int i = this.a;
        ekh ekhVar = (ekh) ftcVar.a.get(Integer.valueOf(i));
        if (ekhVar != null) {
            if (true != (ekhVar instanceof ekg)) {
                ekhVar = null;
            }
            ekg ekgVar = (ekg) ekhVar;
            if (ekgVar != null) {
                long f = ekgVar.f(str, longValue);
                return new elt(this.a, this.b, f);
            }
            int i2 = ogx.a;
            ogj ogjVar = new ogj(ekg.class);
            throw new IllegalArgumentException("Delegate registered with id: " + i + " is does not implement " + ogjVar);
        }
        throw new IllegalArgumentException(a.ak(i, "No delegate registered with id: "));
    }

    @Override // defpackage.elw
    public final void e(ftc ftcVar) {
        ogo.e(ftcVar, "manager");
        ftcVar.C(this.a, this.b, b().longValue());
    }
}
