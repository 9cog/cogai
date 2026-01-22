package com.google.android.apps.miphone.aiai.textclassifier.service;

import android.os.CancellationSignal;
import android.service.textclassifier.TextClassifierService;
import android.view.textclassifier.ConversationActions;
import android.view.textclassifier.SelectionEvent;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationSessionId;
import android.view.textclassifier.TextClassifierEvent;
import android.view.textclassifier.TextLanguage;
import android.view.textclassifier.TextLinks;
import android.view.textclassifier.TextSelection;
import com.google.android.apps.miphone.aiai.textclassifier.service.QAiaiTextClassifierService;
import j$.util.Optional;
import java.io.FileDescriptor;
import java.io.PrintWriter;
/* compiled from: PG */
/* loaded from: classes.dex */
public class QAiaiTextClassifierService extends gqw {
    public static final lph a = fmf.a;
    public nco b;
    public Optional c;
    public edc d;
    public eqg e;

    protected final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        ((gnv) this.b.a()).l(printWriter);
    }

    public final void onClassifyText(TextClassificationSessionId textClassificationSessionId, TextClassification.Request request, CancellationSignal cancellationSignal, TextClassifierService.Callback callback) {
        eqg eqgVar = this.e;
        eqgVar.a("QAiaiTextClassifierService", "onClassifyText");
        eqgVar.h(new gqx(this, request, textClassificationSessionId, callback, 0));
    }

    @Override // defpackage.gqw
    public final void onCreate() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService", "onCreate", 97, "QAiaiTextClassifierService.java")).s("AiaiTextClassifierService.onCreate()");
        super.onCreate();
        eqg eqgVar = this.e;
        eqgVar.a("QAiaiTextClassifierService", "onCreate");
        eqgVar.h(new gqz(this, 2));
    }

    public final void onCreateTextClassificationSession(TextClassificationContext textClassificationContext, TextClassificationSessionId textClassificationSessionId) {
        eqg eqgVar = this.e;
        eqgVar.a("QAiaiTextClassifierService", "onCreateTextClassificationSession");
        eqgVar.h(new grc(this, textClassificationSessionId, textClassificationContext, 0));
    }

    public final void onDestroy() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService", "onDestroy", 116, "QAiaiTextClassifierService.java")).s("AiaiTextClassifierService.onDestroy()");
        super.onDestroy();
        eqg eqgVar = this.e;
        eqgVar.a("QAiaiTextClassifierService", "onDestroy");
        eqgVar.h(new gqz(this, 0));
    }

    public final void onDestroyTextClassificationSession(final TextClassificationSessionId textClassificationSessionId) {
        eqg eqgVar = this.e;
        eqgVar.a("QAiaiTextClassifierService", "onDestroyTextClassificationSession");
        eqgVar.h(new Runnable() { // from class: grb
            @Override // java.lang.Runnable
            public final void run() {
                TextClassificationSessionId textClassificationSessionId2 = textClassificationSessionId;
                ((lpe) ((lpe) QAiaiTextClassifierService.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService", "onDestroyTextClassificationSession", 320, "QAiaiTextClassifierService.java")).v("onDestroyTextClassificationSession = %s", textClassificationSessionId2);
                ((gnv) QAiaiTextClassifierService.this.b.a()).n(textClassificationSessionId2);
            }
        });
    }

    public final void onDetectLanguage(TextClassificationSessionId textClassificationSessionId, TextLanguage.Request request, CancellationSignal cancellationSignal, TextClassifierService.Callback callback) {
        eqg eqgVar = this.e;
        eqgVar.a("QAiaiTextClassifierService", "onDetectLanguage");
        eqgVar.h(new gqx(this, textClassificationSessionId, request, callback, 1));
    }

    public final void onGenerateLinks(TextClassificationSessionId textClassificationSessionId, TextLinks.Request request, CancellationSignal cancellationSignal, TextClassifierService.Callback callback) {
        eqg eqgVar = this.e;
        eqgVar.a("QAiaiTextClassifierService", "onGenerateLinks");
        eqgVar.h(new gqx(this, textClassificationSessionId, request, callback, 2));
    }

    public final void onSelectionEvent(TextClassificationSessionId textClassificationSessionId, SelectionEvent selectionEvent) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService", "onSelectionEvent", 289, "QAiaiTextClassifierService.java")).v("onSelectionEvent = %s", selectionEvent);
        ((gnv) this.b.a()).o(textClassificationSessionId, selectionEvent);
    }

    public final void onSuggestConversationActions(TextClassificationSessionId textClassificationSessionId, ConversationActions.Request request, CancellationSignal cancellationSignal, TextClassifierService.Callback callback) {
        eqg eqgVar = this.e;
        eqgVar.a("QAiaiTextClassifierService", "onSuggestConversationActions");
        eqgVar.h(new gqx(this, textClassificationSessionId, request, callback, 4));
    }

    public final void onSuggestSelection(TextClassificationSessionId textClassificationSessionId, TextSelection.Request request, CancellationSignal cancellationSignal, TextClassifierService.Callback callback) {
        eqg eqgVar = this.e;
        eqgVar.a("QAiaiTextClassifierService", "onSuggestSelection");
        eqgVar.h(new gqx(this, textClassificationSessionId, request, callback, 3));
    }

    public final void onTextClassifierEvent(TextClassificationSessionId textClassificationSessionId, TextClassifierEvent textClassifierEvent) {
        eqg eqgVar = this.e;
        eqgVar.a("QAiaiTextClassifierService", "onTextClassifierEvent");
        eqgVar.h(new grc(this, textClassifierEvent, textClassificationSessionId, 1));
    }
}
