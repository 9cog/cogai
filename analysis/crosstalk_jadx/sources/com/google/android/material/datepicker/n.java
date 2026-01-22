package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class n implements Comparable<n>, Parcelable {
    public static final Parcelable.Creator<n> CREATOR = new a();

    /* renamed from: e  reason: collision with root package name */
    private final Calendar f7515e;

    /* renamed from: f  reason: collision with root package name */
    final int f7516f;

    /* renamed from: g  reason: collision with root package name */
    final int f7517g;

    /* renamed from: h  reason: collision with root package name */
    final int f7518h;

    /* renamed from: i  reason: collision with root package name */
    final int f7519i;

    /* renamed from: j  reason: collision with root package name */
    final long f7520j;

    /* renamed from: k  reason: collision with root package name */
    private String f7521k;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<n> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public n createFromParcel(Parcel parcel) {
            return n.y(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public n[] newArray(int i10) {
            return new n[i10];
        }
    }

    private n(Calendar calendar) {
        calendar.set(5, 1);
        Calendar c10 = u.c(calendar);
        this.f7515e = c10;
        this.f7516f = c10.get(2);
        this.f7517g = c10.get(1);
        this.f7518h = c10.getMaximum(7);
        this.f7519i = c10.getActualMaximum(5);
        this.f7520j = c10.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static n A() {
        return new n(u.i());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static n y(int i10, int i11) {
        Calendar k10 = u.k();
        k10.set(1, i10);
        k10.set(2, i11);
        return new n(k10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static n z(long j10) {
        Calendar k10 = u.k();
        k10.setTimeInMillis(j10);
        return new n(k10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int B(int i10) {
        int i11 = this.f7515e.get(7);
        if (i10 <= 0) {
            i10 = this.f7515e.getFirstDayOfWeek();
        }
        int i12 = i11 - i10;
        return i12 < 0 ? i12 + this.f7518h : i12;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long C(int i10) {
        Calendar c10 = u.c(this.f7515e);
        c10.set(5, i10);
        return c10.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int D(long j10) {
        Calendar c10 = u.c(this.f7515e);
        c10.setTimeInMillis(j10);
        return c10.get(5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String E() {
        if (this.f7521k == null) {
            this.f7521k = e.f(this.f7515e.getTimeInMillis());
        }
        return this.f7521k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long F() {
        return this.f7515e.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n G(int i10) {
        Calendar c10 = u.c(this.f7515e);
        c10.add(2, i10);
        return new n(c10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int H(n nVar) {
        if (this.f7515e instanceof GregorianCalendar) {
            return ((nVar.f7517g - this.f7517g) * 12) + (nVar.f7516f - this.f7516f);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            return this.f7516f == nVar.f7516f && this.f7517g == nVar.f7517g;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7516f), Integer.valueOf(this.f7517g)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f7517g);
        parcel.writeInt(this.f7516f);
    }

    @Override // java.lang.Comparable
    /* renamed from: x */
    public int compareTo(n nVar) {
        return this.f7515e.compareTo(nVar.f7515e);
    }
}
