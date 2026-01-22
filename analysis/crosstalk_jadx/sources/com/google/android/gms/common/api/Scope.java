package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import b3.r;
import c3.c;
import com.google.android.gms.common.internal.ReflectedParcelable;
/* loaded from: classes.dex */
public final class Scope extends c3.a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new a();

    /* renamed from: e  reason: collision with root package name */
    final int f6312e;

    /* renamed from: f  reason: collision with root package name */
    private final String f6313f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Scope(int i10, String str) {
        r.f(str, "scopeUri must not be null or empty");
        this.f6312e = i10;
        this.f6313f = str;
    }

    public Scope(String str) {
        this(1, str);
    }

    public String b() {
        return this.f6313f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f6313f.equals(((Scope) obj).f6313f);
        }
        return false;
    }

    public int hashCode() {
        return this.f6313f.hashCode();
    }

    public String toString() {
        return this.f6313f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f6312e;
        int a10 = c.a(parcel);
        c.i(parcel, 1, i11);
        c.n(parcel, 2, b(), false);
        c.b(parcel, a10);
    }
}
