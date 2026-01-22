package defpackage;
/* compiled from: PG */
/* renamed from: elu  reason: default package */
/* loaded from: classes.dex */
public final class elu extends elw {
    private final String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public elu(int i, String str, String str2) {
        super(i, str);
        ogo.e(str, "key");
        this.c = str2;
    }

    @Override // defpackage.elw
    public final /* synthetic */ Object b() {
        return this.c;
    }

    @Override // defpackage.elw
    public final void c(eln elnVar) {
        ogo.e(elnVar, "callback");
        elnVar.i(this.a, this.b, this.c);
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.elw
    public final elw d(ftc ftcVar) {
        ogo.e(ftcVar, "manager");
        String str = this.b;
        ogo.e(str, "key");
        int i = this.a;
        ekh ekhVar = (ekh) ftcVar.a.get(Integer.valueOf(i));
        if (ekhVar != null) {
            if (true != (ekhVar instanceof ekk)) {
                ekhVar = null;
            }
            ekk ekkVar = (ekk) ekhVar;
            if (ekkVar != null) {
                String i2 = ekkVar.i(str, this.c);
                return new elu(this.a, this.b, i2);
            }
            int i3 = ogx.a;
            ogj ogjVar = new ogj(ekk.class);
            throw new IllegalArgumentException("Delegate registered with id: " + i + " is does not implement " + ogjVar);
        }
        throw new IllegalArgumentException(a.ak(i, "No delegate registered with id: "));
    }

    @Override // defpackage.elw
    public final void e(ftc ftcVar) {
        ogo.e(ftcVar, "manager");
        ftcVar.D(this.a, this.b, this.c);
    }
}
