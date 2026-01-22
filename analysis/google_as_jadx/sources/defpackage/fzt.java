package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
/* compiled from: PG */
/* renamed from: fzt  reason: default package */
/* loaded from: classes.dex */
public final class fzt implements ServiceConnection {
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        fzu.a.l().v("%s connected to PecanService.", fzu.b);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        fzu.a.l().v("%s disconnected from PecanService.", fzu.b);
    }
}
