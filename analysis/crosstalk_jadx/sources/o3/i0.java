package o3;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.location.LocationRequest;
import java.util.Iterator;
import java.util.List;
@Deprecated
/* loaded from: classes.dex */
public final class i0 extends c3.a {
    public static final Parcelable.Creator<i0> CREATOR = new j0();

    /* renamed from: e  reason: collision with root package name */
    LocationRequest f12297e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i0(LocationRequest locationRequest, List list, boolean z9, boolean z10, boolean z11, boolean z12, String str, long j10) {
        WorkSource workSource;
        LocationRequest.a aVar = new LocationRequest.a(locationRequest);
        if (list != null) {
            if (list.isEmpty()) {
                workSource = null;
            } else {
                workSource = new WorkSource();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    b3.d dVar = (b3.d) it.next();
                    h3.h.a(workSource, dVar.f5569e, dVar.f5570f);
                }
            }
            aVar.n(workSource);
        }
        if (z9) {
            aVar.c(1);
        }
        if (z10) {
            aVar.l(2);
        }
        if (z11) {
            aVar.m(true);
        }
        if (z12) {
            aVar.k(true);
        }
        if (j10 != Long.MAX_VALUE) {
            aVar.e(j10);
        }
        this.f12297e = aVar.a();
    }

    @Deprecated
    public static i0 b(String str, LocationRequest locationRequest) {
        return new i0(locationRequest, null, false, false, false, false, null, Long.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i0) {
            return b3.q.a(this.f12297e, ((i0) obj).f12297e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12297e.hashCode();
    }

    public final String toString() {
        return this.f12297e.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.m(parcel, 1, this.f12297e, i10, false);
        c3.c.b(parcel, a10);
    }
}
