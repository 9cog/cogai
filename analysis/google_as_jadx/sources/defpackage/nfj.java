package defpackage;
/* compiled from: PG */
/* renamed from: nfj  reason: default package */
/* loaded from: classes.dex */
public final class nfj implements jio {
    private final jin a;
    private nfk b = new nfk();

    public nfj(jin jinVar) {
        this.a = jinVar;
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ Object a() {
        nfk nfkVar = this.b;
        this.b = new nfk();
        return nfkVar;
    }

    @Override // defpackage.jio
    public final String b() {
        return "Superpacks";
    }

    @Override // defpackage.jio
    public final String[] c() {
        return new String[]{"Superpacks__download_job_enabled", "Superpacks__require_battery_not_low_by_default", "Superpacks__require_charging_by_default", "Superpacks__require_idle_by_default", "Superpacks__require_wifi_by_default", "Superpacks__use_astrea_http_downloader_transport", "Superpacks__use_astrea_pir_downloader_transport", "Superpacks__use_logging_listener"};
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ void d() {
        jin jinVar = this.a;
        this.b.a = jinVar.b("Superpacks__download_job_enabled", true);
        jin jinVar2 = this.a;
        this.b.b = jinVar2.b("Superpacks__require_battery_not_low_by_default", false);
        jin jinVar3 = this.a;
        this.b.c = jinVar3.b("Superpacks__require_charging_by_default", true);
        jin jinVar4 = this.a;
        this.b.d = jinVar4.b("Superpacks__require_idle_by_default", true);
        jin jinVar5 = this.a;
        this.b.e = jinVar5.b("Superpacks__require_wifi_by_default", true);
        jin jinVar6 = this.a;
        this.b.f = jinVar6.b("Superpacks__use_astrea_http_downloader_transport", true);
        jin jinVar7 = this.a;
        this.b.g = jinVar7.b("Superpacks__use_astrea_pir_downloader_transport", false);
        jin jinVar8 = this.a;
        this.b.h = jinVar8.b("Superpacks__use_logging_listener", true);
    }
}
