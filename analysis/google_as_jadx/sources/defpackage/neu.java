package defpackage;
/* compiled from: PG */
/* renamed from: neu  reason: default package */
/* loaded from: classes.dex */
public final class neu implements jio {
    private final jin a;
    private nev b = new nev();

    public neu(jin jinVar) {
        this.a = jinVar;
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ Object a() {
        nev nevVar = this.b;
        this.b = new nev();
        return nevVar;
    }

    @Override // defpackage.jio
    public final String b() {
        return "MobileDataDownload";
    }

    @Override // defpackage.jio
    public final String[] c() {
        return new String[]{"MobileDataDownload__default_log_sample_interval", "MobileDataDownload__enable_scheduled_tasks", "MobileDataDownload__group_stats_log_sample_interval", "MobileDataDownload__storage_stats_log_sample_interval"};
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ void d() {
        jin jinVar = this.a;
        this.b.a = jinVar.d("MobileDataDownload__default_log_sample_interval", 0L);
        jin jinVar2 = this.a;
        this.b.b = jinVar2.b("MobileDataDownload__enable_scheduled_tasks", true);
        jin jinVar3 = this.a;
        this.b.c = jinVar3.d("MobileDataDownload__group_stats_log_sample_interval", 0L);
        jin jinVar4 = this.a;
        this.b.d = jinVar4.d("MobileDataDownload__storage_stats_log_sample_interval", 0L);
    }
}
