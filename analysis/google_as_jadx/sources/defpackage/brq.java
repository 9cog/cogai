package defpackage;

import android.service.contentcapture.ActivityEvent;
import android.view.contentcapture.ContentCaptureSessionId;
import android.view.contentcapture.DataRemovalRequest;
import com.google.android.apps.miphone.aiai.app.AiAiContentCaptureService;
import java.io.PrintWriter;
/* compiled from: PG */
/* renamed from: brq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class brq implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ brq(AiAiContentCaptureService aiAiContentCaptureService, PrintWriter printWriter, int i) {
        this.c = i;
        this.a = aiAiContentCaptureService;
        this.b = printWriter;
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v21, types: [opc, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        Object obj = this.a;
                        ((lpe) AiAiContentCaptureService.a.l().j("com/google/android/apps/miphone/aiai/app/AiAiContentCaptureService", "onDestroyContentCaptureSession", 190, "AiAiContentCaptureService.java")).v("Destroyed AiAiContentCaptureService session %s.", obj);
                        ((boy) ((AiAiContentCaptureService) this.b).b.a()).e((ContentCaptureSessionId) obj);
                        return;
                    }
                    icq icqVar = (icq) ((AiAiContentCaptureService) this.b).d.a();
                    Object obj2 = this.a;
                    ogo.e(obj2, "request");
                    if (!((jas) ((ftc) icqVar.b).a.c()).c) {
                        for (iza izaVar : icqVar.a) {
                            izaVar.a((DataRemovalRequest) obj2);
                        }
                        return;
                    }
                    return;
                }
                Object obj3 = this.a;
                ((lpe) AiAiContentCaptureService.a.m().j("com/google/android/apps/miphone/aiai/app/AiAiContentCaptureService", "onActivityEvent", 157, "AiAiContentCaptureService.java")).v("Activity Event AiAiContentCaptureService  %s.", obj3);
                AiAiContentCaptureService aiAiContentCaptureService = (AiAiContentCaptureService) this.b;
                ((boy) aiAiContentCaptureService.b.a()).a((ActivityEvent) obj3);
                final hcj hcjVar = (hcj) aiAiContentCaptureService.c.a();
                hcjVar.c.execute(new Runnable() { // from class: hcg
                    @Override // java.lang.Runnable
                    public final void run() {
                        lnq it = ((lmy) hcj.this.b).iterator();
                        while (it.hasNext()) {
                            ((brl) it.next()).c();
                        }
                    }
                });
                return;
            }
            ((lpe) AiAiContentCaptureService.a.m().j("com/google/android/apps/miphone/aiai/app/AiAiContentCaptureService", "onDataRemovalRequest", 222, "AiAiContentCaptureService.java")).s("-- user data removal request");
            AiAiContentCaptureService aiAiContentCaptureService2 = (AiAiContentCaptureService) this.b;
            Object obj4 = this.a;
            ((boy) aiAiContentCaptureService2.b.a()).d((DataRemovalRequest) obj4);
            hcj hcjVar2 = (hcj) aiAiContentCaptureService2.c.a();
            hcjVar2.c.execute(new hch(hcjVar2, obj4, 0));
            dph dphVar = (dph) aiAiContentCaptureService2.e.a();
            dph.a(new brq(aiAiContentCaptureService2, obj4, 3));
            return;
        }
        ((boy) ((AiAiContentCaptureService) this.a).b.a()).g((PrintWriter) this.b);
    }

    public /* synthetic */ brq(AiAiContentCaptureService aiAiContentCaptureService, Object obj, int i) {
        this.c = i;
        this.b = aiAiContentCaptureService;
        this.a = obj;
    }
}
