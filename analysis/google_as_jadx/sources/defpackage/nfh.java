package defpackage;
/* compiled from: PG */
/* renamed from: nfh  reason: default package */
/* loaded from: classes.dex */
public final class nfh implements jio {
    private final jin a;
    private nfi b = new nfi();

    public nfh(jin jinVar) {
        this.a = jinVar;
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ Object a() {
        nfi nfiVar = this.b;
        this.b = new nfi();
        return nfiVar;
    }

    @Override // defpackage.jio
    public final String b() {
        return "Screenshot";
    }

    @Override // defpackage.jio
    public final String[] c() {
        return new String[]{"Screenshot__can_use_gms_core_to_save_boarding_pass", "Screenshot__can_use_gpay_to_save_boarding_pass", "Screenshot__enable_add_to_wallet_title", "Screenshot__enable_barhopper_late_loading", "Screenshot__enable_covid_card_action", "Screenshot__enable_covid_card_inflate_buffer", "Screenshot__enable_in_work_profile", "Screenshot__enable_jwt_private_key_early_loading", "Screenshot__enable_lens_screenshots_search_action", "Screenshot__enable_lens_screenshots_similar_styles_action", "Screenshot__enable_lens_screenshots_translate_action", "Screenshot__enable_quick_share_smart_action", "Screenshot__enable_screenshot_notification_smart_actions", "Screenshot__enable_walletable_resource_intent", "Screenshot__kill_switch_lens_screenshot", "Screenshot__min_lens_screenshots_agsa_app_version", "Screenshot__screenshot_boarding_pass_tsa_precheck_url"};
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ void d() {
        jin jinVar = this.a;
        this.b.a = jinVar.b("Screenshot__can_use_gms_core_to_save_boarding_pass", false);
        jin jinVar2 = this.a;
        this.b.b = jinVar2.b("Screenshot__can_use_gpay_to_save_boarding_pass", true);
        jin jinVar3 = this.a;
        this.b.c = jinVar3.b("Screenshot__enable_add_to_wallet_title", false);
        jin jinVar4 = this.a;
        this.b.d = jinVar4.b("Screenshot__enable_barhopper_late_loading", false);
        jin jinVar5 = this.a;
        this.b.e = jinVar5.b("Screenshot__enable_covid_card_action", false);
        jin jinVar6 = this.a;
        this.b.f = jinVar6.b("Screenshot__enable_covid_card_inflate_buffer", false);
        jin jinVar7 = this.a;
        this.b.g = jinVar7.b("Screenshot__enable_in_work_profile", false);
        jin jinVar8 = this.a;
        this.b.h = jinVar8.b("Screenshot__enable_jwt_private_key_early_loading", false);
        jin jinVar9 = this.a;
        this.b.i = jinVar9.b("Screenshot__enable_lens_screenshots_search_action", false);
        jin jinVar10 = this.a;
        this.b.j = jinVar10.b("Screenshot__enable_lens_screenshots_similar_styles_action", false);
        jin jinVar11 = this.a;
        this.b.k = jinVar11.b("Screenshot__enable_lens_screenshots_translate_action", false);
        jin jinVar12 = this.a;
        this.b.l = jinVar12.b("Screenshot__enable_quick_share_smart_action", false);
        jin jinVar13 = this.a;
        this.b.m = jinVar13.b("Screenshot__enable_screenshot_notification_smart_actions", false);
        jin jinVar14 = this.a;
        this.b.n = jinVar14.b("Screenshot__enable_walletable_resource_intent", false);
        jin jinVar15 = this.a;
        this.b.o = jinVar15.b("Screenshot__kill_switch_lens_screenshot", false);
        jin jinVar16 = this.a;
        this.b.p = jinVar16.d("Screenshot__min_lens_screenshots_agsa_app_version", 301099153L);
        jin jinVar17 = this.a;
        nfi nfiVar = this.b;
        nfiVar.q = jinVar17.e("Screenshot__screenshot_boarding_pass_tsa_precheck_url", "");
        String str = nfiVar.q;
    }
}
