package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Optional;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: fkn  reason: default package */
/* loaded from: classes.dex */
final class fkn implements Parcelable.Creator {
    private final /* synthetic */ int a;

    public fkn(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        if (this.a != 0) {
            ArrayList arrayList = new ArrayList();
            parcel.readParcelableList(arrayList, fko.class.getClassLoader());
            return new fkp(lgq.j(arrayList), parcel.readFloat());
        }
        return new fko(parcel.readString(), (fkt) Optional.ofNullable((fkt) fkt.t.get(parcel.readString())).orElseThrow(), lgq.j(parcel.createStringArrayList()), lgq.j(parcel.createStringArrayList()), parcel.readFloat(), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        if (this.a != 0) {
            return new fkp[i];
        }
        return new fko[i];
    }
}
