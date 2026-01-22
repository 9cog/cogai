package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cyb  reason: default package */
/* loaded from: classes.dex */
public final class cyb implements ServiceConnection {
    final /* synthetic */ cyc a;
    private cxi b;

    public cyb(cyc cycVar) {
        this.a = cycVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        cxi cxgVar;
        ((lpe) ((lpe) cyc.a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl$SessionServiceConnection", "onServiceConnected", 192, "SessionServiceBindingImpl.java")).s("SessionServiceBinding::onServiceConnected(): Connected to service");
        if (iBinder == null) {
            cxgVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.miphone.aiai.captions.sessionservice.ISessionService");
            if (queryLocalInterface instanceof cxi) {
                cxgVar = (cxi) queryLocalInterface;
            } else {
                cxgVar = new cxg(iBinder);
            }
        }
        this.b = cxgVar;
        if (cxgVar != null) {
            this.a.d.d(cxgVar);
            return;
        }
        cyc cycVar = this.a;
        cycVar.d.n(new cxp("onServiceConnected(): Unable to connect to the service!"));
        this.a.h = false;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z;
        if (this.b == null && this.a.d.isDone()) {
            ((lpe) ((lpe) cyc.a.e()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl$SessionServiceConnection", "onServiceDisconnected", 212, "SessionServiceBindingImpl.java")).s("SessionServiceBinding::onServiceDisconnected(): Redundant callback - skipping.");
            return;
        }
        lpe lpeVar = (lpe) ((lpe) cyc.a.h()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl$SessionServiceConnection", "onServiceDisconnected", 217, "SessionServiceBindingImpl.java");
        if (this.b != null) {
            z = true;
        } else {
            z = false;
        }
        lpeVar.v("SessionServiceBinding::onServiceDisconnected(): Disconnected from the service. Connection active: '%s'", Boolean.valueOf(z));
        this.a.b();
        ((ddi) this.a.i.a).b();
    }
}
