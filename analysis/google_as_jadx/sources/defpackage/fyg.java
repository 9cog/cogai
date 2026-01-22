package defpackage;
/* compiled from: PG */
/* renamed from: fyg  reason: default package */
/* loaded from: classes.dex */
final class fyg extends ogp implements oft {
    private final /* synthetic */ int f;
    public static final fyg e = new fyg(4);
    public static final fyg d = new fyg(3);
    public static final fyg c = new fyg(2);
    public static final fyg b = new fyg(1);
    public static final fyg a = new fyg(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fyg(int i) {
        super(1);
        this.f = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.f;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        izc izcVar = (izc) obj;
                        ogo.e(izcVar, "$this$dataTypeDescriptor");
                        izcVar.l("version", izr.c);
                        int i2 = ogx.a;
                        izcVar.l("languageDetectionResults", new izq(izcVar.k("com.google.android.apps.miphone.aiai.pecan.labelers.languagedetection.LanguageDetectionResult", new ogj(fyi.class), d)));
                        return ocn.a;
                    }
                    izc izcVar2 = (izc) obj;
                    ogo.e(izcVar2, "$this$dataTypeDescriptor");
                    int i3 = ogx.a;
                    izcVar2.l("messageId", izcVar2.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.MessageId", new ogj(fvm.class), b));
                    izcVar2.l("scoredMessageLanguages", new izq(izcVar2.k("com.google.android.apps.miphone.aiai.pecan.labelers.languagedetection.ScoredLangIdPair", new ogj(fyj.class), a)));
                    izcVar2.l("mostConfidentLanguage", izcVar2.k("com.google.android.apps.miphone.aiai.pecan.labelers.languagedetection.ScoredLangIdPair", new ogj(fyj.class), c));
                    return ocn.a;
                }
                izc izcVar3 = (izc) obj;
                ogo.e(izcVar3, "$this$dataTypeDescriptor");
                izcVar3.l("langId", izx.c);
                izcVar3.l("confidence", izn.c);
                return ocn.a;
            }
            return dor.H(obj);
        }
        izc izcVar4 = (izc) obj;
        ogo.e(izcVar4, "$this$dataTypeDescriptor");
        izcVar4.l("langId", izx.c);
        izcVar4.l("confidence", izn.c);
        return ocn.a;
    }
}
