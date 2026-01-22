package defpackage;
/* compiled from: PG */
/* renamed from: ney  reason: default package */
/* loaded from: classes.dex */
public final class ney implements jio {
    private final jin a;
    private nez b = new nez();

    public ney(jin jinVar) {
        this.a = jinVar;
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ Object a() {
        nez nezVar = this.b;
        this.b = new nez();
        return nezVar;
    }

    @Override // defpackage.jio
    public final String b() {
        return "PccFlogger";
    }

    @Override // defpackage.jio
    public final String[] c() {
        return new String[]{"PccFlogger__enable_flogger_redaction", "PccFlogger__enable_pcc_flogger_backend"};
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ void d() {
        jin jinVar = this.a;
        this.b.a = jinVar.b("PccFlogger__enable_flogger_redaction", false);
        jin jinVar2 = this.a;
        this.b.b = jinVar2.b("PccFlogger__enable_pcc_flogger_backend", false);
    }
}
