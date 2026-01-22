package defpackage;

import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationSessionId;
import com.google.android.apps.miphone.aiai.textclassifier.service.QAiaiTextClassifierService;
/* compiled from: PG */
/* renamed from: grc  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class grc implements Runnable {
    public final /* synthetic */ QAiaiTextClassifierService a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ grc(QAiaiTextClassifierService qAiaiTextClassifierService, Object obj, Object obj2, int i) {
        this.d = i;
        this.a = qAiaiTextClassifierService;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d != 0) {
            Object obj = this.b;
            ((lpe) QAiaiTextClassifierService.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService", "onTextClassifierEvent", 299, "QAiaiTextClassifierService.java")).v("onTextClassifierEvent = %s", obj);
            ((gnv) this.a.b.a()).p((TextClassificationSessionId) this.c, obj);
            return;
        }
        Object obj2 = this.b;
        ((lpe) ((lpe) QAiaiTextClassifierService.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService", "onCreateTextClassificationSession", 310, "QAiaiTextClassifierService.java")).v("onCreateTextClassificationSession = %s", obj2);
        ((gnv) this.a.b.a()).m((TextClassificationContext) this.c, (TextClassificationSessionId) obj2);
    }
}
