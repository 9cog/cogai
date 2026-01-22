package defpackage;

import android.os.RemoteException;
import java.util.Set;
/* compiled from: PG */
/* renamed from: csr  reason: default package */
/* loaded from: classes.dex */
final class csr implements maa {
    final /* synthetic */ Object a;
    final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public csr(csz cszVar, int i) {
        this.c = i;
        this.b = "LIVE_CAPTION";
        this.a = cszVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        if (this.c != 0) {
            ((lpe) ((lpe) ((lpe) csz.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl$1", "onFailure", (char) 351, "CaptionsResourceManagerImpl.java")).s("closeResources(): Exception getting SuperpacksService");
            return;
        }
        ((csz) this.b).i.remove(this.a);
        ((lpe) ((lpe) ((lpe) csz.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl$3", "onFailure", (char) 467, "CaptionsResourceManagerImpl.java")).s("removeListener(): Exception trying to remove listener");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [iwa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.content.ServiceConnection, java.lang.Object] */
    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        if (this.c != 0) {
            csx csxVar = (csx) obj;
            try {
                ?? r0 = csxVar.b;
                Set<String> set = (Set) ((csz) this.a).h.get(this.b);
                if (set != null) {
                    for (String str : set) {
                        r0.i(str, (String) this.b);
                    }
                }
                ((csz) this.a).h.remove(this.b);
                ((lpe) ((lpe) csz.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl$1", "onSuccess", 338, "CaptionsResourceManagerImpl.java")).v("closeResources(): Successfully closed captions superpacks for client: %s", this.b);
                try {
                    ((csz) this.a).b.unbindService(csxVar.a);
                    ((lpe) ((lpe) csz.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "unbindService", 361, "CaptionsResourceManagerImpl.java")).s("unbindService(): Successfully disconnected from service");
                    return;
                } catch (IllegalArgumentException e) {
                    ((lpe) ((lpe) ((lpe) csz.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "unbindService", (char) 364, "CaptionsResourceManagerImpl.java")).s("unbindService(): failed to unbind service, it is already unbound.");
                    return;
                }
            } catch (RemoteException e2) {
                ((lpe) ((lpe) ((lpe) csz.a.g()).i(e2)).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl$1", "onSuccess", (char) 344, "CaptionsResourceManagerImpl.java")).s("closeResources(): Remote exception closing captions superpacks");
                return;
            }
        }
        Void r8 = (Void) obj;
        ((csz) this.b).i.remove(this.a);
        ((lpe) ((lpe) csz.a.e()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl$3", "onSuccess", 459, "CaptionsResourceManagerImpl.java")).s("removeListener(): Successfully removed listener");
    }

    public csr(csz cszVar, crj crjVar, int i) {
        this.c = i;
        this.a = crjVar;
        this.b = cszVar;
    }
}
