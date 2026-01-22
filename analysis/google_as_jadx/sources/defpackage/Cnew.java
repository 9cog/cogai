package defpackage;
/* compiled from: PG */
/* renamed from: new  reason: invalid class name and default package */
/* loaded from: classes.dex */
public final class Cnew implements jio {
    private final jin a;
    private nex b = new nex();

    public Cnew(jin jinVar) {
        this.a = jinVar;
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ Object a() {
        nex nexVar = this.b;
        this.b = new nex();
        return nexVar;
    }

    @Override // defpackage.jio
    public final String b() {
        return "Overview";
    }

    @Override // defpackage.jio
    public final String[] c() {
        return new String[]{"Overview__enable_assist_parser", "Overview__enable_barcode_detection", "Overview__enable_content_classification_actions", "Overview__enable_contextual_chip", "Overview__enable_contextual_chip_related_apps", "Overview__enable_image_search", "Overview__enable_image_selection", "Overview__enable_japanese_ocr", "Overview__enable_lens_r_overview_long_press", "Overview__enable_lens_r_overview_select_mode", "Overview__enable_lens_r_overview_similar_styles_action", "Overview__enable_lens_r_overview_translate_action", "Overview__enable_matchmaker", "Overview__enable_overview", "Overview__enable_pir_clearcut_logging", "Overview__enable_pir_download_constraints", "Overview__enable_pir_westworld_logging", "Overview__enable_proactive_hints", "Overview__enable_save_and_copy", "Overview__enable_superpacks_download", "Overview__enable_superpacks_pir_protocol", "Overview__enable_uncaught_exception_counter", "Overview__enable_vkp", "Overview__kill_switch_lens_r_overview", "Overview__min_entity_topicality_score", "Overview__min_lens_agsa_app_version"};
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ void d() {
        jin jinVar = this.a;
        this.b.a = jinVar.b("Overview__enable_assist_parser", false);
        jin jinVar2 = this.a;
        this.b.b = jinVar2.b("Overview__enable_barcode_detection", false);
        jin jinVar3 = this.a;
        this.b.c = jinVar3.b("Overview__enable_content_classification_actions", false);
        jin jinVar4 = this.a;
        this.b.d = jinVar4.b("Overview__enable_contextual_chip", false);
        jin jinVar5 = this.a;
        this.b.e = jinVar5.b("Overview__enable_contextual_chip_related_apps", false);
        jin jinVar6 = this.a;
        this.b.f = jinVar6.b("Overview__enable_image_search", false);
        jin jinVar7 = this.a;
        this.b.g = jinVar7.b("Overview__enable_image_selection", true);
        jin jinVar8 = this.a;
        this.b.h = jinVar8.b("Overview__enable_japanese_ocr", false);
        jin jinVar9 = this.a;
        this.b.i = jinVar9.b("Overview__enable_lens_r_overview_long_press", false);
        jin jinVar10 = this.a;
        this.b.j = jinVar10.b("Overview__enable_lens_r_overview_select_mode", false);
        jin jinVar11 = this.a;
        this.b.k = jinVar11.b("Overview__enable_lens_r_overview_similar_styles_action", false);
        jin jinVar12 = this.a;
        this.b.l = jinVar12.b("Overview__enable_lens_r_overview_translate_action", false);
        jin jinVar13 = this.a;
        this.b.m = jinVar13.b("Overview__enable_matchmaker", true);
        jin jinVar14 = this.a;
        this.b.n = jinVar14.b("Overview__enable_overview", true);
        jin jinVar15 = this.a;
        this.b.o = jinVar15.b("Overview__enable_pir_clearcut_logging", true);
        jin jinVar16 = this.a;
        this.b.p = jinVar16.b("Overview__enable_pir_download_constraints", false);
        jin jinVar17 = this.a;
        this.b.q = jinVar17.b("Overview__enable_pir_westworld_logging", true);
        this.b.r = this.a.b("Overview__enable_proactive_hints", false);
        this.b.s = this.a.b("Overview__enable_save_and_copy", false);
        this.b.t = this.a.b("Overview__enable_superpacks_download", true);
        this.b.u = this.a.b("Overview__enable_superpacks_pir_protocol", true);
        this.b.v = this.a.b("Overview__enable_uncaught_exception_counter", true);
        this.b.w = this.a.b("Overview__enable_vkp", false);
        this.b.x = this.a.b("Overview__kill_switch_lens_r_overview", false);
        this.b.y = this.a.c("Overview__min_entity_topicality_score", 0.0d);
        this.b.z = this.a.d("Overview__min_lens_agsa_app_version", 301084649L);
    }
}
