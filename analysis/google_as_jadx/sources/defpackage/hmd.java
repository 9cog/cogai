package defpackage;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hmd  reason: default package */
/* loaded from: classes.dex */
public final class hmd implements Handler.Callback {
    final /* synthetic */ hmb a;

    public hmd(hmb hmbVar) {
        this.a = hmbVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                return false;
            }
            synchronized (this.a.c) {
                hma hmaVar = (hma) message.obj;
                hmc hmcVar = (hmc) this.a.c.get(hmaVar);
                if (hmcVar != null && hmcVar.b == 3) {
                    String valueOf = String.valueOf(hmaVar);
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback " + valueOf, new Exception());
                    ComponentName componentName = hmcVar.f;
                    if (componentName == null) {
                        componentName = null;
                    }
                    if (componentName == null) {
                        componentName = new ComponentName(hmaVar.c, "unknown");
                    }
                    hmcVar.onServiceDisconnected(componentName);
                }
            }
            return true;
        }
        synchronized (this.a.c) {
            hma hmaVar2 = (hma) message.obj;
            hmc hmcVar2 = (hmc) this.a.c.get(hmaVar2);
            if (hmcVar2 != null && hmcVar2.b()) {
                if (hmcVar2.c) {
                    hmcVar2.g.e.removeMessages(1, hmcVar2.e);
                    hmz.a(hmcVar2.g.d, hmcVar2);
                    hmcVar2.c = false;
                    hmcVar2.b = 2;
                }
                this.a.c.remove(hmaVar2);
            }
        }
        return true;
    }
}
