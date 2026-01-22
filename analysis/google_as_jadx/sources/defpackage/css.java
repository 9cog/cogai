package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
/* compiled from: PG */
/* renamed from: css  reason: default package */
/* loaded from: classes.dex */
final class css implements ServiceConnection {
    final /* synthetic */ mbc a;
    final /* synthetic */ csz b;

    public css(csz cszVar, mbc mbcVar) {
        this.a = mbcVar;
        this.b = cszVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        iwa ivyVar;
        ((lpe) ((lpe) csz.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl$4", "onServiceConnected", 562, "CaptionsResourceManagerImpl.java")).s("onServiceConnected(): Connected to Superpacks Service");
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
        this.a.d(new csx((ServiceConnection) this, ivyVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ((lpe) ((lpe) csz.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl$4", "onServiceDisconnected", 571, "CaptionsResourceManagerImpl.java")).s("onServiceConnected(): Disconnected from Superpacks Service");
        this.b.f.d();
    }
}
