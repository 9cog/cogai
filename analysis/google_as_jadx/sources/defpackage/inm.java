package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Date;
/* compiled from: PG */
/* renamed from: inm  reason: default package */
/* loaded from: classes.dex */
final class inm implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        lgq lgqVar = ino.o;
        String ax = hgz.ax(parcel.readString());
        String ax2 = hgz.ax(parcel.readString());
        long readLong = parcel.readLong();
        long readLong2 = parcel.readLong();
        int readInt = parcel.readInt();
        int readInt2 = parcel.readInt();
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        ArrayList<String> createStringArrayList2 = parcel.createStringArrayList();
        String readString = parcel.readString();
        long readLong3 = parcel.readLong();
        String readString2 = parcel.readString();
        inn p = ino.p();
        p.a = (inc) parcel.readParcelable(inc.class.getClassLoader());
        p.l(ax);
        p.k(ax2);
        p.m(readLong);
        p.g(readLong2);
        p.j(readInt);
        p.h(readInt2);
        if (createStringArrayList != null) {
            int size = createStringArrayList.size();
            for (int i = 0; i < size; i++) {
                p.d(createStringArrayList.get(i));
            }
        }
        if (createStringArrayList2 != null) {
            p.f(createStringArrayList2);
        }
        p.c = readString;
        p.i(new Date(readLong3));
        if (readString2 != null) {
            p.e("label", readString2);
        }
        return p.a();
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ino[i];
    }
}
