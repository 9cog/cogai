package defpackage;

import android.service.textclassifier.TextClassifierService;
import android.view.textclassifier.TextSelection;
import com.google.android.apps.miphone.aiai.textclassifier.service.QAiaiTextClassifierService;
/* compiled from: PG */
/* renamed from: grd  reason: default package */
/* loaded from: classes.dex */
final class grd implements TextClassifierService.Callback {
    final /* synthetic */ TextSelection.Request a;
    final /* synthetic */ TextClassifierService.Callback b;
    final /* synthetic */ QAiaiTextClassifierService c;

    public grd(QAiaiTextClassifierService qAiaiTextClassifierService, TextSelection.Request request, TextClassifierService.Callback callback) {
        this.a = request;
        this.b = callback;
        this.c = qAiaiTextClassifierService;
    }

    public final void onFailure(CharSequence charSequence) {
        this.b.onFailure(charSequence);
    }

    public final /* synthetic */ void onSuccess(Object obj) {
        String str;
        bqc bqcVar = (bqc) obj;
        TextSelection.Builder builder = new TextSelection.Builder(bqcVar.a, bqcVar.b);
        lgq lgqVar = bqcVar.d;
        int i = ((lmc) lgqVar).c;
        for (int i2 = 0; i2 < i; i2++) {
            bpg bpgVar = (bpg) lgqVar.get(i2);
            if (bpgVar.a.equals("entity")) {
                str = gkb.h(bpgVar);
            } else {
                str = bpgVar.a;
            }
            builder.setEntityType(str, bpgVar.b);
        }
        builder.setId(bqcVar.c);
        int i3 = us.a;
        TextSelection build = builder.build();
        QAiaiTextClassifierService qAiaiTextClassifierService = this.c;
        this.a.getText();
        qAiaiTextClassifierService.c.isPresent();
        this.b.onSuccess(build);
    }
}
