package defpackage;

import android.service.textclassifier.TextClassifierService;
import android.view.textclassifier.SelectionEvent;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationSessionId;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: gny  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gny implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ gny(goe goeVar, TextClassifierService.Callback callback, Object obj, int i) {
        this.d = i;
        this.a = goeVar;
        this.c = callback;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, hdy] */
    /* JADX WARN: Type inference failed for: r1v13, types: [fmj, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v15, types: [android.service.textclassifier.TextClassifierService$Callback, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v16, types: [android.service.textclassifier.TextClassifierService$Callback, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v17, types: [android.service.textclassifier.TextClassifierService$Callback, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2;
        int i = this.d;
        int i2 = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                final Object obj3 = this.b;
                                final goe goeVar = (goe) this.a;
                                goeVar.q(this.c, new Callable() { // from class: goc
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        int i3 = r3;
                                        if (i3 != 0) {
                                            if (i3 != 1) {
                                                return goeVar.b.c((bpr) obj3, false);
                                            }
                                            bpe a = goeVar.b.a((bpc) obj3, false);
                                            lgq lgqVar = a.a;
                                            if (lgqVar != null) {
                                                for (int i4 = 0; i4 < ((lmc) lgqVar).c; i4++) {
                                                    bpb bpbVar = (bpb) lgqVar.get(i4);
                                                    ((lpe) goe.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "suggestConversationActions", 248, "AiaiTextClassifierServiceConnectorImpl.java")).G("AiaiTextClassifierServiceConnector.onSuggestConversationActions %s %s", bpbVar.a, bpbVar.b);
                                                }
                                            }
                                            return a;
                                        }
                                        return goeVar.b.d((bpx) obj3, false);
                                    }
                                }, "onGenerateLinks");
                                return;
                            }
                            final Object obj4 = this.b;
                            final goe goeVar2 = (goe) this.a;
                            goeVar2.q(this.c, new Callable() { // from class: goc
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    int i3 = r3;
                                    if (i3 != 0) {
                                        if (i3 != 1) {
                                            return goeVar2.b.c((bpr) obj4, false);
                                        }
                                        bpe a = goeVar2.b.a((bpc) obj4, false);
                                        lgq lgqVar = a.a;
                                        if (lgqVar != null) {
                                            for (int i4 = 0; i4 < ((lmc) lgqVar).c; i4++) {
                                                bpb bpbVar = (bpb) lgqVar.get(i4);
                                                ((lpe) goe.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "suggestConversationActions", 248, "AiaiTextClassifierServiceConnectorImpl.java")).G("AiaiTextClassifierServiceConnector.onSuggestConversationActions %s %s", bpbVar.a, bpbVar.b);
                                            }
                                        }
                                        return a;
                                    }
                                    return goeVar2.b.d((bpx) obj4, false);
                                }
                            }, "onDetectLanguage");
                            return;
                        }
                        final Object obj5 = this.b;
                        final goe goeVar3 = (goe) this.a;
                        goeVar3.q(this.c, new Callable() { // from class: goc
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                int i3 = r3;
                                if (i3 != 0) {
                                    if (i3 != 1) {
                                        return goeVar3.b.c((bpr) obj5, false);
                                    }
                                    bpe a = goeVar3.b.a((bpc) obj5, false);
                                    lgq lgqVar = a.a;
                                    if (lgqVar != null) {
                                        for (int i4 = 0; i4 < ((lmc) lgqVar).c; i4++) {
                                            bpb bpbVar = (bpb) lgqVar.get(i4);
                                            ((lpe) goe.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "suggestConversationActions", 248, "AiaiTextClassifierServiceConnectorImpl.java")).G("AiaiTextClassifierServiceConnector.onSuggestConversationActions %s %s", bpbVar.a, bpbVar.b);
                                        }
                                    }
                                    return a;
                                }
                                return goeVar3.b.d((bpx) obj5, false);
                            }
                        }, "onSuggestConversationActions");
                        return;
                    }
                    goe goeVar4 = (goe) this.b;
                    goeVar4.r();
                    lgq lgqVar = goeVar4.h;
                    int size = lgqVar.size();
                    while (i2 < size) {
                        ((gov) lgqVar.get(i2)).b((TextClassificationSessionId) this.c, this.a);
                        i2++;
                    }
                    return;
                }
                Object obj6 = this.b;
                if (obj6 != null) {
                    Object obj7 = this.c;
                    goe goeVar5 = (goe) this.a;
                    goeVar5.i.b(obj6, obj7);
                    String valueOf = String.valueOf(String.valueOf(UUID.randomUUID()));
                    TextClassificationSessionId textClassificationSessionId = (TextClassificationSessionId) obj6;
                    goeVar5.e.c(textClassificationSessionId.toString(), ((TextClassificationContext) obj7).getPackageName());
                    goeVar5.e.b(textClassificationSessionId.toString(), "aiaitc-".concat(valueOf));
                    lgq lgqVar2 = goeVar5.g;
                    int size2 = lgqVar2.size();
                    while (i2 < size2) {
                        ((gnx) lgqVar2.get(i2)).a();
                        i2++;
                    }
                    return;
                }
                return;
            }
            goe goeVar6 = (goe) this.c;
            goeVar6.c.b("AiaiTextClassifier." + ((String) this.b) + ".Failed");
            nzn nznVar = goeVar6.l;
            boolean a = nznVar.b.a();
            Object obj8 = this.a;
            if (!a || ((Random) nznVar.a).nextInt(100) >= ((ehv) nznVar.c.f()).a) {
                ((lpe) ((lpe) ((lpe) fkx.a.h()).i((Throwable) obj8)).j("com/google/android/apps/miphone/aiai/common/logging/feedback/impl/SampledSilentFeedback", "reportCrash", '\'', "SampledSilentFeedback.java")).s("Today is your lucky day! SampledSilentFeedback decided not to crash.");
                return;
            }
            throw new eef((Throwable) obj8);
        }
        goe goeVar7 = (goe) this.a;
        goeVar7.r();
        lgq lgqVar3 = goeVar7.h;
        int size3 = lgqVar3.size();
        while (true) {
            obj = this.c;
            obj2 = this.b;
            if (i2 >= size3) {
                break;
            }
            ((gov) lgqVar3.get(i2)).a((TextClassificationSessionId) obj2, (SelectionEvent) obj);
            i2++;
        }
        if (obj2 != null && ((SelectionEvent) obj).getEventType() == 105) {
            goeVar7.e.d(((TextClassificationSessionId) obj2).toString());
        }
        goeVar7.c.c();
        ((SelectionEvent) obj).getEventType();
        ((lpe) goe.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "onSelectionEvent", 219, "AiaiTextClassifierServiceConnectorImpl.java")).v("AiaiTextClassifier.SelectionEventByEventType: %s", goeVar7.c.c());
    }

    public /* synthetic */ gny(goe goeVar, TextClassificationSessionId textClassificationSessionId, Object obj, int i) {
        this.d = i;
        this.b = goeVar;
        this.c = textClassificationSessionId;
        this.a = obj;
    }

    public /* synthetic */ gny(goe goeVar, TextClassificationSessionId textClassificationSessionId, Object obj, int i, byte[] bArr) {
        this.d = i;
        this.a = goeVar;
        this.b = textClassificationSessionId;
        this.c = obj;
    }

    public /* synthetic */ gny(goe goeVar, String str, Throwable th, int i) {
        this.d = i;
        this.c = goeVar;
        this.b = str;
        this.a = th;
    }
}
