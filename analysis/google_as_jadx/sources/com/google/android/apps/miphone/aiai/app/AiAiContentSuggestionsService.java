package com.google.android.apps.miphone.aiai.app;

import android.app.contentsuggestions.ClassificationsRequest;
import android.app.contentsuggestions.ContentSuggestionsManager;
import android.app.contentsuggestions.SelectionsRequest;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.apps.miphone.aiai.app.AiAiContentSuggestionsService;
import java.io.FileDescriptor;
import java.io.PrintWriter;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AiAiContentSuggestionsService extends bss {
    public static final lph a = fls.a;
    public nco b;
    public nco c;
    public nco d;
    public eqg e;

    protected final void dump(FileDescriptor fileDescriptor, final PrintWriter printWriter, String[] strArr) {
        eqg eqgVar = this.e;
        eqgVar.a("AiAiContentSuggestionsService", "dump");
        eqgVar.h(new Runnable() { // from class: bru
            @Override // java.lang.Runnable
            public final void run() {
                AiAiContentSuggestionsService aiAiContentSuggestionsService = AiAiContentSuggestionsService.this;
                PrintWriter printWriter2 = printWriter;
                try {
                    printWriter2.println("AiAiContentSuggestionsService running...");
                    printWriter2.println("Debug: false");
                    printWriter2.println(((gby) aiAiContentSuggestionsService.b.a()).e());
                } catch (RemoteException unused) {
                    printWriter2.println("Encounter RemoteException when dumping the service");
                }
            }
        });
    }

    public final void onClassifyContentSelections(ClassificationsRequest classificationsRequest, ContentSuggestionsManager.ClassificationsCallback classificationsCallback) {
        eqg eqgVar = this.e;
        eqgVar.a("AiAiContentSuggestionsService", "onClassifyContentSelections");
        eqgVar.h(new brw(this, classificationsRequest, classificationsCallback, 0));
    }

    @Override // defpackage.bss
    public final void onCreate() {
        super.onCreate();
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService", "onCreate", 66, "AiAiContentSuggestionsService.java")).s("Created AiAiContentSuggestionsService.");
    }

    public final void onNotifyInteraction(String str, Bundle bundle) {
        eqg eqgVar = this.e;
        eqgVar.a("AiAiContentSuggestionsService", "onNotifyInteraction");
        eqgVar.h(new brw(this, str, bundle, 1));
    }

    public final void onProcessContextImage(final int i, final Bitmap bitmap, final Bundle bundle) {
        eqg eqgVar = this.e;
        eqgVar.a("AiAiContentSuggestionsService", "onProcessContextImage");
        eqgVar.h(new Runnable() { // from class: brv
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                Bitmap bitmap2 = bitmap;
                AiAiContentSuggestionsService aiAiContentSuggestionsService = AiAiContentSuggestionsService.this;
                try {
                    ((gby) aiAiContentSuggestionsService.b.a()).b(i2, bitmap2, bundle);
                } catch (RemoteException e) {
                    ((egv) aiAiContentSuggestionsService.d.a()).b("Overview.onProcessContextImage.RemoteException");
                    ((lpe) ((lpe) ((lpe) AiAiContentSuggestionsService.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService", "onProcessContextImage", 'N', "AiAiContentSuggestionsService.java")).s("Unknown error in processContextImage");
                }
            }
        });
    }

    public final void onSuggestContentSelections(SelectionsRequest selectionsRequest, ContentSuggestionsManager.SelectionsCallback selectionsCallback) {
        eqg eqgVar = this.e;
        eqgVar.a("AiAiContentSuggestionsService", "onSuggestContentSelections");
        eqgVar.h(new brw(this, selectionsRequest, selectionsCallback, 2));
    }
}
