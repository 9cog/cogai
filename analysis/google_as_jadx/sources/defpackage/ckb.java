package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.apps.miphone.aiai.captions.downloadservice.CaptionsDownloadService;
/* compiled from: PG */
/* renamed from: ckb  reason: default package */
/* loaded from: classes.dex */
final class ckb implements maa {
    final /* synthetic */ ckr a;

    public ckb(ckr ckrVar) {
        this.a = ckrVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        try {
            ckr ckrVar = this.a;
            ckrVar.z(2, ckrVar.a());
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) CaptionsDownloadService.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$2$1", "onFailure", (char) 279, "CaptionsDownloadService.java")).s("Failed to trigger onDownloadSizeResult failure callback");
        }
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Long l = (Long) obj;
        try {
            ckr ckrVar = this.a;
            long longValue = l.longValue();
            Parcel a = ckrVar.a();
            a.writeLong(longValue);
            ckrVar.z(1, a);
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) CaptionsDownloadService.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$2$1", "onSuccess", (char) 269, "CaptionsDownloadService.java")).s("Failed to trigger onDownloadSizeResult success callback");
        }
    }
}
