package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class i extends c3.a {
    public static final Parcelable.Creator<i> CREATOR = new j();

    /* renamed from: e  reason: collision with root package name */
    public int f13139e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f13140f;

    public i() {
    }

    public i(int i10, boolean z9) {
        this.f13139e = i10;
        this.f13140f = z9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            return this.f13139e == iVar.f13139e && b3.q.a(Boolean.valueOf(this.f13140f), Boolean.valueOf(iVar.f13140f));
        }
        return false;
    }

    public final int hashCode() {
        return b3.q.b(Integer.valueOf(this.f13139e), Boolean.valueOf(this.f13140f));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 2, this.f13139e);
        c3.c.c(parcel, 3, this.f13140f);
        c3.c.b(parcel, a10);
    }
}
