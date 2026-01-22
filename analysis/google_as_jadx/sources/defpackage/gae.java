package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.miphone.aiai.people.common.content.Contact;
import j$.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashSet;
/* compiled from: PG */
/* renamed from: gae  reason: default package */
/* loaded from: classes.dex */
public final class gae implements Parcelable.Creator {
    private final /* synthetic */ int a;

    public gae(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        boolean z;
        Integer valueOf;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    ogo.e(parcel, "parcel");
                    return new gag(parcel.readString(), parcel.readString());
                }
                ogo.e(parcel, "parcel");
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                if (parcel.readInt() != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                return new gaf(readString, readString2, z5);
            }
            ogo.e(parcel, "parcel");
            return new gad(parcel.readString(), parcel.readString(), parcel.readString());
        }
        ogo.e(parcel, "parcel");
        int readInt = parcel.readInt();
        String readString3 = parcel.readString();
        gad gadVar = (gad) gad.CREATOR.createFromParcel(parcel);
        int readInt2 = parcel.readInt();
        int readInt3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt3);
        for (int i2 = 0; i2 != readInt3; i2++) {
            arrayList.add(parcel.readParcelable(Contact.class.getClassLoader()));
        }
        int readInt4 = parcel.readInt();
        LinkedHashSet linkedHashSet = new LinkedHashSet(readInt4);
        for (int i3 = 0; i3 != readInt4; i3++) {
            linkedHashSet.add(Integer.valueOf(parcel.readInt()));
        }
        int readInt5 = parcel.readInt();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(readInt5);
        for (int i4 = 0; i4 != readInt5; i4++) {
            linkedHashSet2.add(gaf.CREATOR.createFromParcel(parcel));
        }
        if (parcel.readInt() != 0) {
            z = true;
        } else {
            z = false;
        }
        String readString4 = parcel.readString();
        int readInt6 = parcel.readInt();
        ArrayList arrayList2 = new ArrayList(readInt6);
        for (int i5 = 0; i5 != readInt6; i5++) {
            arrayList2.add(parcel.readSerializable());
        }
        LocalDate localDate = (LocalDate) parcel.readSerializable();
        int readInt7 = parcel.readInt();
        if (parcel.readInt() == 0) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(parcel.readInt());
        }
        Integer num = valueOf;
        if (parcel.readInt() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (parcel.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        int readInt8 = parcel.readInt();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet(readInt8);
        for (int i6 = 0; i6 != readInt8; i6++) {
            linkedHashSet3.add(parcel.readString());
        }
        int readInt9 = parcel.readInt();
        ArrayList arrayList3 = new ArrayList(readInt9);
        int i7 = 0;
        while (i7 != readInt9) {
            arrayList3.add(gag.CREATOR.createFromParcel(parcel));
            i7++;
            readInt9 = readInt9;
        }
        if (readInt2 != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        return new Contact(readInt, readString3, gadVar, z4, arrayList, linkedHashSet, linkedHashSet2, z, readString4, arrayList2, localDate, readInt7, num, z2, z3, linkedHashSet3, arrayList3, parcel.readDouble());
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    return new gag[i];
                }
                return new gaf[i];
            }
            return new gad[i];
        }
        return new Contact[i];
    }
}
