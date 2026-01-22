package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import java.util.concurrent.CancellationException;
/* compiled from: PG */
/* renamed from: efp  reason: default package */
/* loaded from: classes.dex */
final class efp implements ServiceConnection {
    final /* synthetic */ efs a;

    public efp(efs efsVar) {
        this.a = efsVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object obj;
        try {
            if (iBinder != null) {
                Object a = this.a.b.a(iBinder);
                efs efsVar = this.a;
                IInterface iInterface = (IInterface) a;
                efsVar.g.c(iInterface);
                ojc ojcVar = efsVar.e;
                do {
                    obj = ojcVar.a;
                    ojt ojtVar = (ojt) obj;
                    if (ojtVar != null) {
                        ojtVar.O(iInterface);
                    }
                } while (!ojcVar.d(obj, null));
                return;
            }
            ojt ojtVar2 = (ojt) this.a.e.a;
            if (ojtVar2 != null) {
                ojtVar2.c(new NullPointerException("Binder interface was null"));
            }
        } catch (Throwable th) {
            ojt ojtVar3 = (ojt) this.a.e.a;
            if (ojtVar3 != null) {
                ojtVar3.c(th);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Object obj;
        this.a.g.c(null);
        this.a.f.a = 0;
        ojc ojcVar = this.a.e;
        do {
            obj = ojcVar.a;
            ojt ojtVar = (ojt) obj;
            if (ojtVar != null && ojtVar.t()) {
                ojtVar.s(new CancellationException("Service was disconnected"));
            }
        } while (!ojcVar.d(obj, null));
    }
}
