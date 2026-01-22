package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.text.Spannable;
import com.google.android.as.R;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fil  reason: default package */
/* loaded from: classes.dex */
public final class fil implements ekb, ekj, ekg, ekf {
    public final Context a;
    public final List b;
    public final ope c;
    private final eyp d;
    private final nco e;
    private final okh f;
    private final hdy g;
    private final hdy h;
    private final opc i;
    private final SharedPreferences j;
    private final Set k;
    private final Set l;
    private final List m;

    public fil(Context context, eyp eypVar, lxu lxuVar, nco ncoVar, okh okhVar, hdy hdyVar, hdy hdyVar2) {
        String string;
        String string2;
        ogo.e(context, "context");
        ogo.e(eypVar, "dismissedAppsManager");
        ogo.e(lxuVar, "timeSource");
        ogo.e(ncoVar, "predictionTrigger");
        ogo.e(okhVar, "echoCoroutineScope");
        ogo.e(hdyVar, "configReader");
        ogo.e(hdyVar2, "smartspaceConfigReader");
        this.a = context;
        this.d = eypVar;
        this.e = ncoVar;
        this.f = okhVar;
        this.g = hdyVar;
        this.h = hdyVar2;
        ope a = opf.a(Boolean.valueOf(i()));
        this.c = a;
        oov oovVar = new oov(a);
        this.i = oovVar;
        this.j = context.getSharedPreferences("echo_shared_prefs", 0);
        this.k = new LinkedHashSet();
        this.l = new LinkedHashSet();
        Object f = hdyVar.f();
        ogo.d(f, "getConfig(...)");
        exb exbVar = (exb) f;
        Object f2 = hdyVar2.f();
        ogo.d(f2, "getConfig(...)");
        fki fkiVar = (fki) f2;
        boolean booleanValue = ((Boolean) oovVar.a.c()).booleanValue();
        ogo.e(context, "context");
        ogo.e(exbVar, "echoConfig");
        ogo.e(fkiVar, "echoSmartspaceConfig");
        fjb[] fjbVarArr = new fjb[24];
        fjd fjdVar = fjd.e;
        String string3 = context.getString(R.string.echo_smartspace_weather_toggle_title);
        ogo.d(string3, "getString(...)");
        String string4 = context.getString(R.string.echo_smartspace_weather_toggle_subtitle);
        ogo.d(string4, "getString(...)");
        fje fjeVar = fje.b;
        String string5 = context.getString(R.string.echo_smartspace_pref_weather_key);
        ogo.d(string5, "getString(...)");
        fjbVarArr[0] = new fjb(fjdVar, string3, string4, null, fjeVar, R.drawable.quantum_gm_ic_partly_cloudy_day_vd_theme_24, string5, true, ehc.SMARTSPACE_AGSA, 520);
        fjd fjdVar2 = fjd.A;
        String string6 = context.getString(R.string.echo_smartspace_sports_toggle_title);
        ogo.d(string6, "getString(...)");
        Spannable.Factory factory = Spannable.Factory.getInstance();
        String string7 = context.getString(R.string.echo_smartspace_sports_toggle_subtitle_provider_name);
        ogo.d(string7, "getString(...)");
        String string8 = context.getString(R.string.echo_smartspace_sports_toggle_subtitle);
        ogo.d(string8, "getString(...)");
        String format = String.format(string8, Arrays.copyOf(new Object[]{string7}, 1));
        ogo.d(format, "format(...)");
        int F = ogy.F(format, string7, 0, 6);
        Spannable newSpannable = factory.newSpannable(format);
        newSpannable.setSpan(new fjc(context), F, string7.length() + F, 33);
        ogo.b(newSpannable);
        fje fjeVar2 = fje.b;
        String string9 = context.getString(R.string.echo_smartspace_pref_sports_key);
        ogo.d(string9, "getString(...)");
        fjbVarArr[1] = new fjb(fjdVar2, string6, "", newSpannable, fjeVar2, R.drawable.quantum_gm_ic_sports_soccer_vd_theme_24, string9, fkiVar.d && booleanValue, ehc.SMARTSPACE_AGSA, 512);
        fjd fjdVar3 = fjd.f;
        String string10 = context.getString(R.string.echo_smartspace_air_quality_toggle_title);
        ogo.d(string10, "getString(...)");
        String string11 = context.getString(R.string.echo_smartspace_air_quality_toggle_subtitle);
        ogo.d(string11, "getString(...)");
        fje fjeVar3 = fje.b;
        String string12 = context.getString(R.string.echo_smartspace_pref_air_quality_key);
        ogo.d(string12, "getString(...)");
        fjbVarArr[2] = new fjb(fjdVar3, string10, string11, null, fjeVar3, R.drawable.quantum_gm_ic_air_vd_theme_24, string12, true, ehc.SMARTSPACE_AGSA, 520);
        fjd fjdVar4 = fjd.g;
        String string13 = context.getString(R.string.echo_smartspace_alert_toggle_title);
        ogo.d(string13, "getString(...)");
        String string14 = context.getString(R.string.echo_smartspace_alert_toggle_subtitle);
        ogo.d(string14, "getString(...)");
        fje fjeVar4 = fje.b;
        String string15 = context.getString(R.string.echo_smartspace_pref_alert_key);
        ogo.d(string15, "getString(...)");
        fjbVarArr[3] = new fjb(fjdVar4, string13, string14, null, fjeVar4, R.drawable.quantum_gm_ic_warning_amber_vd_theme_24, string15, true, ehc.SMARTSPACE_AGSA, 520);
        fjd fjdVar5 = fjd.p;
        String string16 = context.getString(R.string.echo_smartspace_earthquake_alert_toggle_title);
        ogo.d(string16, "getString(...)");
        String string17 = context.getString(R.string.echo_smartspace_earthquake_alert_toggle_subtitle);
        ogo.d(string17, "getString(...)");
        fje fjeVar5 = fje.a;
        String string18 = context.getString(R.string.echo_smartspace_pref_earthquake_alert_key);
        ogo.d(string18, "getString(...)");
        fjbVarArr[4] = new fjb(fjdVar5, string16, string17, null, fjeVar5, R.drawable.quantum_gm_ic_warning_amber_vd_theme_24, string18, exbVar.F, ehc.SMARTSPACE_EARTHQUAKE_ALERT, 520);
        fjd fjdVar6 = fjd.i;
        String string19 = context.getString(R.string.echo_smartspace_upcoming_bundle_title);
        ogo.d(string19, "getString(...)");
        if (fkiVar.f) {
            string = context.getString(R.string.echo_smartspace_upcoming_bundle_subtitle_with_event_reservation);
        } else {
            string = context.getString(R.string.echo_smartspace_upcoming_bundle_subtitle);
        }
        String str = string;
        ogo.b(str);
        fje fjeVar6 = fje.b;
        String string20 = context.getString(R.string.echo_smartspace_pref_upcoming_key);
        ogo.d(string20, "getString(...)");
        fjbVarArr[5] = new fjb(fjdVar6, string19, str, null, fjeVar6, R.drawable.quantum_gm_ic_update_vd_theme_24, string20, true, ehc.SMARTSPACE_AGSA, 520);
        fjd fjdVar7 = fjd.j;
        String string21 = context.getString(R.string.echo_smartspace_work_profile_title);
        ogo.d(string21, "getString(...)");
        String string22 = context.getString(R.string.echo_smartspace_work_profile_subtitle);
        ogo.d(string22, "getString(...)");
        fje fjeVar7 = fje.b;
        String string23 = context.getString(R.string.echo_smartspace_pref_work_profile_key);
        ogo.d(string23, "getString(...)");
        fjbVarArr[6] = new fjb(fjdVar7, string21, string22, null, fjeVar7, R.drawable.quantum_gm_ic_work_outline_vd_theme_24, string23, true, ehc.SMARTSPACE_AGSA, 520);
        fjd fjdVar8 = fjd.l;
        String string24 = context.getString(R.string.echo_smartspace_grocery_title);
        ogo.d(string24, "getString(...)");
        String string25 = context.getString(R.string.echo_smartspace_grocery_subtitle);
        ogo.d(string25, "getString(...)");
        fje fjeVar8 = fje.b;
        String string26 = context.getString(R.string.echo_smartspace_pref_grocery_key);
        ogo.d(string26, "getString(...)");
        fjbVarArr[7] = new fjb(fjdVar8, string24, string25, null, fjeVar8, R.drawable.quantum_gm_ic_grocery_vd_theme_24, string26, exbVar.U, ehc.SMARTSPACE_AGSA, 520);
        fjd fjdVar9 = fjd.u;
        String string27 = context.getString(R.string.echo_smartspace_package_delivery_toggle_title);
        ogo.d(string27, "getString(...)");
        String string28 = context.getString(R.string.echo_smartspace_package_delivery_toggle_subtitle);
        ogo.d(string28, "getString(...)");
        fje fjeVar9 = fje.a;
        String string29 = context.getString(R.string.echo_smartspace_pref_package_delivery_key);
        ogo.d(string29, "getString(...)");
        fjbVarArr[8] = new fjb(fjdVar9, string27, string28, null, fjeVar9, R.drawable.quantum_gm_ic_local_shipping_vd_theme_24, string29, exbVar.I, ehc.SMARTSPACE_PACKAGE_DELIVERY, 520);
        fjd fjdVar10 = fjd.c;
        String string30 = context.getString(R.string.echo_smartspace_commute_title);
        ogo.d(string30, "getString(...)");
        String string31 = context.getString(R.string.echo_smartspace_commute_subtitle);
        ogo.d(string31, "getString(...)");
        fje fjeVar10 = fje.b;
        String string32 = context.getString(R.string.echo_smartspace_pref_commute_key);
        ogo.d(string32, "getString(...)");
        fjbVarArr[9] = new fjb(fjdVar10, string30, string31, null, fjeVar10, R.drawable.quantum_gm_ic_commute_vd_theme_24, string32, true, ehc.SMARTSPACE_AGSA, 520);
        fjd fjdVar11 = fjd.d;
        String string33 = context.getString(R.string.echo_smartspace_ttl_title);
        ogo.d(string33, "getString(...)");
        String string34 = context.getString(R.string.echo_smartspace_ttl_subtitle);
        ogo.d(string34, "getString(...)");
        fje fjeVar11 = fje.b;
        String string35 = context.getString(R.string.echo_smartspace_pref_ttl_key);
        ogo.d(string35, "getString(...)");
        fjbVarArr[10] = new fjb(fjdVar11, string33, string34, null, fjeVar11, R.drawable.quantum_gm_ic_directions_car_vd_theme_24, string35, true, ehc.SMARTSPACE_AGSA, 520);
        fjd fjdVar12 = fjd.v;
        String string36 = context.getString(R.string.echo_smartspace_ridesharing_eta_toggle_title);
        ogo.d(string36, "getString(...)");
        String string37 = context.getString(R.string.echo_smartspace_ridesharing_eta_toggle_subtitle);
        ogo.d(string37, "getString(...)");
        fje fjeVar12 = fje.a;
        String string38 = context.getString(R.string.echo_smartspace_pref_ridesharing_eta_key);
        ogo.d(string38, "getString(...)");
        fjbVarArr[11] = new fjb(fjdVar12, string36, string37, null, fjeVar12, R.drawable.gs_local_taxi_vd_theme_24, string38, exbVar.T, ehc.SMARTSPACE_RIDESHARING_ETA, 520);
        fjd fjdVar13 = fjd.k;
        String string39 = context.getString(R.string.echo_smartspace_at_a_store_toggle_title);
        ogo.d(string39, "getString(...)");
        String string40 = context.getString(R.string.echo_smartspace_at_a_store_toggle_subtitle);
        ogo.d(string40, "getString(...)");
        fje fjeVar13 = fje.b;
        String string41 = context.getString(R.string.echo_smartspace_pref_at_a_store_key);
        ogo.d(string41, "getString(...)");
        fjbVarArr[12] = new fjb(fjdVar13, string39, string40, null, fjeVar13, R.drawable.quantum_gm_ic_shopping_cart_vd_theme_24, string41, false, ehc.SMARTSPACE_AGSA, 520);
        fjd fjdVar14 = fjd.h;
        String string42 = context.getString(R.string.echo_smartspace_travel_bundle_title);
        ogo.d(string42, "getString(...)");
        String string43 = context.getString(R.string.echo_smartspace_travel_bundle_subtitle);
        ogo.d(string43, "getString(...)");
        fje fjeVar14 = fje.b;
        String string44 = context.getString(R.string.echo_smartspace_pref_travel_key);
        ogo.d(string44, "getString(...)");
        fjbVarArr[13] = new fjb(fjdVar14, string42, string43, null, fjeVar14, R.drawable.quantum_gm_ic_flight_vd_theme_24, string44, true, ehc.SMARTSPACE_AGSA, 520);
        fjd fjdVar15 = fjd.q;
        String string45 = context.getString(R.string.echo_smartspace_bedtime_toggle_title);
        ogo.d(string45, "getString(...)");
        String string46 = context.getString(R.string.echo_smartspace_bedtime_toggle_subtitle);
        ogo.d(string46, "getString(...)");
        fje fjeVar15 = fje.a;
        String string47 = context.getString(R.string.echo_smartspace_pref_bedtime_key);
        ogo.d(string47, "getString(...)");
        fjbVarArr[14] = new fjb(fjdVar15, string45, string46, null, fjeVar15, R.drawable.quantum_gm_ic_bedtime_vd_theme_24, string47, false, ehc.SMARTSPACE_BEDTIME_ROUTINE, 520);
        fjd fjdVar16 = fjd.r;
        String string48 = context.getString(R.string.echo_smartspace_fitness_toggle_title);
        ogo.d(string48, "getString(...)");
        String string49 = context.getString(R.string.echo_smartspace_fitness_toggle_subtitle);
        ogo.d(string49, "getString(...)");
        fje fjeVar16 = fje.a;
        String string50 = context.getString(R.string.echo_smartspace_pref_fitness_key);
        ogo.d(string50, "getString(...)");
        fjbVarArr[15] = new fjb(fjdVar16, string48, string49, null, fjeVar16, R.drawable.quantum_gm_ic_fitness_center_vd_theme_24, string50, true, ehc.SMARTSPACE_FITNESS, 520);
        fjd fjdVar17 = fjd.t;
        String string51 = context.getString(R.string.echo_smartspace_safety_check_toggle_title);
        ogo.d(string51, "getString(...)");
        String string52 = context.getString(R.string.echo_smartspace_safety_check_toggle_subtitle);
        ogo.d(string52, "getString(...)");
        fje fjeVar17 = fje.a;
        String string53 = context.getString(R.string.echo_smartspace_pref_safety_check_key);
        ogo.d(string53, "getString(...)");
        fjbVarArr[16] = new fjb(fjdVar17, string51, string52, null, fjeVar17, R.drawable.quantum_gm_ic_health_and_safety_vd_theme_24, string53, exbVar.H, ehc.SMARTSPACE_SAFETY_CHECK, 520);
        fjd fjdVar18 = fjd.o;
        String string54 = context.getString(R.string.echo_smartspace_timer_stopwatch_toggle_title);
        ogo.d(string54, "getString(...)");
        String string55 = context.getString(R.string.echo_smartspace_timer_stopwatch_toggle_subtitle);
        ogo.d(string55, "getString(...)");
        fje fjeVar18 = fje.a;
        String string56 = context.getString(R.string.echo_smartspace_pref_timer_stopwatch_key);
        ogo.d(string56, "getString(...)");
        fjbVarArr[17] = new fjb(fjdVar18, string54, string55, null, fjeVar18, R.drawable.quantum_gm_ic_timer_vd_theme_24, string56, true, ehc.SMARTSPACE_TIMER_STOPWATCH, 520);
        fjd fjdVar19 = fjd.s;
        String string57 = context.getString(R.string.echo_smartspace_connected_devices_toggle_title);
        ogo.d(string57, "getString(...)");
        String string58 = context.getString(R.string.echo_smartspace_connected_devices_toggle_subtitle);
        ogo.d(string58, "getString(...)");
        fje fjeVar19 = fje.a;
        String string59 = context.getString(R.string.echo_smartspace_pref_connected_devices_key);
        ogo.d(string59, "getString(...)");
        fjbVarArr[18] = new fjb(fjdVar19, string57, string58, null, fjeVar19, R.drawable.quantum_gm_ic_headphones_battery_vd_theme_24, string59, exbVar.G, ehc.SMARTSPACE_PAIRED_DEVICE_STATUS, 520);
        fjd fjdVar20 = fjd.w;
        String string60 = context.getString(R.string.echo_smartspace_cross_device_timer_title);
        ogo.d(string60, "getString(...)");
        String string61 = context.getString(R.string.echo_smartspace_cross_device_timer_subtitle);
        ogo.d(string61, "getString(...)");
        fje fjeVar20 = fje.b;
        String string62 = context.getString(R.string.echo_smartspace_pref_cross_device_timer_key);
        ogo.d(string62, "getString(...)");
        fjbVarArr[19] = new fjb(fjdVar20, string60, string61, null, fjeVar20, R.drawable.gs_google_home_devices_vd_theme_24, string62, true, ehc.SMARTSPACE_AGSA, 520);
        fjd fjdVar21 = fjd.m;
        String string63 = context.getString(R.string.echo_smartspace_doorbell_toggle_title);
        ogo.d(string63, "getString(...)");
        if (ogy.y(exbVar.M, "com.ringapp")) {
            string2 = context.getString(R.string.echo_smartspace_doorbell_toggle_ring_subtitle);
        } else {
            string2 = context.getString(R.string.echo_smartspace_doorbell_toggle_subtitle);
        }
        String str2 = string2;
        ogo.b(str2);
        fje fjeVar21 = fje.a;
        String string64 = context.getString(R.string.echo_smartspace_pref_doorbell_key);
        ogo.d(string64, "getString(...)");
        fjbVarArr[20] = new fjb(fjdVar21, string63, str2, null, fjeVar21, R.drawable.quantum_gm_ic_doorbell_vd_theme_24, string64, exbVar.J, ehc.SMARTSPACE_DOORBELL, 520);
        fjd fjdVar22 = fjd.n;
        String string65 = context.getString(R.string.echo_smartspace_flashlight_toggle_title);
        ogo.d(string65, "getString(...)");
        String string66 = context.getString(R.string.echo_smartspace_flashlight_toggle_subtitle);
        ogo.d(string66, "getString(...)");
        fje fjeVar22 = fje.a;
        String string67 = context.getString(R.string.echo_smartspace_pref_flashlight_key);
        ogo.d(string67, "getString(...)");
        fjbVarArr[21] = new fjb(fjdVar22, string65, string66, null, fjeVar22, R.drawable.quantum_gm_ic_flashlight_on_vd_theme_24, string67, exbVar.E || exbVar.D, ehc.SMARTSPACE_FLASHLIGHT, 520);
        fjd fjdVar23 = fjd.y;
        String string68 = context.getString(R.string.echo_smartspace_loud_sound_alert_toggle_title);
        ogo.d(string68, "getString(...)");
        String string69 = context.getString(R.string.echo_smartspace_loud_sound_alert_toggle_subtitle);
        ogo.d(string69, "getString(...)");
        fje fjeVar23 = fje.a;
        String string70 = context.getString(R.string.echo_smartspace_pref_loud_sound_alert_key);
        ogo.d(string70, "getString(...)");
        fjbVarArr[22] = new fjb(fjdVar23, string68, string69, null, fjeVar23, R.drawable.quantum_gm_ic_campaign_vd_theme_24, string70, fkiVar.c, ehc.SMARTSPACE_LOUD_SOUND_ALERT, 520);
        fjd fjdVar24 = fjd.z;
        String string71 = context.getString(R.string.echo_smartspace_wallet_suggestions_toggle_title);
        ogo.d(string71, "getString(...)");
        String string72 = context.getString(R.string.echo_smartspace_wallet_suggestions_toggle_subtitle);
        ogo.d(string72, "getString(...)");
        fje fjeVar24 = fje.c;
        String string73 = context.getString(R.string.echo_smartspace_pref_wallet_suggestions_key);
        ogo.d(string73, "getString(...)");
        fjbVarArr[23] = new fjb(fjdVar24, string71, string72, null, fjeVar24, R.drawable.quantum_gm_ic_location_on_vd_theme_24, string73, fkiVar.e, ehc.SMARTSPACE_WALLET_SUGGESTIONS, 8);
        this.b = obr.P(fjbVarArr);
        int i = fhx.a;
        ogo.e(context, "context");
        fhu fhuVar = fhu.a;
        String string74 = context.getString(R.string.toast_setting_title_contacts);
        ogo.d(string74, "getString(...)");
        fhu fhuVar2 = fhu.b;
        String string75 = context.getString(R.string.toast_setting_title_settings);
        ogo.d(string75, "getString(...)");
        fhu fhuVar3 = fhu.d;
        String string76 = context.getString(R.string.toast_setting_title_play_store);
        ogo.d(string76, "getString(...)");
        fhu fhuVar4 = fhu.c;
        String string77 = context.getString(R.string.toast_setting_title_tips);
        ogo.d(string77, "getString(...)");
        fhu fhuVar5 = fhu.e;
        String string78 = context.getString(R.string.toast_setting_title_clock);
        ogo.d(string78, "getString(...)");
        fhu fhuVar6 = fhu.f;
        String string79 = context.getString(R.string.toast_setting_title_wallet);
        ogo.d(string79, "getString(...)");
        fhu fhuVar7 = fhu.g;
        String string80 = context.getString(R.string.toast_setting_title_files);
        ogo.d(string80, "getString(...)");
        fhu fhuVar8 = fhu.h;
        String string81 = context.getString(R.string.toast_setting_title_chrome);
        ogo.d(string81, "getString(...)");
        fhu fhuVar9 = fhu.i;
        String string82 = context.getString(R.string.toast_setting_title_calendar);
        ogo.d(string82, "getString(...)");
        fhu fhuVar10 = fhu.j;
        String string83 = context.getString(R.string.toast_setting_title_keep);
        ogo.d(string83, "getString(...)");
        fhu fhuVar11 = fhu.k;
        String string84 = context.getString(R.string.toast_setting_title_save);
        ogo.d(string84, "getString(...)");
        fhu fhuVar12 = fhu.l;
        String string85 = context.getString(R.string.toast_setting_title_photos);
        ogo.d(string85, "getString(...)");
        fhu fhuVar13 = fhu.m;
        String string86 = context.getString(R.string.toast_setting_title_youtube);
        ogo.d(string86, "getString(...)");
        this.m = obr.ap(obr.P(new fhv(fhuVar, string74, "toast_contacts_enabled", true, "com.google.android.contacts"), new fhv(fhuVar2, string75, "toast_system_settings_enabled", false, "com.android.settings"), new fhv(fhuVar3, string76, "toast_play_enabled", true, "com.android.vending"), new fhv(fhuVar4, string77, "toast_tips_enabled", false, "com.google.android.apps.tips"), new fhv(fhuVar5, string78, "toast_clock_enabled", false, "com.google.android.deskclock"), new fhv(fhuVar6, string79, "toast_wallet_enabled", false, "com.google.android.apps.walletnfcrel"), new fhv(fhuVar7, string80, "toast_files_enabled", false, "com.google.android.apps.nbu.files"), new fhv(fhuVar8, string81, "toast_chrome_enabled", false, "com.android.chrome"), new fhv(fhuVar9, string82, "toast_calendar_enabled", false, "com.google.android.calendar"), new fhv(fhuVar10, string83, "toast_keep_enabled", false, "com.google.android.keep"), new fhv(fhuVar11, string84, "toast_save_enabled", false, ""), new fhv(fhuVar12, string85, "toast_photos_enabled", false, "com.google.android.apps.photos"), new fhv(fhuVar13, string86, "toast_youtube_enabled", false, "com.google.android.youtube")), new fhw());
        fli.a.l().s("EchoSettingsRepository initialized");
        ogl.s(okhVar, null, null, new fid(this, null), 3);
        ogl.s(okhVar, null, null, new fig(this, null), 3);
    }

