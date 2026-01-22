package defpackage;
/* compiled from: PG */
/* renamed from: nfe  reason: default package */
/* loaded from: classes.dex */
public final class nfe implements jio {
    private final jin a;
    private nff b = new nff();

    public nfe(jin jinVar) {
        this.a = jinVar;
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ Object a() {
        nff nffVar = this.b;
        this.b = new nff();
        return nffVar;
    }

    @Override // defpackage.jio
    public final String b() {
        return "People";
    }

    @Override // defpackage.jio
    public final String[] c() {
        return new String[]{"People__cached_shortcuts_disabled_packages", "People__enable_app_search_people_indexing", "People__enable_call_log_signals", "People__enable_contact_only_contacts", "People__enable_contacts", "People__enable_contacts_birthday", "People__enable_dictation_client", "People__enable_hybrid_hotseat_client", "People__enable_notification_common", "People__enable_notification_signals", "People__enable_package_tracker", "People__enable_pecan_persistence", "People__enable_people_pecan", "People__enable_people_search_content", "People__enable_priority_suggestion_client", "People__enable_profile_signals", "People__enable_pwm_contact_info", "People__enable_query_scorer", "People__enable_sharesheet_client", "People__enable_sms_signals", "People__event_throttle_seconds", "People__hourly_bucket_expiration_days", "People__max_contact_count", "People__max_per_contact_event_count", "People__max_shortcut_count", "People__pecan_cell_disabled_packages", "People__people_relevance_score_threshold_high", "People__people_relevance_score_threshold_medium", "People__people_shortcuts_disabled_packages", "People__person_rfscore_decay_constant", "People__query_app_search_for_contacts", "People__query_scorer_jaccard_sim_score_coeff", "People__query_scorer_matched_index_penalty_coeff", "People__query_scorer_matched_index_score_coeff", "People__search_max_people_count", "People__use_common_store_for_search", "People__use_flow_for_callback", "People__use_people_db_entities"};
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ void d() {
        jin jinVar = this.a;
        nff nffVar = this.b;
        nffVar.a = jinVar.e("People__cached_shortcuts_disabled_packages", "com.kakao.talk");
        String str = nffVar.a;
        jin jinVar2 = this.a;
        this.b.b = jinVar2.b("People__enable_app_search_people_indexing", false);
        jin jinVar3 = this.a;
        this.b.c = jinVar3.b("People__enable_call_log_signals", true);
        jin jinVar4 = this.a;
        this.b.d = jinVar4.b("People__enable_contact_only_contacts", false);
        jin jinVar5 = this.a;
        this.b.e = jinVar5.b("People__enable_contacts", true);
        jin jinVar6 = this.a;
        this.b.f = jinVar6.b("People__enable_contacts_birthday", false);
        jin jinVar7 = this.a;
        this.b.g = jinVar7.b("People__enable_dictation_client", true);
        jin jinVar8 = this.a;
        this.b.h = jinVar8.b("People__enable_hybrid_hotseat_client", true);
        jin jinVar9 = this.a;
        this.b.i = jinVar9.b("People__enable_notification_common", true);
        jin jinVar10 = this.a;
        this.b.j = jinVar10.b("People__enable_notification_signals", false);
        jin jinVar11 = this.a;
        this.b.k = jinVar11.b("People__enable_package_tracker", true);
        jin jinVar12 = this.a;
        this.b.l = jinVar12.b("People__enable_pecan_persistence", false);
        jin jinVar13 = this.a;
        this.b.m = jinVar13.b("People__enable_people_pecan", true);
        jin jinVar14 = this.a;
        this.b.n = jinVar14.b("People__enable_people_search_content", true);
        jin jinVar15 = this.a;
        this.b.o = jinVar15.b("People__enable_priority_suggestion_client", true);
        jin jinVar16 = this.a;
        this.b.p = jinVar16.b("People__enable_profile_signals", true);
        this.b.q = this.a.b("People__enable_pwm_contact_info", false);
        this.b.r = this.a.b("People__enable_query_scorer", false);
        this.b.s = this.a.b("People__enable_sharesheet_client", true);
        this.b.t = this.a.b("People__enable_sms_signals", true);
        this.b.u = this.a.d("People__event_throttle_seconds", 300L);
        this.b.v = this.a.d("People__hourly_bucket_expiration_days", 14L);
        this.b.w = this.a.d("People__max_contact_count", 1000L);
        this.b.x = this.a.d("People__max_per_contact_event_count", 100L);
        this.b.y = this.a.d("People__max_shortcut_count", 300L);
        nff nffVar2 = this.b;
        nffVar2.z = this.a.e("People__pecan_cell_disabled_packages", "com.snapchat.android,org.thoughtcrime.securesms");
        String str2 = nffVar2.z;
        this.b.A = this.a.c("People__people_relevance_score_threshold_high", 0.4d);
        this.b.B = this.a.c("People__people_relevance_score_threshold_medium", 0.2d);
        nff nffVar3 = this.b;
        nffVar3.C = this.a.e("People__people_shortcuts_disabled_packages", "com.nextdoor,com.hotelscombined.mobile,com.spotify.music,com.ebay.mobile");
        String str3 = nffVar3.C;
        this.b.D = this.a.c("People__person_rfscore_decay_constant", 0.999998d);
        this.b.E = this.a.b("People__query_app_search_for_contacts", false);
        this.b.F = this.a.c("People__query_scorer_jaccard_sim_score_coeff", 0.4d);
        this.b.G = this.a.c("People__query_scorer_matched_index_penalty_coeff", 0.1d);
        this.b.H = this.a.c("People__query_scorer_matched_index_score_coeff", 0.2d);
        this.b.I = this.a.d("People__search_max_people_count", 5L);
        this.b.J = this.a.b("People__use_common_store_for_search", true);
        this.b.K = this.a.b("People__use_flow_for_callback", true);
        this.b.L = this.a.b("People__use_people_db_entities", false);
    }
}
