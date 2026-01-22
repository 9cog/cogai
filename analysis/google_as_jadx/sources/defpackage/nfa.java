package defpackage;
/* compiled from: PG */
/* renamed from: nfa  reason: default package */
/* loaded from: classes.dex */
public final class nfa implements jio {
    private final jin a;
    private nfb b = new nfb();

    public nfa(jin jinVar) {
        this.a = jinVar;
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ Object a() {
        nfb nfbVar = this.b;
        this.b = new nfb();
        return nfbVar;
    }

    @Override // defpackage.jio
    public final String b() {
        return "PccStorageStats";
    }

    @Override // defpackage.jio
    public final String[] c() {
        return new String[]{"PccStorageStats__directory_report_known_directory_names", "PccStorageStats__directory_report_search_depth", "PccStorageStats__enable_pcc_storage_stats", "PccStorageStats__worker_repeat_interval_minutes"};
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ void d() {
        jin jinVar = this.a;
        nfb nfbVar = this.b;
        nfbVar.a = jinVar.e("PccStorageStats__directory_report_known_directory_names", "");
        String str = nfbVar.a;
        jin jinVar2 = this.a;
        this.b.b = jinVar2.d("PccStorageStats__directory_report_search_depth", 10L);
        jin jinVar3 = this.a;
        this.b.c = jinVar3.b("PccStorageStats__enable_pcc_storage_stats", false);
        jin jinVar4 = this.a;
        this.b.d = jinVar4.d("PccStorageStats__worker_repeat_interval_minutes", 1440L);
    }
}
