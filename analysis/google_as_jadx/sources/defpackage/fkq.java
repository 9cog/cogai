package defpackage;
/* compiled from: PG */
/* renamed from: fkq  reason: default package */
/* loaded from: classes.dex */
final class fkq extends ogp implements oft {
    private final /* synthetic */ int c;
    public static final fkq b = new fkq(1);
    public static final fkq a = new fkq(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fkq(int i) {
        super(1);
        this.c = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.c != 0) {
            izc izcVar = (izc) obj;
            ogo.e(izcVar, "$this$dataTypeDescriptor");
            izcVar.l("term", izx.c);
            izcVar.l("topSupportingInteractionType", new izm("com.google.android.apps.miphone.aiai.interestsmodel.schema.EntityInference.EntityInteractionType", obr.P("CALL", "COPY_TO_CLIPBOARD", "EMAIL_SNIPPET", "EMAIL_SENDER", "EMAIL_TITLE", "FEED_POST_AUTHOR", "FOLLOW", "LISTEN_TO_MUSIC", "NAVIGATE", "RECEIVE_CHAT_MESSAGE", "SEARCH_ON_GOOGLE", "SEND_CHAT_MESSAGE", "TYPING", "VIEW_ON_SCREEN", "VISIT_PROFILE_PAGE", "VISIT_WEBSITE", "WATCH_VIDEO_CLIP", "PROMINENT_SCREEN_ENTITY", "PROMINENT_SCREEN_ENTITY_RAW")));
            izcVar.l("kgCollections", new izq(izx.c));
            izcVar.l("sourcePackages", new izq(izx.c));
            izcVar.l("tcConfidenceScore", izn.c);
            izcVar.l("interactionsCount", izp.c);
            return ocn.a;
        }
        izc izcVar2 = (izc) obj;
        ogo.e(izcVar2, "$this$dataTypeDescriptor");
        int i = ogx.a;
        izcVar2.l("terms", new izq(izcVar2.k("com.google.android.apps.miphone.aiai.interestsmodel.api.AsrBiasingInfo.BiasedTerm", new ogj(fko.class), b)));
        izcVar2.l("boostValue", izn.c);
        return ocn.a;
    }
}
