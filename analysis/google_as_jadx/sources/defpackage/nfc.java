package defpackage;
/* compiled from: PG */
/* renamed from: nfc  reason: default package */
/* loaded from: classes.dex */
public final class nfc implements jio {
    private final jin a;
    private nfd b = new nfd();

    public nfc(jin jinVar) {
        this.a = jinVar;
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ Object a() {
        nfd nfdVar = this.b;
        this.b = new nfd();
        return nfdVar;
    }

    @Override // defpackage.jio
    public final String b() {
        return "Pecan";
    }

    @Override // defpackage.jio
    public final String[] c() {
        return new String[]{"Pecan__disable_launcher_state_listener", "Pecan__emergency_disable_feature_bc_translate", "Pecan__emergency_disable_feature_interests_model_kg_entity", "Pecan__emergency_disable_feature_live_caption_asr_biasing", "Pecan__emergency_disable_feature_next_conversation", "Pecan__emergency_disable_feature_people_suggest", "Pecan__emergency_disable_feature_safecomm", "Pecan__emergency_disable_feature_smart_dictation", "Pecan__enable_pecan", "Pecan__enable_pecan_async_data_storage", "Pecan__enable_pecan_context_recorder", "Pecan__enable_pecan_context_text_classifier", "Pecan__enable_pecan_plugins", "Pecan__enable_pecan_scroll", "Pecan__enable_pecan_search_suggestion", "Pecan__scroll_delay_in_millis"};
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ void d() {
        jin jinVar = this.a;
        this.b.a = jinVar.b("Pecan__disable_launcher_state_listener", true);
        jin jinVar2 = this.a;
        this.b.b = jinVar2.b("Pecan__emergency_disable_feature_bc_translate", false);
        jin jinVar3 = this.a;
        this.b.c = jinVar3.b("Pecan__emergency_disable_feature_interests_model_kg_entity", false);
        jin jinVar4 = this.a;
        this.b.d = jinVar4.b("Pecan__emergency_disable_feature_live_caption_asr_biasing", false);
        jin jinVar5 = this.a;
        this.b.e = jinVar5.b("Pecan__emergency_disable_feature_next_conversation", false);
        jin jinVar6 = this.a;
        this.b.f = jinVar6.b("Pecan__emergency_disable_feature_people_suggest", false);
        jin jinVar7 = this.a;
        this.b.g = jinVar7.b("Pecan__emergency_disable_feature_safecomm", false);
        jin jinVar8 = this.a;
        this.b.h = jinVar8.b("Pecan__emergency_disable_feature_smart_dictation", false);
        jin jinVar9 = this.a;
        this.b.i = jinVar9.b("Pecan__enable_pecan", true);
        jin jinVar10 = this.a;
        this.b.j = jinVar10.b("Pecan__enable_pecan_async_data_storage", false);
        jin jinVar11 = this.a;
        this.b.k = jinVar11.b("Pecan__enable_pecan_context_recorder", false);
        jin jinVar12 = this.a;
        this.b.l = jinVar12.b("Pecan__enable_pecan_context_text_classifier", false);
        jin jinVar13 = this.a;
        this.b.m = jinVar13.b("Pecan__enable_pecan_plugins", false);
        jin jinVar14 = this.a;
        this.b.n = jinVar14.b("Pecan__enable_pecan_scroll", true);
        jin jinVar15 = this.a;
        this.b.o = jinVar15.b("Pecan__enable_pecan_search_suggestion", false);
        jin jinVar16 = this.a;
        this.b.p = jinVar16.d("Pecan__scroll_delay_in_millis", 0L);
    }
}
