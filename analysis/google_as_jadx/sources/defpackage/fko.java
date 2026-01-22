package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: fko  reason: default package */
/* loaded from: classes.dex */
public final class fko implements Parcelable {
    public static final Parcelable.Creator CREATOR = new fkn(0);
    public final String a;
    private final fkt b;
    private final lgq c;
    private final lgq d;
    private final float e;
    private final int f;

    public fko() {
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
        if (obj instanceof fko) {
            fko fkoVar = (fko) obj;
            if (this.a.equals(fkoVar.a) && this.b.equals(fkoVar.b) && hie.T(this.c, fkoVar.c) && hie.T(this.d, fkoVar.d)) {
                if (Float.floatToIntBits(this.e) == Float.floatToIntBits(fkoVar.e) && this.f == fkoVar.f) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
        return this.f ^ (((hashCode * 1000003) ^ Float.floatToIntBits(this.e)) * 1000003);
    }

    public final String toString() {
        String obj = this.c.toString();
        String obj2 = this.d.toString();
        return "BiasedTerm{term=" + this.a + ", topSupportingInteractionType=" + this.b.u + ", kgCollections=" + obj + ", sourcePackages=" + obj2 + ", tcConfidenceScore=" + this.e + ", interactionsCount=" + this.f + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b.u);
        parcel.writeStringList(this.c);
        parcel.writeStringList(this.d);
        parcel.writeFloat(this.e);
        parcel.writeInt(this.f);
    }

    public fko(String str, fkt fktVar, lgq lgqVar, lgq lgqVar2, float f, int i) {
        if (str == null) {
            throw new NullPointerException("Null term");
        }
        this.a = str;
        if (fktVar != null) {
            this.b = fktVar;
            if (lgqVar != null) {
                this.c = lgqVar;
                if (lgqVar2 != null) {
                    this.d = lgqVar2;
                    this.e = f;
                    this.f = i;
                    return;
                }
                throw new NullPointerException("Null sourcePackages");
            }
            throw new NullPointerException("Null kgCollections");
        }
        throw new NullPointerException("Null topSupportingInteractionType");
    }
}
