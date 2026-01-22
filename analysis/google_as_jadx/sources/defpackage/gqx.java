package defpackage;

import android.app.Person;
import android.os.Bundle;
import android.service.textclassifier.TextClassifierService;
import android.view.textclassifier.ConversationActions;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassificationSessionId;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextLanguage;
import android.view.textclassifier.TextLinks;
import android.view.textclassifier.TextSelection;
import com.google.android.apps.miphone.aiai.textclassifier.service.QAiaiTextClassifierService;
import j$.time.TimeConversions;
import j$.time.ZonedDateTime;
import java.util.Collection;
/* compiled from: PG */
/* renamed from: gqx  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gqx implements Runnable {
    public final /* synthetic */ QAiaiTextClassifierService a;
    public final /* synthetic */ TextClassifierService.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    private final /* synthetic */ int e;

    public /* synthetic */ gqx(QAiaiTextClassifierService qAiaiTextClassifierService, TextClassificationSessionId textClassificationSessionId, ConversationActions.Request request, TextClassifierService.Callback callback, int i) {
        this.e = i;
        this.a = qAiaiTextClassifierService;
        this.d = textClassificationSessionId;
        this.c = request;
        this.b = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Collection<String> collection;
        int i = this.e;
        String str = null;
        bpj bpjVar = null;
        bpj bpjVar2 = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ((lpe) ((lpe) QAiaiTextClassifierService.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService", "onSuggestConversationActions", 233, "QAiaiTextClassifierService.java")).s("AiaiTextClassifierService.onSuggestConversationActions");
                        gnv gnvVar = (gnv) this.a.b.a();
                        iji a = bpc.a();
                        Object obj = this.c;
                        ConversationActions.Request request = (ConversationActions.Request) obj;
                        TextClassifier.EntityConfig typeConfig = request.getTypeConfig();
                        lgl lglVar = new lgl();
                        for (ConversationActions.Message message : request.getConversation()) {
                            CharSequence text = message.getText();
                            Person author = message.getAuthor();
                            ZonedDateTime convert = TimeConversions.convert(message.getReferenceTime());
                            Bundle extras = message.getExtras();
                            oto a2 = bpl.a();
                            a2.c = text;
                            a2.b = author;
                            a2.a = convert;
                            a2.x(extras);
                            a2.e = message;
                            lglVar.h(a2.w());
                        }
                        a.n(lglVar.f());
                        a.k(request.getCallingPackageName());
                        a.h = lgq.j(request.getHints());
                        if (typeConfig != null) {
                            bpjVar = bpj.b(lgq.j(typeConfig.getHints()));
                        }
                        TextClassifierService.Callback callback = this.b;
                        Object obj2 = this.d;
                        a.g = bpjVar;
                        a.e = obj;
                        a.m(request.getMaxSuggestions());
                        a.l(request.getExtras());
                        gnvVar.g((TextClassificationSessionId) obj2, a.j(), new gre(callback, 2));
                        return;
                    }
                    ((lpe) ((lpe) QAiaiTextClassifierService.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService", "onSuggestSelection", 135, "QAiaiTextClassifierService.java")).s("AiaiTextClassifierService.onSuggestSelection");
                    QAiaiTextClassifierService qAiaiTextClassifierService = this.a;
                    bpz a3 = bqa.a();
                    int i2 = us.a;
                    Object obj3 = this.d;
                    TextSelection.Request request2 = (TextSelection.Request) obj3;
                    a3.c = Boolean.valueOf(request2.shouldIncludeTextClassification());
                    a3.e(request2.getText());
                    a3.d(request2.getStartIndex());
                    a3.b(request2.getEndIndex());
                    a3.a = request2.getDefaultLocales();
                    a3.b = request2.getCallingPackageName();
                    a3.d = obj3;
                    ((gnv) qAiaiTextClassifierService.b.a()).h((TextClassificationSessionId) this.c, a3.a(), new grd(qAiaiTextClassifierService, request2, this.b));
                    return;
                }
                ((lpe) QAiaiTextClassifierService.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService", "onGenerateLinks", 202, "QAiaiTextClassifierService.java")).s("AiaiTextClassifierService.onGenerateLinks");
                gnv gnvVar2 = (gnv) this.a.b.a();
                bpw a4 = bpx.a();
                Object obj4 = this.d;
                TextLinks.Request request3 = (TextLinks.Request) obj4;
                TextClassifier.EntityConfig entityConfig = request3.getEntityConfig();
                a4.c(request3.getText());
                if (entityConfig != null) {
                    if (entityConfig.getHints() != null) {
                        collection = entityConfig.getHints();
                    } else {
                        int i3 = lgq.d;
                        collection = lmc.a;
                    }
                    bpjVar2 = bpj.a(lgq.j(entityConfig.resolveEntityListModifications(collection)));
                }
                TextClassifierService.Callback callback2 = this.b;
                Object obj5 = this.c;
                a4.a = bpjVar2;
                a4.b = request3.getDefaultLocales();
                a4.c = request3.getCallingPackageName();
                a4.d = obj4;
                gnvVar2.c((TextClassificationSessionId) obj5, a4.a(), new gre(callback2, 0));
                return;
            }
            ((lpe) QAiaiTextClassifierService.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService", "onDetectLanguage", 264, "QAiaiTextClassifierService.java")).s("AiaiTextClassifierService.onDetectLanguage");
            nqj a5 = bpr.a();
            Object obj6 = this.d;
            TextLanguage.Request request4 = (TextLanguage.Request) obj6;
            a5.v(request4.getText());
            a5.a = obj6;
            a5.u(request4.getExtras());
            ((gnv) this.a.b.a()).b((TextClassificationSessionId) this.c, a5.t(), new gre(this.b, 3));
            return;
        }
        ((lpe) ((lpe) QAiaiTextClassifierService.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService", "onClassifyText", 169, "QAiaiTextClassifierService.java")).s("AiaiTextClassifierService.onClassifyText");
        QAiaiTextClassifierService qAiaiTextClassifierService2 = this.a;
        qAiaiTextClassifierService2.c.isPresent();
        gnv gnvVar3 = (gnv) qAiaiTextClassifierService2.b.a();
        Object obj7 = this.d;
        if (obj7 != null) {
            str = ((TextClassificationSessionId) obj7).toString();
        }
        TextClassifierService.Callback callback3 = this.b;
        Object obj8 = this.c;
        bpm a6 = bpn.a();
        a6.e = str;
        TextClassification.Request request5 = (TextClassification.Request) obj8;
        a6.e(request5.getText());
        a6.d(request5.getStartIndex());
        a6.b(request5.getEndIndex());
        a6.a = request5.getDefaultLocales();
        a6.b = TimeConversions.convert(request5.getReferenceTime());
        a6.c = request5.getCallingPackageName();
        a6.d = obj8;
        a6.c(request5.getExtras());
        gnvVar3.a((TextClassificationSessionId) obj7, a6.a(), new gre(callback3, 1));
    }

    public /* synthetic */ gqx(QAiaiTextClassifierService qAiaiTextClassifierService, Object obj, Object obj2, TextClassifierService.Callback callback, int i) {
        this.e = i;
        this.a = qAiaiTextClassifierService;
        this.c = obj;
        this.d = obj2;
        this.b = callback;
    }
}
