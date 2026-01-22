package defpackage;

import android.view.autofill.AutofillId;
import com.google.android.libraries.barhopper.Barcode;
import java.util.Map;
/* compiled from: PG */
/* renamed from: grv  reason: default package */
/* loaded from: classes.dex */
final class grv extends ogp implements oft {
    private final /* synthetic */ int i;
    public static final grv h = new grv(7);
    public static final grv g = new grv(6);
    public static final grv f = new grv(5);
    public static final grv e = new grv(4);
    public static final grv d = new grv(3);
    public static final grv c = new grv(2);
    public static final grv b = new grv(1);
    public static final grv a = new grv(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public grv(int i) {
        super(1);
        this.i = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        switch (this.i) {
            case 0:
                izc izcVar = (izc) obj;
                ogo.e(izcVar, "$this$dataTypeDescriptor");
                int i = ogx.a;
                izcVar.l("autofillId", izcVar.k("android.view.autofill.AutofillId", new ogj(AutofillId.class), b));
                izcVar.l("messageId", izp.c);
                izcVar.l("messageLength", izp.c);
                return ocn.a;
            case 1:
                ogo.e((izc) obj, "$this$dataTypeDescriptor");
                return ocn.a;
            case 2:
                izc izcVar2 = (izc) obj;
                ogo.e(izcVar2, "$this$dataTypeDescriptor");
                izcVar2.l("key", izx.c);
                int i2 = ogx.a;
                izcVar2.l("value", new izq(izcVar2.k("com.google.android.apps.miphone.aiai.translate.pecan.TranslateMessageData", new ogj(grx.class), a)));
                return ocn.a;
            case 3:
                ogo.e((izc) obj, "$this$dataTypeDescriptor");
                return ocn.a;
            case 4:
                izc izcVar3 = (izc) obj;
                ogo.e(izcVar3, "$this$dataTypeDescriptor");
                int i3 = ogx.a;
                izcVar3.l("autofillId", izcVar3.k("android.view.autofill.AutofillId", new ogj(AutofillId.class), d));
                izcVar3.l("messageId", izp.c);
                izcVar3.l("messageLength", izp.c);
                return ocn.a;
            case Barcode.PRODUCT /* 5 */:
                ogo.e((izc) obj, "$this$dataTypeDescriptor");
                return ocn.a;
            case Barcode.SMS /* 6 */:
                a.v((izc) obj);
                return ocn.a;
            default:
                izc izcVar4 = (izc) obj;
                ogo.e(izcVar4, "$this$dataTypeDescriptor");
                izcVar4.l("version", izr.c);
                int i4 = ogx.a;
                izcVar4.l("langToMsgDatas", new izq(izcVar4.k("MapStringValueToListValue", new ogj(Map.Entry.class), c)));
                izcVar4.l("lowLangConfidentMsgDatas", new izq(izcVar4.k("com.google.android.apps.miphone.aiai.translate.pecan.TranslateMessageData", new ogj(grx.class), e)));
                izcVar4.l("activityId", new izt(izcVar4.k("com.google.android.apps.miphone.aiai.api.visualcortex.AiAiActivityId", new ogj(bqh.class), f)));
                izcVar4.l("receivedMsgLanguage", new izt(izx.c));
                izcVar4.l("majorReceivedMsgLanguages", new izq(izx.c));
                izcVar4.l("appPackageName", izcVar4.k("com.google.android.apps.miphone.aiai.pecan.api.SemanticName.PackageName", new ogj(fvu.class), g));
                izcVar4.l("windowToken", new izt(new izu()));
                izcVar4.l("version", izr.c);
                return ocn.a;
        }
    }
}