    private final void k(String str, boolean z) {
        if (c(str, true) == z && this.j.contains(str)) {
            return;
        }
        this.j.edit().putBoolean(str, z).apply();
    }

    @Override // defpackage.ekh
    public final int a() {
        return 5;
    }

    @Override // defpackage.ekb
    public final void b(String str, boolean z) {
        Object obj;
        ogo.e(str, "key");
        if (!ewd.a.containsKey(str) && !ogo.i(str, "echo_pref_key_hotseat_shortcut_suggestions_enabled") && !ogo.i(str, "echo_pref_key_deduping_workspace_0_enabled") && !ogo.i(str, "echo_pref_key_master_suggestions_enabled") && !ogo.i(str, "echo_pref_key_smartspace_oobe_complete") && !ogo.i(str, "smartspace_personal_response_shared_pref_key") && !ogo.i(str, "smartspace_upcoming_shared_pref_key") && !ogo.i(str, "cinematic_wallpaper_warmup_completed") && !ogo.i(str, "cinematic_wallpaper_model_requested") && !ogo.i(str, "toast_settings_zero_state")) {
            if (ogo.i(str, "smartspace_settings_migration_completed_key")) {
                if (((exb) this.g.f()).L) {
                    k(str, z);
                }
                Settings.Secure.putInt(this.a.getContentResolver(), "smartspace_settings_migration_completed_key", z ? 1 : 0);
            } else if (ogo.i(str, "smartspace_pref_personal_results_key")) {
                Settings.Secure.putInt(this.a.getContentResolver(), "smartspace_pref_personal_results_key", z ? 1 : 0);
            } else {
                List<fjb> list = this.b;
                ArrayList arrayList = new ArrayList(obr.aC(list));
                for (fjb fjbVar : list) {
                    arrayList.add(fjbVar.b);
                }
                if (arrayList.contains(str)) {
                    Iterator it = this.b.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (ogo.i(((fjb) obj).b, str)) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    fjb fjbVar2 = (fjb) obj;
                    if (fjbVar2 != null) {
                        int ordinal = fjbVar2.a.ordinal();
                        if (ordinal != 0) {
                            if (ordinal != 1 && ordinal != 2) {
                                throw new obz();
                            }
                            Context context = this.a;
                            Settings.Secure.putInt(context.getContentResolver(), fjbVar2.b, z ? 1 : 0);
                        } else {
                            k(str, z);
                        }
                    } else {
                        return;
                    }
                } else {
                    List<fhv> list2 = this.m;
                    ArrayList arrayList2 = new ArrayList(obr.aC(list2));
                    for (fhv fhvVar : list2) {
                        arrayList2.add(fhvVar.b);
                    }
                    if (arrayList2.contains(str)) {
                        k(str, z);
                    } else {
                        return;
                    }
                }
            }
        } else {
            k(str, z);
        }
        for (ofx ofxVar : this.k) {
            ofxVar.a(str, Boolean.valueOf(z));
        }
        if (ogo.i(str, "echo_pref_key_master_suggestions_enabled")) {
            for (String str2 : ewd.a.keySet()) {
                b(str2, z);
            }
        }
        ((ofi) this.e.a()).a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c0, code lost:
        if (r7.equals("smartspace_upcoming_shared_pref_key") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00cc, code lost:
        if (r7.equals("smartspace_settings_migration_completed_key") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d5, code lost:
        if (r7.equals("echo_pref_key_smartspace_oobe_complete") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00de, code lost:
        if (r7.equals("echo_pref_key_deduping_workspace_0_enabled") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e7, code lost:
        if (r7.equals("smartspace_personal_response_shared_pref_key") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f3, code lost:
        if (r7.equals("cinematic_wallpaper_warmup_completed") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ff, code lost:
        if (r7.equals("cinematic_wallpaper_model_requested") == false) goto L42;
     */
    @Override // defpackage.ekb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(String str, boolean z) {
        Object obj;
        ogo.e(str, "key");
        String str2 = "echo_pref_key_all_apps_suggestions_enabled";
        boolean z2 = false;
        if (ogo.i(str, "echo_pref_key_all_apps_suggestions_enabled")) {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences("aiai_reflection_shared_prefs", 0);
            if (sharedPreferences.contains("reflection_pref_key_launcher_app_suggestions_enabled")) {
                this.j.edit().putBoolean("echo_pref_key_all_apps_suggestions_enabled", sharedPreferences.getBoolean("reflection_pref_key_launcher_app_suggestions_enabled", true)).apply();
            }
            this.a.deleteSharedPreferences("aiai_reflection_shared_prefs");
        }
        List<fjb> list = this.b;
        ArrayList arrayList = new ArrayList(obr.aC(list));
        for (fjb fjbVar : list) {
            arrayList.add(fjbVar.b);
        }
        if (arrayList.contains(str)) {
            Iterator it = this.b.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    if (ogo.i(((fjb) obj).b, str)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            fjb fjbVar2 = (fjb) obj;
            if (fjbVar2 == null) {
                return true;
            }
            int ordinal = fjbVar2.a.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1 && ordinal != 2) {
                    throw new obz();
                }
                if (Settings.Secure.getInt(this.a.getContentResolver(), fjbVar2.b, 1) != 1) {
                    return false;
                }
                return true;
            }
            return this.j.getBoolean(str, fjbVar2.e);
        }
        SharedPreferences sharedPreferences2 = this.j;
        switch (str.hashCode()) {
            case -1719513127:
                break;
            case -1464642590:
                str2 = "echo_pref_key_hotseat_suggestions_enabled";
                str.equals(str2);
                z2 = true;
                break;
            case -997324085:
                break;
            case -721393241:
                str2 = "echo_pref_key_hotseat_shortcut_suggestions_enabled";
                str.equals(str2);
                z2 = true;
                break;
            case -689902820:
                break;
            case 198218095:
                break;
            case 202435285:
                break;
            case 370652864:
                break;
            case 384934646:
                str2 = "echo_pref_key_master_suggestions_enabled";
                str.equals(str2);
                z2 = true;
                break;
            case 598096092:
                break;
            case 1485048676:
                str.equals(str2);
                z2 = true;
                break;
            default:
                z2 = true;
                break;
        }
        return sharedPreferences2.getBoolean(str, z2);
    }

    @Override // defpackage.ekf
    public final int d(String str, int i) {
        ogo.e(str, "key");
        if (!ogy.y("echo_pref_key_all_apps_search_educard_shown_count", str) && !ogo.i(str, "echo_pref_key_qsb_search_educard_shown_count") && !ogo.i(str, "toast_ose_info")) {
            return 0;
        }
        return this.j.getInt(str, i);
    }

    @Override // defpackage.ekf
    public final void e(String str, int i) {
        ogo.e(str, "key");
        if (ogy.y("echo_pref_key_all_apps_search_educard_shown_count", str) || ogo.i(str, "echo_pref_key_qsb_search_educard_shown_count") || ogo.i(str, "toast_ose_info")) {
            if (d(str, 0) == i && this.j.contains(str)) {
                return;
            }
            this.j.edit().putInt(str, i).apply();
        }
    }

    @Override // defpackage.ekg
    public final long f(String str, long j) {
        ogo.e(str, "key");
        return this.j.getLong(str, j);
    }

    @Override // defpackage.ekg
    public final void g(String str, long j) {
        ogo.e(str, "key");
        if (str.equals("cinematic_wallpaper_model_build_id")) {
            this.j.edit().putLong(str, j).apply();
        }
    }

    public final void h(ofx ofxVar) {
        this.k.add(ofxVar);
    }

    public final boolean i() {
        String string = Settings.Secure.getString(this.a.getContentResolver(), "selected_search_engine");
        if (string != null && string.length() != 0 && !ogo.i(string, "com.google.android.googlequicksearchbox")) {
            return false;
        }
        return true;
    }

    @Override // defpackage.ekj
    public final Set j(String str, Set set) {
        ogo.e(str, "key");
        fih fihVar = fih.a;
        ogo.e(str, "key");
        Set a = this.d.a();
        ArrayList<ewi> arrayList = new ArrayList();
        for (Object obj : a) {
            ((Boolean) fihVar.a(obj)).booleanValue();
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList(obr.aC(arrayList));
        for (ewi ewiVar : arrayList) {
            ogo.e(ewiVar, "appTarget");
            String str2 = ewiVar.b;
            String str3 = ewiVar.c;
            int i = ewiVar.d;
            arrayList2.add(str2 + "/#" + str3 + "/#" + i);
        }
        return obr.ax(arrayList2);
    }

    @Override // defpackage.ekj
    public final void l(String str, Set set) {
        LinkedHashSet linkedHashSet;
        Set<ewi> set2;
        Integer l;
        ogo.e(str, "key");
        if (set != null) {
            Set a = this.d.a();
            ArrayList arrayList = new ArrayList();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                ogo.e(str2, "blockedApp");
                fli.a.l().v("Parsing blocked app: %s", str2);
                List O = ogy.O(str2, new String[]{"/#"});
                ewi ewiVar = null;
                if (O.size() == 3 && (l = ogy.l((String) O.get(2))) != null) {
                    ewiVar = new ewi(evx.b, (String) O.get(0), (String) O.get(1), l.intValue(), null, 0.0f, 48);
                }
                if (ewiVar != null) {
                    arrayList.add(ewiVar);
                }
            }
            Collection<?> Z = obr.Z(arrayList);
            if (Z.isEmpty()) {
                set2 = obr.ax(a);
            } else {
                if (Z instanceof Set) {
                    linkedHashSet = new LinkedHashSet();
                    for (Object obj : a) {
                        if (!((Set) Z).contains(obj)) {
                            linkedHashSet.add(obj);
                        }
                    }
                } else {
                    linkedHashSet = new LinkedHashSet(a);
                    linkedHashSet.removeAll(Z);
                }
                set2 = linkedHashSet;
            }
            for (ewi ewiVar2 : set2) {
                eyp eypVar = this.d;
                Instant now = Instant.now();
                ogo.d(now, "instant(...)");
                eypVar.c(new ewk(2, ewiVar2, "settings", now));
            }
            for (ewi ewiVar3 : obr.al(arrayList, a)) {
                eyp eypVar2 = this.d;
                Instant now2 = Instant.now();
                ogo.d(now2, "instant(...)");
                eypVar2.b(new ewk(2, ewiVar3, "settings", now2));
            }
            for (ofx ofxVar : this.l) {
                ofxVar.a(str, set);
            }
        }
    }
}
