package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: hiv  reason: default package */
/* loaded from: classes.dex */
public final class hiv extends hmw {
    public static final Parcelable.Creator CREATOR = new hiw();
    public final String a;
    @Deprecated
    public final int b;
    private final long c;

    public hiv(String str, int i, long j) {
        this.a = str;
        this.b = i;
        this.c = j;
    }

    public final long a() {
        long j = this.c;
        if (j == -1) {
            return this.b;
        }
        return j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hiv) {
            hiv hivVar = (hiv) obj;
            String str = this.a;
            if (((str != null && str.equals(hivVar.a)) || (this.a == null && hivVar.a == null)) && a() == hivVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(a())});
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        grx.p("name", this.a, arrayList);
        grx.p("version", Long.valueOf(a()), arrayList);
        return grx.o(arrayList, this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.a;
        int c = hnd.c(parcel);
        hnd.p(parcel, 1, str);
        hnd.h(parcel, 2, this.b);
        hnd.i(parcel, 3, a());
        hnd.e(parcel, c);
    }

    public hiv(String str, long j) {
        this.a = str;
        this.c = j;
        this.b = -1;
    }
}
