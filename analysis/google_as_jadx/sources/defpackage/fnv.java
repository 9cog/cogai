package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
/* compiled from: PG */
/* renamed from: fnv  reason: default package */
/* loaded from: classes.dex */
public final class fnv implements Parcelable {
    public static final Parcelable.Creator CREATOR = new fnu();
    public final foy a;
    public final Map b;
    public final Map c;

    public fnv(foy foyVar, Map map, Map map2) {
        this.a = foyVar;
        this.b = map;
        this.c = map2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.a.toByteArray());
        foy foyVar = this.a;
        if ((foyVar.b & 16) != 0) {
            fpc fpcVar = foyVar.h;
            if (fpcVar == null) {
                fpcVar = fpc.a;
            }
            if (fpcVar.d) {
                parcel.writeMap(this.b);
            }
            fpc fpcVar2 = this.a.h;
            if (fpcVar2 == null) {
                fpcVar2 = fpc.a;
            }
            if (fpcVar2.c) {
                parcel.writeMap(this.c);
            }
        }
    }
}
