package defpackage;

import android.app.contentsuggestions.ClassificationsRequest;
import android.app.contentsuggestions.ContentSuggestionsManager;
import android.app.contentsuggestions.SelectionsRequest;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.apps.miphone.aiai.app.AiAiContentSuggestionsService;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: brw  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class brw implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ brw(AiAiContentSuggestionsService aiAiContentSuggestionsService, ClassificationsRequest classificationsRequest, ContentSuggestionsManager.ClassificationsCallback classificationsCallback, int i) {
        this.d = i;
        this.a = aiAiContentSuggestionsService;
        this.b = classificationsRequest;
        this.c = classificationsCallback;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.app.contentsuggestions.ContentSuggestionsManager$ClassificationsCallback, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13, types: [android.app.contentsuggestions.ContentSuggestionsManager$SelectionsCallback, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                ?? r0 = this.b;
                Object obj = this.c;
                Object obj2 = this.a;
                try {
                    if (((SelectionsRequest) obj).getExtras() == null) {
                        ((lpe) ((lpe) AiAiContentSuggestionsService.a.h()).j("com/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService", "onSuggestContentSelections", 92, "AiAiContentSuggestionsService.java")).s("Suggest content selections request.getExtras() is null");
                        return;
                    }
                    boolean z = ((SelectionsRequest) obj).getExtras().getBoolean("is_robin_request", false);
                    if (((Optional) ((AiAiContentSuggestionsService) obj2).c.a()).isPresent() && z) {
                        ((box) ((Optional) ((AiAiContentSuggestionsService) obj2).c.a()).get()).a();
                        return;
                    }
                    ((gby) ((AiAiContentSuggestionsService) obj2).b.a()).d(((SelectionsRequest) obj).getExtras(), new frc(r0));
                    return;
                } catch (RemoteException e) {
                    ((egv) ((AiAiContentSuggestionsService) obj2).d.a()).b("Overview.onSuggestContentSelections.RemoteException");
                    ((lpe) ((lpe) ((lpe) AiAiContentSuggestionsService.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService", "onSuggestContentSelections", 'r', "AiAiContentSuggestionsService.java")).s("Unknown error in suggestContentSelections");
                    return;
                }
            }
            Object obj3 = this.b;
            Object obj4 = this.a;
            Object obj5 = this.c;
            try {
                ((gby) ((AiAiContentSuggestionsService) obj5).b.a()).a((String) obj4, (Bundle) obj3);
                return;
            } catch (RemoteException e2) {
                ((egv) ((AiAiContentSuggestionsService) obj5).d.a()).b("Overview.onNotifyInteraction.RemoteException");
                ((lpe) ((lpe) ((lpe) AiAiContentSuggestionsService.a.g()).i(e2)).j("com/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService", "onNotifyInteraction", (char) 156, "AiAiContentSuggestionsService.java")).s("Unknown error in notifyInteraction");
                return;
            }
        }
        ?? r02 = this.c;
        Object obj6 = this.b;
        Object obj7 = this.a;
        try {
            if (((ClassificationsRequest) obj6).getExtras() == null) {
                ((lpe) ((lpe) AiAiContentSuggestionsService.a.h()).j("com/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService", "onClassifyContentSelections", 128, "AiAiContentSuggestionsService.java")).s("Classify content selections request.getExtras() is null");
            } else {
                ((gby) ((AiAiContentSuggestionsService) obj7).b.a()).c(((ClassificationsRequest) obj6).getExtras(), new frd(r02));
            }
        } catch (RemoteException e3) {
            ((egv) ((AiAiContentSuggestionsService) obj7).d.a()).b("Overview.onClassifyContentSelections.RemoteException");
            ((lpe) ((lpe) ((lpe) AiAiContentSuggestionsService.a.g()).i(e3)).j("com/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService", "onClassifyContentSelections", (char) 141, "AiAiContentSuggestionsService.java")).s("Unknown error in classifyContentSelections");
        }
    }

    public /* synthetic */ brw(AiAiContentSuggestionsService aiAiContentSuggestionsService, SelectionsRequest selectionsRequest, ContentSuggestionsManager.SelectionsCallback selectionsCallback, int i) {
        this.d = i;
        this.a = aiAiContentSuggestionsService;
        this.c = selectionsRequest;
        this.b = selectionsCallback;
    }

    public /* synthetic */ brw(AiAiContentSuggestionsService aiAiContentSuggestionsService, String str, Bundle bundle, int i) {
        this.d = i;
        this.c = aiAiContentSuggestionsService;
        this.a = str;
        this.b = bundle;
    }
}
