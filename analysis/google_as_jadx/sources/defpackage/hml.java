package defpackage;

import android.os.IBinder;
import android.os.IInterface;
/* compiled from: PG */
/* renamed from: hml  reason: default package */
/* loaded from: classes.dex */
final class hml implements IInterface {
    public final IBinder a;

    public hml(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
