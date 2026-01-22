package y2;

import android.os.Parcel;
import android.os.Parcelable;
import b3.q;
/* loaded from: classes.dex */
public class c extends c3.a {
    public static final Parcelable.Creator<c> CREATOR = new m();

    /* renamed from: e  reason: collision with root package name */
    private final String f16443e;
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    private final int f16444f;

    /* renamed from: g  reason: collision with root package name */
    private final long f16445g;

    public c(String str, int i10, long j10) {
        this.f16443e = str;
        this.f16444f = i10;
        this.f16445g = j10;
    }

    public c(String str, long j10) {
        this.f16443e = str;
        this.f16445g = j10;
        this.f16444f = -1;
    }

    public String b() {
        return this.f16443e;
    }

    public long c() {
        long j10 = this.f16445g;
        return j10 == -1 ? this.f16444f : j10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (((b() != null && b().equals(cVar.b())) || (b() == null && cVar.b() == null)) && c() == cVar.c()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return b3.q.b(b(), Long.valueOf(c()));
    }

    public final String toString() {
        q.a c10 = b3.q.c(this);
        c10.a("name", b());
        c10.a("version", Long.valueOf(c()));
        return c10.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 1, b(), false);
        c3.c.i(parcel, 2, this.f16444f);
        c3.c.k(parcel, 3, c());
        c3.c.b(parcel, a10);
    }
}
