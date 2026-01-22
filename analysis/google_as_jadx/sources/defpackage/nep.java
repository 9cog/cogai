package defpackage;
/* compiled from: PG */
/* renamed from: nep  reason: default package */
/* loaded from: classes.dex */
public final class nep implements jio {
    private final jin a;
    private neq b = new neq();

    public nep(jin jinVar) {
        this.a = jinVar;
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ Object a() {
        neq neqVar = this.b;
        this.b = new neq();
        return neqVar;
    }

    @Override // defpackage.jio
    public final String b() {
        return "ChroniclePolicy";
    }

    @Override // defpackage.jio
    public final String[] c() {
        return new String[]{"ChroniclePolicy__disable_chronicle_data_removal_request_listener", "ChroniclePolicy__emergency_disable", "ChroniclePolicy__fail_new_connections"};
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ void d() {
        jin jinVar = this.a;
        this.b.a = jinVar.b("ChroniclePolicy__disable_chronicle_data_removal_request_listener", false);
        jin jinVar2 = this.a;
        this.b.b = jinVar2.b("ChroniclePolicy__emergency_disable", false);
        jin jinVar3 = this.a;
        this.b.c = jinVar3.b("ChroniclePolicy__fail_new_connections", false);
    }
}
