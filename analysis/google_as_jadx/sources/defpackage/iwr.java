package defpackage;

import android.os.RemoteException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: iwr  reason: default package */
/* loaded from: classes.dex */
public final class iwr implements maa {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public iwr(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [iwg, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, ivx] */
    /* JADX WARN: Type inference failed for: r7v6, types: [ivu, java.lang.Object] */
    @Override // defpackage.maa
    public final void a(Throwable th) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                try {
                    this.a.b(hgz.ax(th.getMessage()));
                    return;
                } catch (RemoteException unused) {
                    ((lpe) ((lpe) ((lpe) ilj.e.g()).i(th)).j("com/google/android/libraries/micore/superpacks/service/SuperpacksService$4", "onFailure", (char) 260, "SuperpacksService.java")).s("Failed to invoke the failure callback");
                    return;
                }
            }
            try {
                this.a.e(hgz.ax(th.getMessage()));
                return;
            } catch (RemoteException unused2) {
                ((lpe) ((lpe) ((lpe) ilj.e.g()).i(th)).j("com/google/android/libraries/micore/superpacks/service/SuperpacksService$2", "onFailure", (char) 201, "SuperpacksService.java")).s("Failed to invoke the failure callback");
                return;
            }
        }
        try {
            this.a.e(hgz.ax(th.getMessage()));
        } catch (RemoteException unused3) {
            ((lpe) ((lpe) ((lpe) ilj.e.g()).i(th)).j("com/google/android/libraries/micore/superpacks/service/SuperpacksService$3", "onFailure", (char) 233, "SuperpacksService.java")).s("Failed to invoke the failure callback");
        }
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [iwg, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [ivu, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object, ivx] */
    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                Void r8 = (Void) obj;
                try {
                    this.a.c();
                    return;
                } catch (RemoteException e) {
                    ((lpe) ((lpe) ((lpe) ilj.e.g()).i(e)).j("com/google/android/libraries/micore/superpacks/service/SuperpacksService$4", "onSuccess", (char) 250, "SuperpacksService.java")).s("Failed to invoke the success callback");
                    return;
                }
            }
            try {
                this.a.f((ijj) obj);
                return;
            } catch (RemoteException e2) {
                ((lpe) ((lpe) ((lpe) ilj.e.g()).i(e2)).j("com/google/android/libraries/micore/superpacks/service/SuperpacksService$2", "onSuccess", (char) 191, "SuperpacksService.java")).s("Failed to invoke the success callback");
                return;
            }
        }
        try {
            this.a.f((ikn) obj);
        } catch (RemoteException e3) {
            ((lpe) ((lpe) ((lpe) ilj.e.g()).i(e3)).j("com/google/android/libraries/micore/superpacks/service/SuperpacksService$3", "onSuccess", (char) 223, "SuperpacksService.java")).s("Failed to invoke the success callback");
        }
    }
}
