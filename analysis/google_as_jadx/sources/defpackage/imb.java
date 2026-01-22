package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: imb  reason: default package */
/* loaded from: classes.dex */
final class imb implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        String readString = parcel.readString();
        String readString2 = parcel.readString();
        int readInt = parcel.readInt();
        int readInt2 = parcel.readInt();
        int readInt3 = parcel.readInt();
        int readInt4 = parcel.readInt();
        int readInt5 = parcel.readInt();
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        imc j = imd.j();
        j.a = readString;
        j.b = readString2;
        j.d(readInt);
        j.c(readInt2);
        j.f(readInt3);
        j.b(readInt4);
        j.g(readInt5);
        if (createStringArrayList != null) {
            int size = createStringArrayList.size();
            for (int i = 0; i < size; i++) {
                String str = createStringArrayList.get(i);
                iln.f(str);
                if (j.c == null) {
                    if (j.d == null) {
                        int i2 = lgq.d;
                        j.c = new lgl();
                    } else {
                        int i3 = lgq.d;
                        j.c = new lgl();
                        j.c.i(j.d);
                        j.d = null;
                    }
                }
                j.c.h(str);
            }
        }
        return j.a();
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new imd[i];
    }
}
