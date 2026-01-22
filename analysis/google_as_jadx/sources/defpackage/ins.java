package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: ins  reason: default package */
/* loaded from: classes.dex */
public final class ins implements Parcelable {
    public static final Parcelable.Creator CREATOR = new inr();
    public final ino a;
    public final String b;

    public ins() {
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
        if (obj instanceof ins) {
            ins insVar = (ins) obj;
            if (this.a.equals(insVar.a) && this.b.equals(insVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.a.toString();
        return "ParcelablePack{packManifest=" + obj + ", filePath=" + this.b + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeString(this.b);
    }

    public ins(ino inoVar, String str) {
        if (inoVar == null) {
            throw new NullPointerException("Null packManifest");
        }
        this.a = inoVar;
        if (str != null) {
            this.b = str;
            return;
        }
        throw new NullPointerException("Null filePath");
    }
}
