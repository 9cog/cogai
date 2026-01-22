package defpackage;
/* compiled from: PG */
/* renamed from: cjr  reason: default package */
/* loaded from: classes.dex */
public final class cjr extends hdv {
    public final hei aA;
    private final cjs aB = cjs.a;
    private lhz aC;
    private lhz aD;
    private lhz aE;
    private lhz aF;
    private lhz aG;
    private lhz aH;
    private lhz aI;
    static final heg a = new heg("Captions__available_for_download", "en-US");
    static final heg b = new heg("Captions__supported_languages", "en-US");
    static final heg c = new heg("Captions__supported_languages_beta_quality", "");
    static final heb d = new heb("Captions__enable", false);
    static final heb e = new heb("Captions__enable_augmented_modality_input", false);
    static final heb f = new heb("Captions__enable_augmented_modality", false);
    static final heb g = new heb("Captions__disable_augmented_modality_ip", false);
    static final heg h = new heg("Captions__augmented_modality_ip_model_bypass_package_list", "");
    static final heb i = new heb("Captions__enable_augmented_modality_ip_start_detection", false);
    static final heb j = new heb("Captions__enable_zero_day", false);
    static final heb k = new heb("Captions__disable_prod", false);
    static final heb l = new heb("Captions__surface_sound_events", false);
    static final heb m = new heb("Captions__enable_augmented_music", false);
    static final heb n = new heb("Captions__enable_punctuations", false);
    static final heb o = new heb("Captions__enable_setting_page", false);
    static final heb p = new heb("Captions__show_help_center_button", false);
    static final heb q = new heb("Captions__enable_clearcut_logging", false);
    static final heb r = new heb("Captions__disable_westworld_logging", false);
    static final heb s = new heb("Captions__enable_download_in_foreground", false);
    static final heb t = new heb("Captions__enable_augmented_modality_language_detection", false);
    static final heb u = new heb("Captions__enable_app_domain", false);
    static final heb v = new heb("Captions__enable_internal_punctuations", false);
    static final heb w = new heb("Captions__enable_text_transform", false);
    static final heb x = new heb("Captions__enable_multilang", false);
    static final heb y = new heb("Captions__enable_federated_analytics", false);
    static final heb z = new heb("Captions__enable_dual_display", false);
    static final heb A = new heb("Captions__enable_presentation_displays", false);
    static final heb B = new heb("Captions__enable_chat_app_biasing", false);
    static final heg C = new heg("Captions__chat_app_biasing_allow_list", "");
    static final heb D = new heb("Captions__support_external_captions_listeners", false);
    static final hee E = new hee("Captions__model_version_v1_2", 0);
    static final hee F = new hee("Captions__new_model_version", 0);
    static final hee G = new hee("Captions__new_model_version_advanced", 0);
    static final hee H = new hee("Captions__new_model_version_advanced_2022", 0);
    static final hee I = new hee("Captions__new_model_version_advanced_2023", 20230311);
    static final heb J = new heb("Captions__enable_new_model_version_advanced_2023", false);
    static final hee K = new hee("Captions__model_size_mb", 40);
    static final hee L = new hee("Captions__visibility_playing_duration_millis", 0);
    static final hee M = new hee("Captions__visibility_stopped_duration_millis", 0);
    static final hee N = new hee("Captions__captions_service_close_millis", 0);
    static final heg O = new heg("Captions__manifest_url_template", "");
    static final hed P = new hed("Captions__speech_threshold", Float.valueOf(0.0f));
    static final hee Q = new hee("Captions__restart_asr_timeout_minutes", 15);
    static final heg R = new heg("Captions__non_captionable_package_list", "");
    static final heg S = new heg("Captions__opt_out_package_list", "");
    static final hee T = new hee("Captions__captions_start_elapsed_millis", 500);
    static final hee U = new hee("Captions__lang_id_number_of_first_ignored_results", 100);
    static final hee V = new hee("Captions__lang_id_consistent_results_for_decision", 5);
    static final hee W = new hee("Captions__min_model_version_to_support_soda_punctuations", 20210314);
    static final hee X = new hee("Captions__min_model_version_to_support_soda_application_domain", 20210203);
    static final heb Y = new heb("Captions__enable_interests_model_asr_biasing", false);
    static final hee Z = new hee("Captions__translate_chip_dismiss_limit", 3);
    static final hee aa = new hee("Captions__translate_chip_hide_delays_duration_seconds", 20);
    static final heg ab = new heg("Captions__eos_translate_strategy", "ja");
    static final heg ac = new heg("Captions__interests_model_asr_biasing_package_list", "");
    static final heb ad = new heb("Captions__enable_enhanced_voice_dictation_biasing", false);
    static final heb ae = new heb("Captions__allow_use_public_speech_recognition", false);
    static final heb af = new heb("Captions__allow_box_x_axis_movement", false);
    static final heb ag = new heb("Captions__enable_adaptive_box_width", false);
    static final hee ah = new hee("Captions__non_transcribable_speech_cycle_threshold", 10);
    static final heb ai = new heb("Captions__enable_drag_and_double_tap_to_resize", false);
    static final heb aj = new heb("Captions__allow_voip_call_without_audio_recording", false);
    static final heb ak = new heb("Captions__enable_one_caption_experiment", false);
    static final heb al = new heb("Captions__enable_survey", false);
    static final heg am = new heg("Captions__survey_trigger_id", "");
    static final hee an = new hee("Captions__survey_times_of_conditions_met", 3);
    static final heg ao = new heg("Captions__survey_trigger_metadata", "");
    static final heb ap = new heb("Captions__enable_ec_integration", false);
    static final hee aq = new hee("Captions__ec_duration_threshold_millis", 1000);
    static final heg ar = new heg("Captions__ec_duration_keyword_list", "");
    static final hed as = new hed("Captions__ec_intensity_threshold", Float.valueOf(4.75f));
    static final heg at = new heg("Captions__ec_vb_thresholds", "");
    static final heg au = new heg("Captions__ec_supported_languages", "en-US");
    static final heb av = new heb("Captions__enable_activation_boost", false);
    static final heb aw = new heb("Captions__support_lang_id_disabled_after_dismissals", false);
    static final heb ax = new heb("Captions__support_backup_and_restore", false);
    static final hee ay = new hee("Captions__audio_buffer_size", 20);
    static final heg az = new heg("Captions__promo_chip_allow_list", "");

