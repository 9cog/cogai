package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
/* compiled from: PG */
/* renamed from: iwt  reason: default package */
/* loaded from: classes.dex */
final class iwt implements ServiceConnection {
    final /* synthetic */ iwu a;

    public iwt(iwu iwuVar) {
        this.a = iwuVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        iwa ivyVar;
        ((lpe) ilj.e.l().j("com/google/android/libraries/micore/superpacks/service/SuperpacksServiceClient$1", "onServiceConnected", 44, "SuperpacksServiceClient.java")).s("Connected to Superpacks Service");
        synchronized (this.a) {
            mbc mbcVar = this.a.a;
            if (mbcVar != null) {
                if (iBinder == null) {
                    ivyVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.libraries.micore.superpacks.service.ISuperpacksService");
                    if (queryLocalInterface instanceof iwa) {
                        ivyVar = (iwa) queryLocalInterface;
                    } else {
                        ivyVar = new ivy(iBinder);
                    }
                }
                mbcVar.d(ivyVar);
            } else {
                ((lpe) ((lpe) ilj.e.h()).j("com/google/android/libraries/micore/superpacks/service/SuperpacksServiceClient$1", "onServiceConnected", 52, "SuperpacksServiceClient.java")).s("Superpacks service is connected, but there is no future to return the service handle");
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ((lpe) ilj.e.l().j("com/google/android/libraries/micore/superpacks/service/SuperpacksServiceClient$1", "onServiceDisconnected", 61, "SuperpacksServiceClient.java")).s("Disconnected from Superpacks Service");
        synchronized (this.a) {
            this.a.a = null;
        }
    }
}
