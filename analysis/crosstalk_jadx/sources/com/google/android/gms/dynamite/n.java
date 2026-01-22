package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import k3.a;
/* loaded from: classes.dex */
public final class n extends n3.a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final k3.a G1(k3.a aVar, String str, int i10, k3.a aVar2) {
        Parcel j10 = j();
        n3.c.c(j10, aVar);
        j10.writeString(str);
        j10.writeInt(i10);
        n3.c.c(j10, aVar2);
        Parcel g10 = g(3, j10);
        k3.a j11 = a.AbstractBinderC0158a.j(g10.readStrongBinder());
        g10.recycle();
        return j11;
    }

    public final k3.a l(k3.a aVar, String str, int i10, k3.a aVar2) {
        Parcel j10 = j();
        n3.c.c(j10, aVar);
        j10.writeString(str);
        j10.writeInt(i10);
        n3.c.c(j10, aVar2);
        Parcel g10 = g(2, j10);
        k3.a j11 = a.AbstractBinderC0158a.j(g10.readStrongBinder());
        g10.recycle();
        return j11;
    }
}
