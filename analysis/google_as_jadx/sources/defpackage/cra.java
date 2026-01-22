package defpackage;

import com.google.android.apps.miphone.aiai.captions.quicksetting.CaptionsTileService;
/* compiled from: PG */
/* renamed from: cra  reason: default package */
/* loaded from: classes.dex */
public final class cra implements maa {
    final /* synthetic */ CaptionsTileService a;
    private final /* synthetic */ int b;

    public cra(CaptionsTileService captionsTileService, int i) {
        this.b = i;
        this.a = captionsTileService;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        if (this.b != 0) {
            ((lpe) ((lpe) ((lpe) CaptionsTileService.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService$3", "onFailure", (char) 165, "CaptionsTileService.java")).s("QST::onClick(): resource manager init failed");
        } else {
            ((lpe) ((lpe) ((lpe) CaptionsTileService.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService$4", "onFailure", (char) 228, "CaptionsTileService.java")).s("QST::refreshTileState(): resource manager init failed");
        }
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        if (this.b != 0) {
            if (((Boolean) obj).booleanValue()) {
                CaptionsTileService captionsTileService = this.a;
                boolean e = captionsTileService.d.e();
                boolean z = !e;
                ((lpe) ((lpe) CaptionsTileService.a.c()).j("com/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService", "toggleState", 181, "CaptionsTileService.java")).v("QST::toggleState(): Setting captions enabled to %s", Boolean.valueOf(z));
                captionsTileService.d.g(z, "Quick setting tile clicked");
                captionsTileService.e();
                if (!e) {
                    captionsTileService.e.b(2);
                    return;
                } else {
                    captionsTileService.e.h(2);
                    return;
                }
            }
            ((lpe) ((lpe) CaptionsTileService.a.c()).j("com/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService$3", "onSuccess", 159, "CaptionsTileService.java")).s("QST::onClick(): model does not exist");
            this.a.d();
            return;
        }
        this.a.a(((Boolean) obj).booleanValue());
    }
}
