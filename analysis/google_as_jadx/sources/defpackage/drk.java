package defpackage;
/* compiled from: PG */
/* renamed from: drk  reason: default package */
/* loaded from: classes.dex */
final class drk extends ogp implements oft {
    public static final drk a = new drk();

    public drk() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        izc izcVar = (izc) obj;
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        izcVar.l("timestampMillis", izr.c);
        izcVar.l("countryCode", izx.c);
        izcVar.l("shardVersion", izp.c);
        izcVar.l("shardCountry", izx.c);
        izcVar.l("packageName", izx.c);
        izcVar.l("recognitionResult", new izm("com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.NowPlayingFederatedRecognitionResult", obr.P("RECOGNITION_RESULT_UNSPECIFIED", "RECOGNIZED", "NOT_RECOGNIZED", "NOT_MUSIC", "RECOGNIZED_DENYLISTED", "SUPPRESSED_AUDIO_PLAYING", "SUPPRESSED_AUDIO_RECORDING", "SUPPRESSED_PHONE_CALL", "SUPPRESSED_NOT_SYSTEM_USER", "SUPPRESSED_AUDIO_CASTING", "DELAYED", "UNRECOGNIZED")));
        izcVar.l("recognitionTrigger", new izm("com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.NowPlayingFederatedRecognitionTrigger", obr.P("UNSPECIFIED", "DSP_MODEL", "GET_MODEL_STATE_SCREEN_ON", "CLOUD_SEARCH", "DSP_NEGATIVE_EVENT", "DSP_MUSIC_BREAK_MODEL", "UNRECOGNIZED")));
        izcVar.l("detectedMusicScore", izn.c);
        izcVar.l("comparisonToLastMatch", new izm("com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.NowPlayingFederatedLastMatchComparison", obr.P("LAST_MATCH_COMPARISON_UNSPECIFIED", "SAME_AS_LAST_MATCH", "DIFFERENT_FROM_LAST_MATCH", "UNRECOGNIZED")));
        return ocn.a;
    }
}
