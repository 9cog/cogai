package defpackage;

import android.util.Base64;
/* compiled from: PG */
/* renamed from: giv  reason: default package */
/* loaded from: classes.dex */
public final class giv extends hdv {
    private static final jpv A;
    private static final hin B;
    private static final hip C;
    private static final mxk D;
    public static final heg a;
    public static final heg b;
    public static final heb c;
    public static final heb d;
    public static final hee e;
    public static final heb f;
    public static final heb g;
    public static final heg h;
    public static final heb i;
    public static final heb j;
    public static final heb k;
    public static final heg l;
    public static final heg m;
    public static final heb n;
    public static final hee o;
    public static final hee p;
    public static final heb q;
    public static final heb r;
    public static final hee s;
    public static final hee t;
    public static final heb u;
    public static final hee v;
    public static final heb w;
    public static final heb x;
    public final hei y;
    private static final lph z = fmb.a;
    private static final mjx E = mjx.f(",").h().d();

    static {
        mns createBuilder = jpv.a.createBuilder();
        createBuilder.aa("com.google.android.apps.accessibility.voiceaccess", mxu.AMBIENT_ONESHOT);
        createBuilder.aa("com.google.android.apps.messaging", mxu.DEFAULT_CONTINUOUS);
        jpv jpvVar = (jpv) createBuilder.m();
        A = jpvVar;
        mns createBuilder2 = hin.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        hin hinVar = (hin) createBuilder2.b;
        hinVar.c = 0;
        hinVar.b |= 1;
        hin hinVar2 = (hin) createBuilder2.m();
        B = hinVar2;
        hip hipVar = hip.a;
        C = hipVar;
        mxk mxkVar = mxk.a;
        D = mxkVar;
        a = new heg("SpeechRecognitionService__tng_recognition_service_first_party_app_whitelist", "com.google.android.apps.accessibility.voiceaccess,com.google.android.apps.messaging,com.google.android.apps.recorder,com.google.android.apps.search.assistant.surfaces.dictation.devapp,com.google.android.apps.search.transcription.standalone,com.google.android.apps.search.transcription.testing.intentstarter.binary,com.google.android.dialer,com.google.android.glasses.apps.sound,com.google.android.glasses.companion,com.google.android.glasses.enterprisecompanion,com.google.android.googlequicksearchbox,com.google.android.inputmethod.latin,com.google.android.inputmethod.latin.canary,com.google.android.inputmethod.latin.dev,com.google.android.libraries.assistant.soda.recognitionservice.examples.basic,com.google.audio.hearing.visualization.accessibility.scribe,com.google.intelligence.agent.labs.ambient,com.google.android.apps.overlay");
        b = new heg("SpeechRecognitionService__tng_transcription_domain_id_map", c(jpvVar.toByteArray()));
        c = new heb("SpeechRecognitionService__tng_recognition_service_enabled", true);
        d = new heb("SpeechRecognitionService__download_system_language_pack_on_start_enabled", true);
        e = new hee("SpeechRecognitionService__tng_transcription_soda_ttl_sec", 10);
        f = new heb("SpeechRecognitionService__soda_audio_dump_to_disk_enabled", false);
        g = new heb("SpeechRecognitionService__resumable_diarization_enabled", false);
        h = new heg("SpeechRecognitionService__on_device_biasing_params", c(mxkVar.toByteArray()));
        i = new heb("SpeechRecognitionService__recognition_session_logging_uses_word_separator", false);
        j = new heb("SpeechRecognitionService__recognition_session_logging_uses_lang_id_events", false);
        k = new heb("SpeechRecognitionService__clear_logging_events_if_too_much_memory", false);
        l = new heg("SpeechRecognitionService__bias_name_options", c(hinVar2.toByteArray()));
        m = new heg("SpeechRecognitionService__command_biasing_emergency_fix_config", c(hipVar.toByteArray()));
        n = new heb("SpeechRecognitionService__skip_model_download_user_confirmation", false);
        o = new hee("SpeechRecognitionService__multilang_max_number_of_switches_per_final", 1);
        p = new hee("SpeechRecognitionService__multilang_no_switch_after_ms_per_final", 5000);
        q = new heb("SpeechRecognitionService__enable_context_biasing_for_multilang", false);
        r = new heb("SpeechRecognitionService__enable_best_effort_switch_upon_final_for_multilang", false);
        s = new hee("SpeechRecognitionService__word_level_confidence_version", 0);
        t = new hee("SpeechRecognitionService__trigger_model_download_timeout_sec", 5);
        u = new heb("SpeechRecognitionService__trigger_model_download_listener_enabled", false);
        v = new hee("SpeechRecognitionService__max_concurrent_recognition_sessions", 1);
        w = new heb("SpeechRecognitionService__multilang_session_rewind_enabled", true);
        x = new heb("SpeechRecognitionService__diarization_context_alignment_enabled", true);
    }

