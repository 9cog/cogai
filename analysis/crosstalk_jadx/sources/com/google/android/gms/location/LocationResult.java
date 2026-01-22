package com.google.android.gms.location;

import android.location.Location;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import b3.q;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public final class LocationResult extends c3.a implements ReflectedParcelable {

    /* renamed from: e  reason: collision with root package name */
    private final List f7021e;

    /* renamed from: f  reason: collision with root package name */
    static final List f7020f = Collections.emptyList();
    public static final Parcelable.Creator<LocationResult> CREATOR = new c();

    /* JADX INFO: Access modifiers changed from: package-private */
    public LocationResult(List list) {
        this.f7021e = list;
    }

    public Location b() {
        int size = this.f7021e.size();
        if (size == 0) {
            return null;
        }
        return (Location) this.f7021e.get(size - 1);
    }

    public List<Location> c() {
        return this.f7021e;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (obj instanceof LocationResult) {
            LocationResult locationResult = (LocationResult) obj;
            if (Build.VERSION.SDK_INT >= 31) {
                return this.f7021e.equals(locationResult.f7021e);
            }
            if (this.f7021e.size() != locationResult.f7021e.size()) {
                return false;
            }
            Iterator it = locationResult.f7021e.iterator();
            for (Location location : this.f7021e) {
                Location location2 = (Location) it.next();
                if (Double.compare(location.getLatitude(), location2.getLatitude()) != 0 || Double.compare(location.getLongitude(), location2.getLongitude()) != 0 || location.getTime() != location2.getTime() || location.getElapsedRealtimeNanos() != location2.getElapsedRealtimeNanos() || !q.a(location.getProvider(), location2.getProvider())) {
                    return false;
                }
                while (r0.hasNext()) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return q.b(this.f7021e);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LocationResult");
        int i10 = t3.q.f15511d;
        List<Location> list = this.f7021e;
        sb.ensureCapacity(list.size() * 100);
        sb.append("[");
        boolean z9 = false;
        for (Location location : list) {
            t3.q.a(location, sb);
            sb.append(", ");
            z9 = true;
        }
        if (z9) {
            sb.setLength(sb.length() - 2);
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.r(parcel, 1, c(), false);
        c3.c.b(parcel, a10);
    }
}
