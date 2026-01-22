package t3;

import android.os.Parcel;
import android.os.Parcelable;
@Deprecated
/* loaded from: classes.dex */
public final class r extends c3.a {
    public static final Parcelable.Creator<r> CREATOR = new s();

    /* renamed from: e  reason: collision with root package name */
    public final int f15512e;

    /* renamed from: f  reason: collision with root package name */
    public final int f15513f;

    /* renamed from: g  reason: collision with root package name */
    public final long f15514g;

    /* renamed from: h  reason: collision with root package name */
    public final long f15515h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(int i10, int i11, long j10, long j11) {
        this.f15512e = i10;
        this.f15513f = i11;
        this.f15514g = j10;
        this.f15515h = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f15512e == rVar.f15512e && this.f15513f == rVar.f15513f && this.f15514g == rVar.f15514g && this.f15515h == rVar.f15515h) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return b3.q.b(Integer.valueOf(this.f15513f), Integer.valueOf(this.f15512e), Long.valueOf(this.f15515h), Long.valueOf(this.f15514g));
    }

    public final String toString() {
        int i10 = this.f15512e;
        int length = String.valueOf(i10).length();
        int i11 = this.f15513f;
        int length2 = String.valueOf(i11).length();
        long j10 = this.f15515h;
        int length3 = String.valueOf(j10).length();
        long j11 = this.f15514g;
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 18 + length3 + 17 + String.valueOf(j11).length());
        sb.append("NetworkLocationStatus: Wifi status: ");
        sb.append(i10);
        sb.append(" Cell status: ");
        sb.append(i11);
        sb.append(" elapsed time NS: ");
        sb.append(j10);
        sb.append(" system time ms: ");
        sb.append(j11);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f15512e;
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, i11);
        c3.c.i(parcel, 2, this.f15513f);
        c3.c.k(parcel, 3, this.f15514g);
        c3.c.k(parcel, 4, this.f15515h);
        c3.c.b(parcel, a10);
    }
}
