package e3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public class b extends c3.a {
    public static final Parcelable.Creator<b> CREATOR = new i();

    /* renamed from: e  reason: collision with root package name */
    private final boolean f8359e;

    /* renamed from: f  reason: collision with root package name */
    private final int f8360f;

    public b(boolean z9, int i10) {
        this.f8359e = z9;
        this.f8360f = i10;
    }

    public boolean b() {
        return this.f8359e;
    }

    public int c() {
        return this.f8360f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.c(parcel, 1, b());
        c3.c.i(parcel, 2, c());
        c3.c.b(parcel, a10);
    }
}
