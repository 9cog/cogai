package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
/* compiled from: PG */
/* renamed from: emi  reason: default package */
/* loaded from: classes.dex */
final class emi implements ServiceConnection {
    final /* synthetic */ emj a;

    public emi(emj emjVar) {
        this.a = emjVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        elk eliVar;
        if (iBinder == null) {
            eliVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.miphone.aiai.common.settings.service.IClearDataService");
            if (queryLocalInterface instanceof elk) {
                eliVar = (elk) queryLocalInterface;
            } else {
                eliVar = new eli(iBinder);
            }
        }
        emj emjVar = this.a;
        emjVar.g = eliVar;
        emp empVar = emjVar.i;
        if (empVar != null) {
            empVar.b(true);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        emp empVar = this.a.i;
        if (empVar != null) {
            empVar.b(false);
        }
        this.a.g = null;
    }
}
