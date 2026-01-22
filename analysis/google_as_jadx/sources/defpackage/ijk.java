package defpackage;

import android.os.RemoteException;
/* compiled from: PG */
/* renamed from: ijk  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ijk implements ihn {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ ijk(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.ihn
    public final void a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    pac pacVar = (pac) obj;
                    hgz.at(this.a);
                    return;
                }
                Object obj2 = ((pac) obj).a;
                iws iwsVar = (iws) obj2;
                int beginBroadcast = iwsVar.b.beginBroadcast();
                Object obj3 = this.a;
                for (int i2 = 0; i2 < beginBroadcast; i2++) {
                    try {
                        ((iwd) ((iws) obj2).b.getBroadcastItem(i2)).b((String) obj3);
                    } catch (RemoteException e) {
                        ((lpe) ((lpe) ((lpe) ilj.e.g()).i(e)).j("com/google/android/libraries/micore/superpacks/service/SuperpacksService", "notifyServiceListeners", (char) 156, "SuperpacksService.java")).s("Listener is unavailable");
                    }
                }
                iwsVar.b.finishBroadcast();
                return;
            }
            ((iki) obj).d((String) this.a);
            return;
        }
        ((iki) obj).o((String) this.a);
    }
}
