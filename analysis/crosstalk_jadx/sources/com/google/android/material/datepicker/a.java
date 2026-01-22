package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
/* loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0091a();

    /* renamed from: e  reason: collision with root package name */
    private final n f7429e;

    /* renamed from: f  reason: collision with root package name */
    private final n f7430f;

    /* renamed from: g  reason: collision with root package name */
    private final c f7431g;

    /* renamed from: h  reason: collision with root package name */
    private n f7432h;

    /* renamed from: i  reason: collision with root package name */
    private final int f7433i;

    /* renamed from: j  reason: collision with root package name */
    private final int f7434j;

    /* renamed from: k  reason: collision with root package name */
    private final int f7435k;

    /* renamed from: com.google.android.material.datepicker.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0091a implements Parcelable.Creator<a> {
        C0091a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            return new a((n) parcel.readParcelable(n.class.getClassLoader()), (n) parcel.readParcelable(n.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (n) parcel.readParcelable(n.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: f  reason: collision with root package name */
        static final long f7436f = u.a(n.y(1900, 0).f7520j);

        /* renamed from: g  reason: collision with root package name */
        static final long f7437g = u.a(n.y(2100, 11).f7520j);

        /* renamed from: a  reason: collision with root package name */
        private long f7438a;

        /* renamed from: b  reason: collision with root package name */
        private long f7439b;

        /* renamed from: c  reason: collision with root package name */
        private Long f7440c;

        /* renamed from: d  reason: collision with root package name */
        private int f7441d;

        /* renamed from: e  reason: collision with root package name */
        private c f7442e;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(a aVar) {
            this.f7438a = f7436f;
            this.f7439b = f7437g;
            this.f7442e = f.a(Long.MIN_VALUE);
            this.f7438a = aVar.f7429e.f7520j;
            this.f7439b = aVar.f7430f.f7520j;
            this.f7440c = Long.valueOf(aVar.f7432h.f7520j);
            this.f7441d = aVar.f7433i;
            this.f7442e = aVar.f7431g;
        }

        public a a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f7442e);
            n z9 = n.z(this.f7438a);
            n z10 = n.z(this.f7439b);
            c cVar = (c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l10 = this.f7440c;
            return new a(z9, z10, cVar, l10 == null ? null : n.z(l10.longValue()), this.f7441d, null);
        }

        public b b(long j10) {
            this.f7440c = Long.valueOf(j10);
            return this;
        }
    }

    /* loaded from: classes.dex */
    public interface c extends Parcelable {
        boolean o(long j10);
    }

    private a(n nVar, n nVar2, c cVar, n nVar3, int i10) {
        Objects.requireNonNull(nVar, "start cannot be null");
        Objects.requireNonNull(nVar2, "end cannot be null");
        Objects.requireNonNull(cVar, "validator cannot be null");
        this.f7429e = nVar;
        this.f7430f = nVar2;
        this.f7432h = nVar3;
        this.f7433i = i10;
        this.f7431g = cVar;
        if (nVar3 != null && nVar.compareTo(nVar3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (nVar3 != null && nVar3.compareTo(nVar2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 < 0 || i10 > u.k().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f7435k = nVar.H(nVar2) + 1;
        this.f7434j = (nVar2.f7517g - nVar.f7517g) + 1;
    }

    /* synthetic */ a(n nVar, n nVar2, c cVar, n nVar3, int i10, C0091a c0091a) {
        this(nVar, nVar2, cVar, nVar3, i10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f7429e.equals(aVar.f7429e) && this.f7430f.equals(aVar.f7430f) && w0.c.a(this.f7432h, aVar.f7432h) && this.f7433i == aVar.f7433i && this.f7431g.equals(aVar.f7431g);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n f(n nVar) {
        return nVar.compareTo(this.f7429e) < 0 ? this.f7429e : nVar.compareTo(this.f7430f) > 0 ? this.f7430f : nVar;
    }

    public c h() {
        return this.f7431g;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7429e, this.f7430f, this.f7432h, Integer.valueOf(this.f7433i), this.f7431g});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n j() {
        return this.f7430f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int l() {
        return this.f7433i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int s() {
        return this.f7435k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n t() {
        return this.f7432h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n v() {
        return this.f7429e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int w() {
        return this.f7434j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f7429e, 0);
        parcel.writeParcelable(this.f7430f, 0);
        parcel.writeParcelable(this.f7432h, 0);
        parcel.writeParcelable(this.f7431g, 0);
        parcel.writeInt(this.f7433i);
    }
}
