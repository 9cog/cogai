package v3;

import android.os.Parcel;
import android.os.Parcelable;
import b3.l0;
/* loaded from: classes.dex */
public final class j extends c3.a {
    public static final Parcelable.Creator<j> CREATOR = new k();

    /* renamed from: e  reason: collision with root package name */
    final int f15746e;

    /* renamed from: f  reason: collision with root package name */
    final l0 f15747f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(int i10, l0 l0Var) {
        this.f15746e = i10;
        this.f15747f = l0Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f15746e);
        c3.c.m(parcel, 2, this.f15747f, i10, false);
        c3.c.b(parcel, a10);
    }
}
