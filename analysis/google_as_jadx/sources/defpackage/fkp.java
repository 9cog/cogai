package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: fkp  reason: default package */
/* loaded from: classes.dex */
public final class fkp implements Parcelable {
    public static final Parcelable.Creator CREATOR = new fkn(1);
    public final lgq a;
    private final float b;

    public fkp() {
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fkp) {
            fkp fkpVar = (fkp) obj;
            if (hie.T(this.a, fkpVar.a)) {
                if (Float.floatToIntBits(this.b) == Float.floatToIntBits(fkpVar.b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.a.toString();
        return "AsrBiasingInfo{terms=" + obj + ", boostValue=" + this.b + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelableList(this.a, 0);
        parcel.writeFloat(this.b);
    }

    public fkp(lgq lgqVar, float f) {
        if (lgqVar == null) {
            throw new NullPointerException("Null terms");
        }
        this.a = lgqVar;
        this.b = f;
    }
}
