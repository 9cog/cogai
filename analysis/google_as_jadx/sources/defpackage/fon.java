package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: fon  reason: default package */
/* loaded from: classes.dex */
public final class fon implements Parcelable {
    public static final Parcelable.Creator CREATOR = new fom();
    public final foo a;

    public fon(foo fooVar) {
        this.a = fooVar;
    }

    public final boolean a() {
        int i = this.a.n;
        int ac = dor.ac(i);
        if (ac == 0 || ac != 5) {
            int ac2 = dor.ac(i);
            if (ac2 == 0 || ac2 != 4) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean b() {
        int ac = dor.ac(this.a.n);
        if (ac != 0 && ac == 9) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        int ac = dor.ac(this.a.n);
        if (ac != 0 && ac == 11) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.a.toByteArray());
    }
}
