package defpackage;

import android.service.contentcapture.ActivityEvent;
import android.view.contentcapture.ContentCaptureSessionId;
/* compiled from: PG */
/* renamed from: hbn  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hbn implements Runnable {
    public final /* synthetic */ hbv a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ hbn(hbv hbvVar, Object obj, long j, int i) {
        this.d = i;
        this.a = hbvVar;
        this.c = obj;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bqw bqwVar;
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                htg a = bqy.a(((ContentCaptureSessionId) this.c).toString());
                a.d(this.b);
                bqv a2 = bqx.a();
                a2.c(bqw.ACTIVITY_TRANSITION);
                a2.b(-1L);
                a.e(lgq.m(a2.a()));
                ((hcl) this.a.b.a()).c(a.c());
                return;
            }
            ActivityEvent activityEvent = (ActivityEvent) this.c;
            int eventType = activityEvent.getEventType();
            if (eventType != 1) {
                if (eventType != 2) {
                    if (eventType != 23) {
                        if (eventType != 24) {
                            if (eventType != 10000) {
                                ((lpe) ((lpe) hbv.a.h()).j("com/google/android/apps/miphone/aiai/visualcortex/connector/PipelineConnectorImpl", "activityTypeToEventType", 458, "PipelineConnectorImpl.java")).t("Unexpected activity event type: %d", eventType);
                                bqwVar = bqw.EMPTY;
                            } else {
                                bqwVar = bqw.ACTIVITY_STARTED;
                            }
                        } else {
                            bqwVar = bqw.ACTIVITY_DESTROYED;
                        }
                    } else {
                        bqwVar = bqw.ACTIVITY_STOPPED;
                    }
                } else {
                    bqwVar = bqw.ACTIVITY_PAUSED;
                }
            } else {
                bqwVar = bqw.ACTIVITY_RESUMED;
            }
            if (bqwVar == bqw.EMPTY) {
                return;
            }
            long j = this.b;
            hbv hbvVar = this.a;
            htg a3 = bqy.a("<ACTIVITY_EVENT>");
            a3.d(j);
            bqv a4 = bqx.a();
            a4.c(bqwVar);
            a4.b(-1L);
            a3.e(lgq.m(a4.a()));
            a3.a = bqu.a(activityEvent.getComponentName(), 0);
            ((hcl) hbvVar.b.a()).c(a3.c());
            return;
        }
        htg a5 = bqy.a(((ContentCaptureSessionId) this.c).toString());
        a5.d(this.b);
        bqv a6 = bqx.a();
        a6.c(bqw.SESSION_DESTROYED);
        a6.b(-1L);
        a5.e(lgq.m(a6.a()));
        ((hcl) this.a.b.a()).c(a5.c());
    }
}
