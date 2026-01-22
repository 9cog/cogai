package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import k3.a;
/* loaded from: classes.dex */
public final class m extends n3.a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public m(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int G1(k3.a aVar, String str, boolean z9) {
        Parcel j10 = j();
        n3.c.c(j10, aVar);
        j10.writeString(str);
        j10.writeInt(z9 ? 1 : 0);
        Parcel g10 = g(3, j10);
        int readInt = g10.readInt();
        g10.recycle();
        return readInt;
    }

    public final int H1(k3.a aVar, String str, boolean z9) {
        Parcel j10 = j();
        n3.c.c(j10, aVar);
        j10.writeString(str);
        j10.writeInt(z9 ? 1 : 0);
        Parcel g10 = g(5, j10);
        int readInt = g10.readInt();
        g10.recycle();
        return readInt;
    }

    public final k3.a I1(k3.a aVar, String str, int i10) {
        Parcel j10 = j();
        n3.c.c(j10, aVar);
        j10.writeString(str);
        j10.writeInt(i10);
        Parcel g10 = g(2, j10);
        k3.a j11 = a.AbstractBinderC0158a.j(g10.readStrongBinder());
        g10.recycle();
        return j11;
    }

    public final k3.a J1(k3.a aVar, String str, int i10, k3.a aVar2) {
        Parcel j10 = j();
        n3.c.c(j10, aVar);
        j10.writeString(str);
        j10.writeInt(i10);
        n3.c.c(j10, aVar2);
        Parcel g10 = g(8, j10);
        k3.a j11 = a.AbstractBinderC0158a.j(g10.readStrongBinder());
        g10.recycle();
        return j11;
    }

    public final k3.a K1(k3.a aVar, String str, int i10) {
        Parcel j10 = j();
        n3.c.c(j10, aVar);
        j10.writeString(str);
        j10.writeInt(i10);
        Parcel g10 = g(4, j10);
        k3.a j11 = a.AbstractBinderC0158a.j(g10.readStrongBinder());
        g10.recycle();
        return j11;
    }

    public final k3.a L1(k3.a aVar, String str, boolean z9, long j10) {
        Parcel j11 = j();
        n3.c.c(j11, aVar);
        j11.writeString(str);
        j11.writeInt(z9 ? 1 : 0);
        j11.writeLong(j10);
        Parcel g10 = g(7, j11);
        k3.a j12 = a.AbstractBinderC0158a.j(g10.readStrongBinder());
        g10.recycle();
        return j12;
    }

    public final int l() {
        Parcel g10 = g(6, j());
        int readInt = g10.readInt();
        g10.recycle();
        return readInt;
    }
}
