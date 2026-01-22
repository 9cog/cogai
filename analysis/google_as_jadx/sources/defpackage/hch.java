package defpackage;

import android.service.contentcapture.DataShareReadAdapter;
import android.view.contentcapture.DataRemovalRequest;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: hch  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hch implements Runnable {
    public final /* synthetic */ hcj a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ hch(hcj hcjVar, Object obj, int i) {
        this.c = i;
        this.a = hcjVar;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r7v13, types: [android.service.contentcapture.DataShareReadAdapter, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Optional empty;
        if (this.c != 0) {
            hcj hcjVar = this.a;
            lnq it = ((lmy) hcjVar.b).iterator();
            while (true) {
                obj = this.b;
                if (it.hasNext()) {
                    brl brlVar = (brl) it.next();
                    if (brlVar.b((hcf) obj)) {
                        empty = Optional.of(new hci(brlVar));
                        break;
                    }
                } else {
                    empty = Optional.empty();
                    break;
                }
            }
            if (empty.isPresent()) {
                hcf hcfVar = (hcf) obj;
                ((lpe) hcj.a.l().j("com/google/android/apps/miphone/aiai/visualcortex/datashare/DataShareRouter", "handleDataShareRequest", 39, "DataShareRouter.java")).G("Accepted DataShareRequest from %s with LocusId %s", hcfVar.b(), hcfVar.a());
                hcfVar.a.onAccept(hcjVar.c, (DataShareReadAdapter) empty.get());
                return;
            }
            hcf hcfVar2 = (hcf) obj;
            ((lpe) ((lpe) hcj.a.h()).j("com/google/android/apps/miphone/aiai/visualcortex/datashare/DataShareRouter", "handleDataShareRequest", 44, "DataShareRouter.java")).G("Rejected DataShareRequest from %s with LocusId %s", hcfVar2.b(), hcfVar2.a());
            hcfVar2.a.onReject();
            return;
        }
        DataRemovalRequest dataRemovalRequest = (DataRemovalRequest) this.b;
        ((lpe) hcj.a.l().j("com/google/android/apps/miphone/aiai/visualcortex/datashare/DataShareRouter", "handleDataRemovalRequest", 66, "DataShareRouter.java")).G("Accepted DataRemovalRequest from %s with LocusIds %s", dataRemovalRequest.getPackageName(), dataRemovalRequest.getLocusIdRequests());
        lnq it2 = ((lmy) this.a.b).iterator();
        while (it2.hasNext()) {
            ((brl) it2.next()).a(dataRemovalRequest);
        }
    }
}
