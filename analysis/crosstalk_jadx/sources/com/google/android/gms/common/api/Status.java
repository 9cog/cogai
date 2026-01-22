package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import b3.q;
import b3.r;
import c3.c;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import z2.d;
import z2.l;
/* loaded from: classes.dex */
public final class Status extends c3.a implements l, ReflectedParcelable {

    /* renamed from: e  reason: collision with root package name */
    private final int f6322e;

    /* renamed from: f  reason: collision with root package name */
    private final String f6323f;

    /* renamed from: g  reason: collision with root package name */
    private final PendingIntent f6324g;

    /* renamed from: h  reason: collision with root package name */
    private final y2.a f6325h;

    /* renamed from: i  reason: collision with root package name */
    public static final Status f6314i = new Status(-1);

    /* renamed from: j  reason: collision with root package name */
    public static final Status f6315j = new Status(0);

    /* renamed from: k  reason: collision with root package name */
    public static final Status f6316k = new Status(14);

    /* renamed from: l  reason: collision with root package name */
    public static final Status f6317l = new Status(8);

    /* renamed from: m  reason: collision with root package name */
    public static final Status f6318m = new Status(15);

    /* renamed from: n  reason: collision with root package name */
    public static final Status f6319n = new Status(16);

    /* renamed from: p  reason: collision with root package name */
    public static final Status f6321p = new Status(17);

    /* renamed from: o  reason: collision with root package name */
    public static final Status f6320o = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new b();

    public Status(int i10) {
        this(i10, (String) null);
    }

    public Status(int i10, String str) {
        this(i10, str, (PendingIntent) null);
    }

    public Status(int i10, String str, PendingIntent pendingIntent) {
        this(i10, str, pendingIntent, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Status(int i10, String str, PendingIntent pendingIntent, y2.a aVar) {
        this.f6322e = i10;
        this.f6323f = str;
        this.f6324g = pendingIntent;
        this.f6325h = aVar;
    }

    public Status(y2.a aVar, String str) {
        this(aVar, str, 17);
    }

    @Deprecated
    public Status(y2.a aVar, String str, int i10) {
        this(i10, str, aVar.d(), aVar);
    }

    @Override // z2.l
    public Status a() {
        return this;
    }

    public y2.a b() {
        return this.f6325h;
    }

    @ResultIgnorabilityUnspecified
    public int c() {
        return this.f6322e;
    }

    public String d() {
        return this.f6323f;
    }

    public boolean e() {
        return this.f6324g != null;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Status) {
            Status status = (Status) obj;
            return this.f6322e == status.f6322e && q.a(this.f6323f, status.f6323f) && q.a(this.f6324g, status.f6324g) && q.a(this.f6325h, status.f6325h);
        }
        return false;
    }

    public boolean f() {
        return this.f6322e <= 0;
    }

    public void h(Activity activity, int i10) {
        if (e()) {
            PendingIntent pendingIntent = this.f6324g;
            r.k(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i10, null, 0, 0, 0);
        }
    }

    public int hashCode() {
        return q.b(Integer.valueOf(this.f6322e), this.f6323f, this.f6324g, this.f6325h);
    }

    public final String j() {
        String str = this.f6323f;
        return str != null ? str : d.a(this.f6322e);
    }

    public String toString() {
        q.a c10 = q.c(this);
        c10.a("statusCode", j());
        c10.a("resolution", this.f6324g);
        return c10.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int a10 = c.a(parcel);
        c.i(parcel, 1, c());
        c.n(parcel, 2, d(), false);
        c.m(parcel, 3, this.f6324g, i10, false);
        c.m(parcel, 4, b(), i10, false);
        c.b(parcel, a10);
    }
}
