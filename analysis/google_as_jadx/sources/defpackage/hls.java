package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hls  reason: default package */
/* loaded from: classes.dex */
public final class hls extends hmw {
    public static final Parcelable.Creator CREATOR = new hlt();
    Bundle a;
    hiv[] b;
    int c;
    hlu d;

    public hls() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int c = hnd.c(parcel);
        hnd.j(parcel, 1, this.a);
        hnd.q(parcel, 2, this.b, i);
        hnd.h(parcel, 3, this.c);
        hnd.o(parcel, 4, this.d, i);
        hnd.e(parcel, c);
    }

    public hls(Bundle bundle, hiv[] hivVarArr, int i, hlu hluVar) {
        this.a = bundle;
        this.b = hivVarArr;
        this.c = i;
        this.d = hluVar;
    }
}
