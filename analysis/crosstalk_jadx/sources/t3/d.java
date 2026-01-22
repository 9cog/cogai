package t3;

import android.os.Parcel;
import android.os.Parcelable;
import o3.f0;
import o3.m0;
/* loaded from: classes.dex */
public final class d extends c3.a {
    public static final Parcelable.Creator<d> CREATOR = new m();

    /* renamed from: e  reason: collision with root package name */
    private final long f15482e;

    /* renamed from: f  reason: collision with root package name */
    private final int f15483f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f15484g;

    /* renamed from: h  reason: collision with root package name */
    private final f0 f15485h;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private long f15486a = Long.MAX_VALUE;

        /* renamed from: b  reason: collision with root package name */
        private int f15487b = 0;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f15488c = false;

        /* renamed from: d  reason: collision with root package name */
        private final f0 f15489d = null;

        public d a() {
            return new d(this.f15486a, this.f15487b, this.f15488c, this.f15489d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(long j10, int i10, boolean z9, f0 f0Var) {
        this.f15482e = j10;
        this.f15483f = i10;
        this.f15484g = z9;
        this.f15485h = f0Var;
    }

    public int b() {
        return this.f15483f;
    }

    public long c() {
        return this.f15482e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            return this.f15482e == dVar.f15482e && this.f15483f == dVar.f15483f && this.f15484g == dVar.f15484g && b3.q.a(this.f15485h, dVar.f15485h);
        }
        return false;
    }

    public int hashCode() {
        return b3.q.b(Long.valueOf(this.f15482e), Integer.valueOf(this.f15483f), Boolean.valueOf(this.f15484g));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("LastLocationRequest[");
        if (this.f15482e != Long.MAX_VALUE) {
            sb.append("maxAge=");
            m0.c(this.f15482e, sb);
        }
        if (this.f15483f != 0) {
            sb.append(", ");
            sb.append(w.b(this.f15483f));
        }
        if (this.f15484g) {
            sb.append(", bypass");
        }
        if (this.f15485h != null) {
            sb.append(", impersonation=");
            sb.append(this.f15485h);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.k(parcel, 1, c());
        c3.c.i(parcel, 2, b());
        c3.c.c(parcel, 3, this.f15484g);
        c3.c.m(parcel, 5, this.f15485h, i10, false);
        c3.c.b(parcel, a10);
    }
}
