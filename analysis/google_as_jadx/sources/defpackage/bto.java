package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: bto  reason: default package */
/* loaded from: classes.dex */
public final class bto implements ServiceConnection {
    final /* synthetic */ btr a;

    public bto(btr btrVar) {
        this.a = btrVar;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        this.a.d();
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        this.a.d();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        btr btrVar = this.a;
        Object a = btrVar.c.a(iBinder);
        hgz.at(a);
        btrVar.f = 3;
        btrVar.d = a;
        btrVar.e = btrVar.a();
        btrVar.c(btrVar.d);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        btr btrVar = this.a;
        if (btrVar.d == null) {
            return;
        }
        btrVar.d();
    }
}
