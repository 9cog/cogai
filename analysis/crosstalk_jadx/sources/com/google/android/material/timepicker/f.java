package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class f implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* renamed from: e  reason: collision with root package name */
    private final c f8124e;

    /* renamed from: f  reason: collision with root package name */
    private final c f8125f;

    /* renamed from: g  reason: collision with root package name */
    final int f8126g;

    /* renamed from: h  reason: collision with root package name */
    int f8127h;

    /* renamed from: i  reason: collision with root package name */
    int f8128i;

    /* renamed from: j  reason: collision with root package name */
    int f8129j;

    /* renamed from: k  reason: collision with root package name */
    int f8130k;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<f> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public f[] newArray(int i10) {
            return new f[i10];
        }
    }

    public f() {
        this(0);
    }

    public f(int i10) {
        this(0, 0, 10, i10);
    }

    public f(int i10, int i11, int i12, int i13) {
        this.f8127h = i10;
        this.f8128i = i11;
        this.f8129j = i12;
        this.f8126g = i13;
        this.f8130k = c(i10);
        this.f8124e = new c(59);
        this.f8125f = new c(i13 == 1 ? 23 : 12);
    }

    protected f(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }

    public static String a(Resources resources, CharSequence charSequence) {
        return b(resources, charSequence, "%02d");
    }

    public static String b(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static int c(int i10) {
        return i10 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            return this.f8127h == fVar.f8127h && this.f8128i == fVar.f8128i && this.f8126g == fVar.f8126g && this.f8129j == fVar.f8129j;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f8126g), Integer.valueOf(this.f8127h), Integer.valueOf(this.f8128i), Integer.valueOf(this.f8129j)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f8127h);
        parcel.writeInt(this.f8128i);
        parcel.writeInt(this.f8129j);
        parcel.writeInt(this.f8126g);
    }
}
