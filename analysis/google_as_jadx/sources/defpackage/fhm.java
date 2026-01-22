package defpackage;
/* compiled from: PG */
/* renamed from: fhm  reason: default package */
/* loaded from: classes.dex */
final class fhm extends ogp implements oft {
    private final /* synthetic */ int h;
    public static final fhm g = new fhm(6);
    public static final fhm f = new fhm(5);
    public static final fhm e = new fhm(4);
    public static final fhm d = new fhm(3);
    public static final fhm c = new fhm(2);
    public static final fhm b = new fhm(1);
    public static final fhm a = new fhm(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fhm(int i) {
        super(1);
        this.h = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                izc izcVar = (izc) obj;
                                ogo.e(izcVar, "$this$dataTypeDescriptor");
                                izcVar.l("triggerTime", izo.c);
                                izcVar.l("packageName", izx.c);
                                izcVar.l("userId", izp.c);
                                izcVar.l("query", izx.c);
                                izcVar.l("resultType", new izm("com.google.android.apps.miphone.aiai.echo.search.ResultType", obr.P("APPLICATION", "SHORTCUT", "PEOPLE", "ACTION", "SETTING", "PHOTO", "SLICE", "WIDGETS", "PLAY", "SUGGEST", "ASSISTANT", "CHROMETAB", "SESSION_INFO", "TIPS", "QS_TILE", "LEGACY_SHORTCUT", "WEB_SUGGEST", "NO_FULFILLMENT", "EDUCARD", "SYSTEM_POINTER", "VIDEO", "LOCATION", "TEXT_HEADER_ROW", "ZERO_STATE_TOGGLE")));
                                izcVar.l("actionType", izp.c);
                                izcVar.l("resultId", izx.c);
                                izcVar.l("eventType", new izm("com.google.android.apps.miphone.aiai.echo.commons.EventType", obr.P("APP_TARGET", "NOTIFICATION", "BLOCKED_APP", "CONTEXT_WIFI", "CONTEXT_AUDIO_DEVICE", "SHARESHEET", "SCREENSHOT", "SEARCH", "PRIORITY_SUGGESTION", "PRIORITY_SUGGESTION_OPT_OUT", "SMARTSPACE", "TOAST_CORPUS_RESULT", "PNB_AGGREGATION", "IN_APP_INTERACTION", "SEARCH_BLOCKED_ZERO_STATE", "CHAT_MESSAGE", "FA_SCORE_P_CORPUS", "FA_SCORE_P_QUERY")));
                                izcVar.l("blob", izi.c);
                                int i2 = ogx.a;
                                izcVar.l("searchEventProto", izcVar.k("com.google.android.apps.miphone.aiai.echo.proto.SearchEventProtos.EchoSearchEventProto", new ogj(fgx.class), f));
                                return ocn.a;
                            }
                            izc izcVar2 = (izc) obj;
                            ogo.e(izcVar2, "$this$dataTypeDescriptor");
                            izcVar2.l("query", izx.c);
                            int i3 = ogx.a;
                            izcVar2.l("queryBytes", izcVar2.k("com.google.protobuf.ByteString", new ogj(mmy.class), b));
                            izcVar2.l("actionType", izp.c);
                            izcVar2.l("triggerTimeMillis", izr.c);
                            izcVar2.l("resultId", izx.c);
                            izcVar2.l("resultIdBytes", izcVar2.k("com.google.protobuf.ByteString", new ogj(mmy.class), a));
                            izcVar2.l("resultTypeName", izx.c);
                            izcVar2.l("resultTypeNameBytes", izcVar2.k("com.google.protobuf.ByteString", new ogj(mmy.class), c));
                            izcVar2.l("packageName", izx.c);
                            izcVar2.l("packageNameBytes", izcVar2.k("com.google.protobuf.ByteString", new ogj(mmy.class), d));
                            izcVar2.l("userId", izp.c);
                            izcVar2.l("location", izx.c);
                            izcVar2.l("locationBytes", izcVar2.k("com.google.protobuf.ByteString", new ogj(mmy.class), e));
                            return ocn.a;
                        }
                        fha.a((izc) obj);
                        return ocn.a;
                    }
                    fha.a((izc) obj);
                    return ocn.a;
                }
                fha.a((izc) obj);
                return ocn.a;
            }
            fha.a((izc) obj);
            return ocn.a;
        }
        fha.a((izc) obj);
        return ocn.a;
    }
}
