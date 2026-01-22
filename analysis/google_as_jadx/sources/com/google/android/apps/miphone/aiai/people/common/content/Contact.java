package com.google.android.apps.miphone.aiai.people.common.content;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.common.proguard.UsedByReflection;
import j$.time.LocalDate;
import java.io.Serializable;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
@UsedByReflection
/* loaded from: classes.dex */
public final class Contact implements Parcelable {
    public static final Parcelable.Creator CREATOR = new gae(0);
    private final int a;
    private final String b;
    private final gad c;
    private final boolean d;
    private final List e;
    private final Set f;
    private final Set g;
    private final boolean h;
    private final String i;
    private final List j;
    private final LocalDate k;
    private final int l;
    private final Integer m;
    private final boolean n;
    private final boolean o;
    private final Set p;
    private final List q;
    private final double r;

    public Contact(int i, String str, gad gadVar, boolean z, List list, Set set, Set set2, boolean z2, String str2, List list2, LocalDate localDate, int i2, Integer num, boolean z3, boolean z4, Set set3, List list3, double d) {
        ogo.e(str, "uri");
        ogo.e(gadVar, "structuredName");
        this.a = i;
        this.b = str;
        this.c = gadVar;
        this.d = z;
        this.e = list;
        this.f = set;
        this.g = set2;
        this.h = z2;
        this.i = str2;
        this.j = list2;
        this.k = localDate;
        this.l = i2;
        this.m = num;
        this.n = z3;
        this.o = z4;
        this.p = set3;
        this.q = list3;
        this.r = d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Contact)) {
            return false;
        }
        Contact contact = (Contact) obj;
        if (this.a == contact.a && ogo.i(this.b, contact.b) && ogo.i(this.c, contact.c) && this.d == contact.d && ogo.i(this.e, contact.e) && ogo.i(this.f, contact.f) && ogo.i(this.g, contact.g) && this.h == contact.h && ogo.i(this.i, contact.i) && ogo.i(this.j, contact.j) && ogo.i(this.k, contact.k) && this.l == contact.l && ogo.i(this.m, contact.m) && this.n == contact.n && this.o == contact.o && ogo.i(this.p, contact.p) && ogo.i(this.q, contact.q) && Double.compare(this.r, contact.r) == 0) {
            return true;
        }
        return false;
    }

    @UsedByReflection
    public final int getId() {
        return this.a;
    }

    @UsedByReflection
    public final String getName() {
        return this.c.a;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = (((((((((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + a.g(this.d)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
        String str = this.i;
        int i = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int g = ((((((hashCode3 * 31) + a.g(this.h)) * 31) + hashCode) * 31) + this.j.hashCode()) * 31;
        LocalDate localDate = this.k;
        if (localDate == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = localDate.hashCode();
        }
        int i2 = (((g + hashCode2) * 31) + this.l) * 31;
        Integer num = this.m;
        if (num != null) {
            i = num.hashCode();
        }
        long doubleToLongBits = Double.doubleToLongBits(this.r);
        return ((((((((((i2 + i) * 31) + a.g(this.n)) * 31) + a.g(this.o)) * 31) + this.p.hashCode()) * 31) + this.q.hashCode()) * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
    }

    public final String toString() {
        return "Contact(id=" + this.a + ", uri=" + this.b + ", structuredName=" + this.c + ", isStarred=" + this.d + ", endpoints=" + this.e + ", rawContactIds=" + this.f + ", emailAddresses=" + this.g + ", hasAvatar=" + this.h + ", nickname=" + this.i + ", anniversaries=" + this.j + ", birthdate=" + this.k + ", numOtherSignificantDates=" + this.l + ", pinnedPosition=" + this.m + ", hasCustomRingtone=" + this.n + ", sentToVoicemail=" + this.o + ", postAddressLabels=" + this.p + ", relations=" + this.q + ", appSearchRankingSignal=" + this.r + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int intValue;
        ogo.e(parcel, "dest");
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        this.c.writeToParcel(parcel, i);
        parcel.writeInt(this.d ? 1 : 0);
        List<Parcelable> list = this.e;
        parcel.writeInt(list.size());
        for (Parcelable parcelable : list) {
            parcel.writeParcelable(parcelable, i);
        }
        Set<Number> set = this.f;
        parcel.writeInt(set.size());
        for (Number number : set) {
            parcel.writeInt(number.intValue());
        }
        Set<gaf> set2 = this.g;
        parcel.writeInt(set2.size());
        for (gaf gafVar : set2) {
            gafVar.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.h ? 1 : 0);
        parcel.writeString(this.i);
        List<Serializable> list2 = this.j;
        parcel.writeInt(list2.size());
        for (Serializable serializable : list2) {
            parcel.writeSerializable(serializable);
        }
        parcel.writeSerializable(this.k);
        parcel.writeInt(this.l);
        Integer num = this.m;
        if (num == null) {
            intValue = 0;
        } else {
            parcel.writeInt(1);
            intValue = num.intValue();
        }
        parcel.writeInt(intValue);
        parcel.writeInt(this.n ? 1 : 0);
        parcel.writeInt(this.o ? 1 : 0);
        Set<String> set3 = this.p;
        parcel.writeInt(set3.size());
        for (String str : set3) {
            parcel.writeString(str);
        }
        List<gag> list3 = this.q;
        parcel.writeInt(list3.size());
        for (gag gagVar : list3) {
            gagVar.writeToParcel(parcel, i);
        }
        parcel.writeDouble(this.r);
    }
}
