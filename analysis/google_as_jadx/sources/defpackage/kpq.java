package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kpq  reason: default package */
/* loaded from: classes.dex */
public final class kpq implements ServiceConnection {
    final /* synthetic */ kps a;

    public kpq(kps kpsVar) {
        this.a = kpsVar;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        this.a.a(new kpr(7));
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        this.a.a(new kpr(6));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i;
        kpd kpdVar;
        if (iBinder == null) {
            kps.c.t("Binder is null when onServiceConnected was called!");
            i = 5;
        } else {
            i = 4;
        }
        kps kpsVar = this.a;
        if (iBinder == null) {
            kpdVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.setupcompat.ISetupCompatService");
            if (queryLocalInterface instanceof kpd) {
                kpdVar = (kpd) queryLocalInterface;
            } else {
                kpdVar = new kpd(iBinder);
            }
        }
        kpsVar.a(new kpr(i, kpdVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a.a(new kpr(5));
    }
}
