package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
/* compiled from: PG */
/* renamed from: hlk  reason: default package */
/* loaded from: classes.dex */
public final class hlk implements ServiceConnection {
    final /* synthetic */ hlo a;
    private final int b;

    public hlk(hlo hloVar, int i) {
        this.a = hloVar;
        this.b = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        hml hmlVar;
        int i;
        int i2;
        if (iBinder == null) {
            hlo hloVar = this.a;
            synchronized (hloVar.d) {
                i = hloVar.h;
            }
            if (i == 3) {
                hloVar.k = true;
                i2 = 5;
            } else {
                i2 = 4;
            }
            Handler handler = hloVar.c;
            handler.sendMessage(handler.obtainMessage(i2, hloVar.m.get(), 16));
            return;
        }
        synchronized (this.a.e) {
            hlo hloVar2 = this.a;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof hml)) {
                hmlVar = (hml) queryLocalInterface;
            } else {
                hmlVar = new hml(iBinder);
            }
            hloVar2.n = hmlVar;
        }
        this.a.v(0, null, this.b);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.a.e) {
            this.a.n = null;
        }
        hlo hloVar = this.a;
        int i = this.b;
        Handler handler = hloVar.c;
        handler.sendMessage(handler.obtainMessage(6, i, 1));
    }
}