    public cjr(hei heiVar) {
        this.aA = heiVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0693  */
    @Override // defpackage.hdv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object a() {
        boolean z2;
        lhz lhzVar;
        lhz lhzVar2;
        lhz lhzVar3;
        String n2 = this.aA.n(a, this.aB.V);
        if (n2 != null) {
            String n3 = this.aA.n(b, this.aB.W);
            if (n3 != null) {
                String n4 = this.aA.n(c, this.aB.ad);
                if (n4 != null) {
                    if (this.aA.d(k, Boolean.valueOf(this.aB.s)).booleanValue()) {
                        if (!this.aA.d(d, Boolean.valueOf(this.aB.b)).booleanValue()) {
                            if (!this.aA.d(j, Boolean.valueOf(this.aB.l)).booleanValue()) {
                                z2 = false;
                                boolean booleanValue = this.aA.d(f, Boolean.valueOf(this.aB.w)).booleanValue();
                                boolean booleanValue2 = this.aA.d(g, Boolean.valueOf(this.aB.x)).booleanValue();
                                boolean booleanValue3 = this.aA.d(e, Boolean.valueOf(this.aB.K)).booleanValue();
                                boolean booleanValue4 = this.aA.d(i, Boolean.valueOf(this.aB.C)).booleanValue();
                                if (this.aE == null) {
                                    this.aE = cju.a(this.aA.n(h, this.aB.B));
                                }
                                lhzVar = this.aE;
                                if (lhzVar == null) {
                                    boolean booleanValue5 = this.aA.d(l, Boolean.valueOf(this.aB.h)).booleanValue();
                                    boolean booleanValue6 = this.aA.d(m, Boolean.valueOf(this.aB.A)).booleanValue();
                                    boolean booleanValue7 = this.aA.d(n, Boolean.valueOf(this.aB.m)).booleanValue();
                                    boolean booleanValue8 = this.aA.d(o, Boolean.valueOf(this.aB.c)).booleanValue();
                                    boolean booleanValue9 = this.aA.d(p, Boolean.valueOf(this.aB.k)).booleanValue();
                                    boolean booleanValue10 = this.aA.d(q, Boolean.valueOf(this.aB.d)).booleanValue();
                                    boolean booleanValue11 = this.aA.d(r, Boolean.valueOf(this.aB.r)).booleanValue();
                                    boolean booleanValue12 = this.aA.d(s, Boolean.valueOf(this.aB.q)).booleanValue();
                                    boolean booleanValue13 = this.aA.d(u, Boolean.valueOf(this.aB.L)).booleanValue();
                                    boolean booleanValue14 = this.aA.d(v, Boolean.valueOf(this.aB.M)).booleanValue();
                                    boolean booleanValue15 = this.aA.d(t, Boolean.valueOf(this.aB.ab)).booleanValue();
                                    boolean booleanValue16 = this.aA.d(w, Boolean.valueOf(this.aB.E)).booleanValue();
                                    boolean booleanValue17 = this.aA.d(x, Boolean.valueOf(this.aB.I)).booleanValue();
                                    boolean booleanValue18 = this.aA.d(y, Boolean.valueOf(this.aB.u)).booleanValue();
                                    boolean booleanValue19 = this.aA.d(z, Boolean.valueOf(this.aB.v)).booleanValue();
                                    boolean booleanValue20 = this.aA.d(A, Boolean.valueOf(this.aB.z)).booleanValue();
                                    boolean booleanValue21 = this.aA.d(B, Boolean.valueOf(this.aB.H)).booleanValue();
                                    if (this.aF == null) {
                                        this.aF = cju.a(this.aA.n(C, this.aB.R));
                                    }
                                    lhz lhzVar4 = this.aF;
                                    if (lhzVar4 != null) {
                                        boolean booleanValue22 = this.aA.d(D, Boolean.valueOf(this.aB.D)).booleanValue();
                                        int intValue = this.aA.j(E, Integer.valueOf(this.aB.i)).intValue();
                                        int intValue2 = this.aA.j(F, Integer.valueOf(this.aB.J)).intValue();
                                        int intValue3 = this.aA.j(G, Integer.valueOf(this.aB.P)).intValue();
                                        int intValue4 = this.aA.j(H, Integer.valueOf(this.aB.aa)).intValue();
                                        int intValue5 = this.aA.j(I, Integer.valueOf(this.aB.ag)).intValue();
                                        boolean booleanValue23 = this.aA.d(J, Boolean.valueOf(this.aB.ah)).booleanValue();
                                        int intValue6 = this.aA.j(K, Integer.valueOf(this.aB.o)).intValue();
                                        int intValue7 = this.aA.j(L, Integer.valueOf(this.aB.e)).intValue();
                                        int intValue8 = this.aA.j(M, Integer.valueOf(this.aB.f)).intValue();
                                        int intValue9 = this.aA.j(N, Integer.valueOf(this.aB.X)).intValue();
                                        String n5 = this.aA.n(O, this.aB.g);
                                        if (n5 != null) {
                                            float floatValue = this.aA.h(P, Float.valueOf(this.aB.j)).floatValue();
                                            int intValue10 = this.aA.j(Q, Integer.valueOf(this.aB.n)).intValue();
                                            if (this.aC == null) {
                                                this.aC = cju.a(this.aA.n(R, this.aB.p));
                                            }
                                            lhz lhzVar5 = this.aC;
                                            if (lhzVar5 != null) {
                                                if (this.aD == null) {
                                                    lhzVar2 = lhzVar5;
                                                    this.aD = cju.a(this.aA.n(S, this.aB.t));
                                                } else {
                                                    lhzVar2 = lhzVar5;
                                                }
                                                lhz lhzVar6 = this.aD;
                                                if (lhzVar6 != null) {
                                                    int intValue11 = this.aA.j(T, Integer.valueOf(this.aB.y)).intValue();
                                                    int intValue12 = this.aA.j(U, Integer.valueOf(this.aB.F)).intValue();
                                                    int intValue13 = this.aA.j(V, Integer.valueOf(this.aB.G)).intValue();
                                                    int intValue14 = this.aA.j(W, Integer.valueOf(this.aB.N)).intValue();
                                                    int intValue15 = this.aA.j(X, Integer.valueOf(this.aB.O)).intValue();
                                                    boolean booleanValue24 = this.aA.d(Y, Boolean.valueOf(this.aB.Q)).booleanValue();
                                                    int intValue16 = this.aA.j(Z, Integer.valueOf(this.aB.S)).intValue();
                                                    int intValue17 = this.aA.j(aa, Integer.valueOf(this.aB.T)).intValue();
                                                    if (this.aH == null) {
                                                        this.aH = cju.a(this.aA.n(ab, this.aB.U));
                                                    }
                                                    lhz lhzVar7 = this.aH;
                                                    if (lhzVar7 != null) {
                                                        if (this.aI == null) {
                                                            lhzVar3 = lhzVar7;
                                                            this.aI = cju.a(this.aA.n(ac, this.aB.Y));
                                                        } else {
                                                            lhzVar3 = lhzVar7;
                                                        }
                                                        lhz lhzVar8 = this.aI;
                                                        if (lhzVar8 != null) {
                                                            boolean booleanValue25 = this.aA.d(ad, Boolean.valueOf(this.aB.Z)).booleanValue();
                                                            boolean booleanValue26 = this.aA.d(ae, Boolean.valueOf(this.aB.ac)).booleanValue();
                                                            boolean booleanValue27 = this.aA.d(af, Boolean.valueOf(this.aB.ae)).booleanValue();
                                                            boolean booleanValue28 = this.aA.d(ag, Boolean.valueOf(this.aB.af)).booleanValue();
                                                            int intValue18 = this.aA.j(ah, Integer.valueOf(this.aB.ai)).intValue();
                                                            boolean booleanValue29 = this.aA.d(ai, Boolean.valueOf(this.aB.aj)).booleanValue();
                                                            boolean booleanValue30 = this.aA.d(aj, Boolean.valueOf(this.aB.ak)).booleanValue();
                                                            boolean booleanValue31 = this.aA.d(ak, Boolean.valueOf(this.aB.al)).booleanValue();
                                                            boolean booleanValue32 = this.aA.d(al, Boolean.valueOf(this.aB.am)).booleanValue();
                                                            String n6 = this.aA.n(am, this.aB.an);
                                                            if (n6 != null) {
                                                                String n7 = this.aA.n(ao, this.aB.ax);
                                                                if (n7 != null) {
                                                                    int intValue19 = this.aA.j(an, Integer.valueOf(this.aB.ao)).intValue();
                                                                    boolean booleanValue33 = this.aA.d(ap, Boolean.valueOf(this.aB.ap)).booleanValue();
                                                                    int intValue20 = this.aA.j(aq, Integer.valueOf(this.aB.aq)).intValue();
                                                                    String n8 = this.aA.n(ar, this.aB.ar);
                                                                    if (n8 != null) {
                                                                        float floatValue2 = this.aA.h(as, Float.valueOf(this.aB.au)).floatValue();
                                                                        String n9 = this.aA.n(at, this.aB.av);
                                                                        if (n9 != null) {
                                                                            String n10 = this.aA.n(au, this.aB.ay);
                                                                            if (n10 != null) {
                                                                                boolean booleanValue34 = this.aA.d(av, Boolean.valueOf(this.aB.as)).booleanValue();
                                                                                boolean booleanValue35 = this.aA.d(aw, Boolean.valueOf(this.aB.at)).booleanValue();
                                                                                boolean booleanValue36 = this.aA.d(ax, Boolean.valueOf(this.aB.aw)).booleanValue();
                                                                                int intValue21 = this.aA.j(ay, Integer.valueOf(this.aB.az)).intValue();
                                                                                if (this.aG == null) {
                                                                                    this.aG = cju.a(this.aA.n(az, this.aB.aA));
                                                                                }
                                                                                lhz lhzVar9 = this.aG;
                                                                                if (lhzVar9 != null) {
                                                                                    return new cjj(n2, n3, n4, z2, booleanValue, booleanValue2, booleanValue3, lhzVar, booleanValue4, booleanValue5, booleanValue6, booleanValue7, booleanValue8, booleanValue9, booleanValue10, booleanValue11, booleanValue12, booleanValue15, booleanValue13, booleanValue14, booleanValue16, booleanValue17, booleanValue18, booleanValue19, booleanValue20, booleanValue21, lhzVar4, booleanValue22, intValue, intValue2, intValue3, intValue4, intValue5, booleanValue23, intValue6, intValue7, intValue8, intValue9, n5, floatValue, intValue10, lhzVar2, lhzVar6, intValue11, intValue12, intValue13, intValue14, intValue15, booleanValue24, intValue16, intValue17, lhzVar3, lhzVar8, booleanValue25, booleanValue26, booleanValue27, booleanValue28, intValue18, booleanValue29, booleanValue30, booleanValue31, booleanValue32, n6, n7, intValue19, booleanValue33, intValue20, n8, floatValue2, n9, n10, booleanValue34, booleanValue35, booleanValue36, intValue21, lhzVar9);
                                                                                }
                                                                                throw new NullPointerException("Null promoChipAllowList");
                                                                            }
                                                                            throw new NullPointerException("Null languagesAvailableForEc");
                                                                        }
                                                                        throw new NullPointerException("Null ecVocalBurstThresholds");
                                                                    }
                                                                    throw new NullPointerException("Null ecDurationKeywordList");
                                                                }
                                                                throw new NullPointerException("Null surveyTriggerApiKey");
                                                            }
                                                            throw new NullPointerException("Null surveyTriggerId");
                                                        }
                                                        throw new NullPointerException("Null interestsModelEnabledPackagesForMedia");
                                                    }
                                                    throw new NullPointerException("Null eosTranslateStrategy");
                                                }
                                                throw new NullPointerException("Null optOutPackages");
                                            }
                                            throw new NullPointerException("Null nonCaptionablePackages");
                                        }
                                        throw new NullPointerException("Null modelUrlTemplate");
                                    }
                                    throw new NullPointerException("Null chatAppBiasingAllowList");
                                }
                                throw new NullPointerException("Null voipGracefulStreamStartPackages");
                            }
                        }
                    }
                    z2 = true;
                    boolean booleanValue37 = this.aA.d(f, Boolean.valueOf(this.aB.w)).booleanValue();
                    boolean booleanValue210 = this.aA.d(g, Boolean.valueOf(this.aB.x)).booleanValue();
                    boolean booleanValue38 = this.aA.d(e, Boolean.valueOf(this.aB.K)).booleanValue();
                    boolean booleanValue42 = this.aA.d(i, Boolean.valueOf(this.aB.C)).booleanValue();
                    if (this.aE == null) {
                    }
                    lhzVar = this.aE;
                    if (lhzVar == null) {
                    }
                } else {
                    throw new NullPointerException("Null betaLanguagesAvailableForCaptions");
                }
            } else {
                throw new NullPointerException("Null languagesAvailableForCaptions");
            }
        } else {
            throw new NullPointerException("Null languagesAvailableForDownload");
        }
    }
}