    public giv(hei heiVar) {
        this.y = heiVar;
    }

    public static String c(byte[] bArr) {
        return Base64.encodeToString(bArr, 0);
    }

    private static byte[] e(String str) {
        return Base64.decode(str, 0);
    }

    @Override // defpackage.hdv
    public final /* synthetic */ Object a() {
        jpv jpvVar;
        hin hinVar;
        hip hipVar;
        mxk mxkVar;
        lgq lgqVar;
        jpv jpvVar2;
        mxk mxkVar2;
        hin hinVar2;
        hip hipVar2;
        try {
            jpvVar = (jpv) mnz.parseFrom(jpv.a, e(hfc.g(this.y, b)), mnl.a());
        } catch (mor e2) {
            ((lpe) ((lpe) ((lpe) z.g()).i(e2)).j("com/google/android/apps/miphone/aiai/speech/experiments/config/impl/SpeechRecognitionServiceConfigReader", "computeConfig", 216, "SpeechRecognitionServiceConfigReader.java")).v("Failed to parse input flag %s", b.a);
            jpvVar = A;
        }
        jpv jpvVar3 = jpvVar;
        try {
            hinVar = (hin) mnz.parseFrom(hin.a, e(hfc.g(this.y, l)), mnl.a());
        } catch (mor e3) {
            ((lpe) ((lpe) ((lpe) z.g()).i(e3)).j("com/google/android/apps/miphone/aiai/speech/experiments/config/impl/SpeechRecognitionServiceConfigReader", "computeConfig", 227, "SpeechRecognitionServiceConfigReader.java")).v("Failed to parse input flag %s", l.a);
            hinVar = B;
        }
        hin hinVar3 = hinVar;
        try {
            hipVar = (hip) mnz.parseFrom(hip.a, e(hfc.g(this.y, m)), mnl.a());
        } catch (mor e4) {
            ((lpe) ((lpe) ((lpe) z.g()).i(e4)).j("com/google/android/apps/miphone/aiai/speech/experiments/config/impl/SpeechRecognitionServiceConfigReader", "computeConfig", 238, "SpeechRecognitionServiceConfigReader.java")).v("Failed to parse input flag %s", m.a);
            hipVar = C;
        }
        hip hipVar3 = hipVar;
        try {
            mxkVar = (mxk) mnz.parseFrom(mxk.a, e(hfc.g(this.y, h)), mnl.a());
        } catch (mor e5) {
            ((lpe) ((lpe) ((lpe) z.g()).i(e5)).j("com/google/android/apps/miphone/aiai/speech/experiments/config/impl/SpeechRecognitionServiceConfigReader", "computeConfig", 249, "SpeechRecognitionServiceConfigReader.java")).v("Failed to parse input flag %s", h.a);
            mxkVar = D;
        }
        lgq lgqVar2 = git.a;
        gis gisVar = new gis();
        gisVar.i(git.a);
        gisVar.e(git.b);
        gisVar.h(false);
        gisVar.u(false);
        gisVar.t(-1);
        gisVar.s(false);
        gisVar.q(false);
        gisVar.n(git.e);
        gisVar.p(false);
        gisVar.o(false);
        gisVar.b(false);
        gisVar.a(git.c);
        gisVar.c(git.d);
        gisVar.r(false);
        gisVar.k(0);
        gisVar.l(0);
        gisVar.g(false);
        gisVar.f(false);
        gisVar.w(5);
        gisVar.x(0);
        gisVar.v(false);
        gisVar.j(1);
        gisVar.m(true);
        gisVar.d(true);
        gisVar.y |= 524288;
        gisVar.i(lgq.i(E.a(hfc.g(this.y, a))));
        gisVar.e(jpvVar3);
        gisVar.h(hfc.c(this.y, c).booleanValue());
        gisVar.u(hfc.c(this.y, d).booleanValue());
        gisVar.t(hfc.e(this.y, e).intValue());
        gisVar.q(hfc.c(this.y, g).booleanValue());
        gisVar.n(mxkVar);
        gisVar.s(hfc.c(this.y, f).booleanValue());
        gisVar.p(hfc.c(this.y, i).booleanValue());
        gisVar.o(hfc.c(this.y, j).booleanValue());
        gisVar.b(hfc.c(this.y, k).booleanValue());
        gisVar.a(hinVar3);
        gisVar.c(hipVar3);
        gisVar.r(hfc.c(this.y, n).booleanValue());
        gisVar.k(hfc.e(this.y, o).intValue());
        gisVar.l(hfc.e(this.y, p).intValue());
        gisVar.g(hfc.c(this.y, q).booleanValue());
        gisVar.f(hfc.c(this.y, r).booleanValue());
        gisVar.x(hfc.e(this.y, s).intValue());
        gisVar.w(hfc.e(this.y, t).intValue());
        gisVar.v(hfc.c(this.y, u).booleanValue());
        gisVar.j(hfc.e(this.y, v).intValue());
        gisVar.m(hfc.c(this.y, w).booleanValue());
        gisVar.d(hfc.c(this.y, x).booleanValue());
        if (gisVar.y == 1048575 && (lgqVar = gisVar.a) != null && (jpvVar2 = gisVar.b) != null && (mxkVar2 = gisVar.h) != null && (hinVar2 = gisVar.l) != null && (hipVar2 = gisVar.m) != null) {
            return new git(lgqVar, jpvVar2, gisVar.c, gisVar.d, gisVar.e, gisVar.f, gisVar.g, mxkVar2, gisVar.i, gisVar.j, gisVar.k, hinVar2, hipVar2, gisVar.n, gisVar.o, gisVar.p, gisVar.q, gisVar.r, gisVar.s, gisVar.t, gisVar.u, gisVar.v, gisVar.w, gisVar.x);
        }
        StringBuilder sb = new StringBuilder();
        if (gisVar.a == null) {
            sb.append(" firstPartyAppWhitelist");
        }
        if (gisVar.b == null) {
            sb.append(" domainIdMap");
        }
        if ((gisVar.y & 1) == 0) {
            sb.append(" enabled");
        }
        if ((gisVar.y & 2) == 0) {
            sb.append(" systemLpDownloadOnStartEnabled");
        }
        if ((gisVar.y & 4) == 0) {
            sb.append(" sodaTtlSec");
        }
        if ((gisVar.y & 8) == 0) {
            sb.append(" sodaAudioDumpToDiskEnabled");
        }
        if ((gisVar.y & 16) == 0) {
            sb.append(" resumableDiarizationEnabled");
        }
        if (gisVar.h == null) {
            sb.append(" onDeviceBiasingParams");
        }
        if ((gisVar.y & 32) == 0) {
            sb.append(" recognitionSessionLoggingUsesWordSeparator");
        }
        if ((gisVar.y & 64) == 0) {
            sb.append(" recognitionSessionLoggingUsesLangIdEvents");
        }
        if ((gisVar.y & 128) == 0) {
            sb.append(" clearLoggingEventsIfTooMuchMemory");
        }
        if (gisVar.l == null) {
            sb.append(" biasNameOptions");
        }
        if (gisVar.m == null) {
            sb.append(" commandBiasingEmergencyFixConfig");
        }
        if ((gisVar.y & 256) == 0) {
            sb.append(" skipModelDownloadUserConfirmation");
        }
        if ((gisVar.y & 512) == 0) {
            sb.append(" multilangMaxNumberOfSwitchesPerFinal");
        }
        if ((gisVar.y & 1024) == 0) {
            sb.append(" multilangNoSwitchAfterMsPerFinal");
        }
        if ((gisVar.y & 2048) == 0) {
            sb.append(" enableContextBiasingForMultilang");
        }
        if ((gisVar.y & 4096) == 0) {
            sb.append(" enableBestEffortSwitchUponFinalForMultilang");
        }
        if ((gisVar.y & 8192) == 0) {
            sb.append(" wordLevelConfidenceVersion");
        }
        if ((gisVar.y & 16384) == 0) {
            sb.append(" triggerModelDownloadTimeoutSec");
        }
        if ((gisVar.y & 32768) == 0) {
            sb.append(" triggerModelDownloadListenerEnabled");
        }
        if ((gisVar.y & 65536) == 0) {
            sb.append(" maxConcurrentRecognitionSessions");
        }
        if ((gisVar.y & 131072) == 0) {
            sb.append(" multilangSessionRewindEnabled");
        }
        if ((gisVar.y & 262144) == 0) {
            sb.append(" diarizationContextAlignmentEnabled");
        }
        if ((gisVar.y & 524288) == 0) {
            sb.append(" enableLocaleValidation");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
