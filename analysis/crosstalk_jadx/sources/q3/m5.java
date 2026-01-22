package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class m5 extends c3.a {
    public static final Parcelable.Creator<m5> CREATOR = new l4();

    /* renamed from: e  reason: collision with root package name */
    public int f13297e;

    /* renamed from: f  reason: collision with root package name */
    public String[] f13298f;

    public m5() {
    }

    public m5(int i10, String[] strArr) {
        this.f13297e = i10;
        this.f13298f = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 2, this.f13297e);
        c3.c.o(parcel, 3, this.f13298f, false);
        c3.c.b(parcel, a10);
    }
}
