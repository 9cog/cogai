package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: f  reason: default package */
/* loaded from: classes.dex */
final class f implements Parcelable {
    public static final Parcelable.Creator CREATOR = new e();
    final int[] a;
    final ArrayList b;
    final int[] c;
    final int[] d;
    final int e;
    final String f;
    final int g;
    final int h;
    final CharSequence i;
    final int j;
    final CharSequence k;
    final ArrayList l;
    final ArrayList m;
    final boolean n;

    public f(Parcel parcel) {
        this.a = parcel.createIntArray();
        this.b = parcel.createStringArrayList();
        this.c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        this.i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.j = parcel.readInt();
        this.k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.l = parcel.createStringArrayList();
        this.m = parcel.createStringArrayList();
        this.n = parcel.readInt() != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.a);
        parcel.writeStringList(this.b);
        parcel.writeIntArray(this.c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        TextUtils.writeToParcel(this.i, parcel, 0);
        parcel.writeInt(this.j);
        TextUtils.writeToParcel(this.k, parcel, 0);
        parcel.writeStringList(this.l);
        parcel.writeStringList(this.m);
        parcel.writeInt(this.n ? 1 : 0);
    }

    public f(d dVar) {
        int size = dVar.d.size();
        this.a = new int[size * 6];
        if (dVar.j) {
            this.b = new ArrayList(size);
            this.c = new int[size];
            this.d = new int[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                bo boVar = (bo) dVar.d.get(i2);
                int i3 = i + 1;
                this.a[i] = boVar.a;
                ArrayList arrayList = this.b;
                ac acVar = boVar.b;
                arrayList.add(acVar != null ? acVar.k : null);
                int[] iArr = this.a;
                iArr[i3] = boVar.c ? 1 : 0;
                iArr[i + 2] = boVar.d;
                iArr[i + 3] = boVar.e;
                int i4 = i + 5;
                iArr[i + 4] = boVar.f;
                i += 6;
                iArr[i4] = boVar.g;
                this.c[i2] = boVar.h.ordinal();
                this.d[i2] = boVar.i.ordinal();
            }
            this.e = dVar.i;
            this.f = dVar.l;
            this.g = dVar.c;
            this.h = dVar.m;
            this.i = dVar.n;
            this.j = dVar.o;
            this.k = dVar.p;
            this.l = dVar.q;
            this.m = dVar.r;
            this.n = dVar.s;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }
}
