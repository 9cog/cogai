package defpackage;

import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: gms  reason: default package */
/* loaded from: classes.dex */
final class gms {
    private final hdy d;
    long a = 0;
    private List b = new ArrayList();
    private List c = new ArrayList();
    private boolean e = true;

    public gms(hdy hdyVar) {
        this.d = hdyVar;
    }

    public final void a(gmr gmrVar) {
        if (((git) this.d.f()).n) {
            if (!this.e) {
                return;
            }
            gmd gmdVar = (gmd) gmrVar;
            long length = this.a + gmdVar.a.length();
            this.a = length;
            long length2 = length + gmdVar.b.b.length();
            this.a = length2;
            if (length2 > 102400 || this.b.size() + this.c.size() > 1000) {
                ((lpe) ((lpe) gmv.a.g()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/RecognitionSessionWestworldMetricsLogger$MemoryCappedLoggingEvents", "canAdd", 204, "RecognitionSessionWestworldMetricsLogger.java")).K("Memory cap has been reached with textMemoryUsage=%d sodaLoggingEvents.size()=%d inputContextLoggingEvents.size()=%d", Long.valueOf(this.a), Integer.valueOf(this.b.size()), Integer.valueOf(this.c.size()));
                b(false);
                return;
            }
        }
        this.b.add(gmrVar);
    }

    public final void b(boolean z) {
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.a = 0L;
        this.e = z;
    }
}
