package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
/* compiled from: PG */
/* renamed from: hop  reason: default package */
/* loaded from: classes.dex */
public final class hop extends hmw implements hjy {
    public static final Parcelable.Creator CREATOR = new hoq();
    public final List a;
    public final String b;

    public hop(List list, String str) {
        this.a = list;
        this.b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List<String> list = this.a;
        int c = hnd.c(parcel);
        if (list != null) {
            int d = hnd.d(parcel, 1);
            parcel.writeStringList(list);
            hnd.e(parcel, d);
        }
        hnd.p(parcel, 2, this.b);
        hnd.e(parcel, c);
    }

    @Override // defpackage.hjy
    public final void a() {
    }
}
