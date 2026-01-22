package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import b3.q;
import b3.r;
import com.google.android.gms.common.internal.ReflectedParcelable;
import h3.h;
import o3.f0;
import o3.m0;
import t3.t;
import t3.u;
import t3.w;
/* loaded from: classes.dex */
public final class LocationRequest extends c3.a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new b();

    /* renamed from: e  reason: collision with root package name */
    private int f6992e;

    /* renamed from: f  reason: collision with root package name */
    private long f6993f;

    /* renamed from: g  reason: collision with root package name */
    private long f6994g;

    /* renamed from: h  reason: collision with root package name */
    private long f6995h;

    /* renamed from: i  reason: collision with root package name */
    private long f6996i;

    /* renamed from: j  reason: collision with root package name */
    private int f6997j;

    /* renamed from: k  reason: collision with root package name */
    private float f6998k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f6999l;

    /* renamed from: m  reason: collision with root package name */
    private long f7000m;

    /* renamed from: n  reason: collision with root package name */
    private final int f7001n;

    /* renamed from: o  reason: collision with root package name */
    private final int f7002o;

    /* renamed from: p  reason: collision with root package name */
    private final boolean f7003p;

    /* renamed from: q  reason: collision with root package name */
    private final WorkSource f7004q;

    /* renamed from: r  reason: collision with root package name */
    private final f0 f7005r;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private int f7006a;

        /* renamed from: b  reason: collision with root package name */
        private long f7007b;

        /* renamed from: c  reason: collision with root package name */
        private long f7008c;

        /* renamed from: d  reason: collision with root package name */
        private long f7009d;

        /* renamed from: e  reason: collision with root package name */
        private long f7010e;

        /* renamed from: f  reason: collision with root package name */
        private int f7011f;

        /* renamed from: g  reason: collision with root package name */
        private float f7012g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f7013h;

        /* renamed from: i  reason: collision with root package name */
        private long f7014i;

        /* renamed from: j  reason: collision with root package name */
        private int f7015j;

        /* renamed from: k  reason: collision with root package name */
        private int f7016k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f7017l;

        /* renamed from: m  reason: collision with root package name */
        private WorkSource f7018m;

        /* renamed from: n  reason: collision with root package name */
        private f0 f7019n;

        public a(int i10, long j10) {
            this(j10);
            j(i10);
        }

        public a(long j10) {
            this.f7006a = 102;
            this.f7008c = -1L;
            this.f7009d = 0L;
            this.f7010e = Long.MAX_VALUE;
            this.f7011f = Integer.MAX_VALUE;
            this.f7012g = 0.0f;
            this.f7013h = true;
            this.f7014i = -1L;
            this.f7015j = 0;
            this.f7016k = 0;
            this.f7017l = false;
            this.f7018m = null;
            this.f7019n = null;
            d(j10);
        }

        public a(LocationRequest locationRequest) {
            this(locationRequest.t(), locationRequest.e());
            i(locationRequest.s());
            f(locationRequest.h());
            b(locationRequest.c());
            g(locationRequest.j());
            h(locationRequest.l());
            k(locationRequest.x());
            e(locationRequest.f());
            c(locationRequest.d());
            int C = locationRequest.C();
            u.a(C);
            this.f7016k = C;
            this.f7017l = locationRequest.D();
            this.f7018m = locationRequest.E();
            f0 F = locationRequest.F();
            boolean z9 = true;
            if (F != null && F.b()) {
                z9 = false;
            }
            r.a(z9);
            this.f7019n = F;
        }

        public LocationRequest a() {
            int i10 = this.f7006a;
            long j10 = this.f7007b;
            long j11 = this.f7008c;
            if (j11 == -1) {
                j11 = j10;
            } else if (i10 != 105) {
                j11 = Math.min(j11, j10);
            }
            long max = Math.max(this.f7009d, this.f7007b);
            long j12 = this.f7010e;
            int i11 = this.f7011f;
            float f10 = this.f7012g;
            boolean z9 = this.f7013h;
            long j13 = this.f7014i;
            return new LocationRequest(i10, j10, j11, max, Long.MAX_VALUE, j12, i11, f10, z9, j13 == -1 ? this.f7007b : j13, this.f7015j, this.f7016k, this.f7017l, new WorkSource(this.f7018m), this.f7019n);
        }

        public a b(long j10) {
            r.b(j10 > 0, "durationMillis must be greater than 0");
            this.f7010e = j10;
            return this;
        }

        public a c(int i10) {
            w.a(i10);
            this.f7015j = i10;
            return this;
        }

        public a d(long j10) {
            r.b(j10 >= 0, "intervalMillis must be greater than or equal to 0");
            this.f7007b = j10;
            return this;
        }

        public a e(long j10) {
            boolean z9 = true;
            if (j10 != -1 && j10 < 0) {
                z9 = false;
            }
            r.b(z9, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE");
            this.f7014i = j10;
            return this;
        }

        public a f(long j10) {
            r.b(j10 >= 0, "maxUpdateDelayMillis must be greater than or equal to 0");
            this.f7009d = j10;
            return this;
        }

        public a g(int i10) {
            r.b(i10 > 0, "maxUpdates must be greater than 0");
            this.f7011f = i10;
            return this;
        }

        public a h(float f10) {
            r.b(f10 >= 0.0f, "minUpdateDistanceMeters must be greater than or equal to 0");
            this.f7012g = f10;
            return this;
        }

        public a i(long j10) {
            boolean z9 = true;
            if (j10 != -1 && j10 < 0) {
                z9 = false;
            }
            r.b(z9, "minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL");
            this.f7008c = j10;
            return this;
        }

        public a j(int i10) {
            t.a(i10);
            this.f7006a = i10;
            return this;
        }

        public a k(boolean z9) {
            this.f7013h = z9;
            return this;
        }

        public final a l(int i10) {
            u.a(i10);
            this.f7016k = i10;
            return this;
        }

        public final a m(boolean z9) {
            this.f7017l = z9;
            return this;
        }

        public final a n(WorkSource workSource) {
            this.f7018m = workSource;
            return this;
        }
    }

    @Deprecated
    public LocationRequest() {
        this(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, false, new WorkSource(), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LocationRequest(int i10, long j10, long j11, long j12, long j13, long j14, int i11, float f10, boolean z9, long j15, int i12, int i13, boolean z10, WorkSource workSource, f0 f0Var) {
        long j16;
        this.f6992e = i10;
        if (i10 == 105) {
            this.f6993f = Long.MAX_VALUE;
            j16 = j10;
        } else {
            j16 = j10;
            this.f6993f = j16;
        }
        this.f6994g = j11;
        this.f6995h = j12;
        this.f6996i = j13 == Long.MAX_VALUE ? j14 : Math.min(Math.max(1L, j13 - SystemClock.elapsedRealtime()), j14);
        this.f6997j = i11;
        this.f6998k = f10;
        this.f6999l = z9;
        this.f7000m = j15 != -1 ? j15 : j16;
        this.f7001n = i12;
        this.f7002o = i13;
        this.f7003p = z10;
        this.f7004q = workSource;
        this.f7005r = f0Var;
    }

    private static String G(long j10) {
        return j10 == Long.MAX_VALUE ? "∞" : m0.b(j10);
    }

    @Deprecated
    public static LocationRequest b() {
        return new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, false, new WorkSource(), null);
    }

    @Deprecated
    public LocationRequest A(int i10) {
        t.a(i10);
        this.f6992e = i10;
        return this;
    }

    @Deprecated
    public LocationRequest B(float f10) {
        if (f10 >= 0.0f) {
            this.f6998k = f10;
            return this;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(f10).length() + 22);
        sb.append("invalid displacement: ");
        sb.append(f10);
        throw new IllegalArgumentException(sb.toString());
    }

    public final int C() {
        return this.f7002o;
    }

    public final boolean D() {
        return this.f7003p;
    }

    public final WorkSource E() {
        return this.f7004q;
    }

    public final f0 F() {
        return this.f7005r;
    }

    public long c() {
        return this.f6996i;
    }

    public int d() {
        return this.f7001n;
    }

    public long e() {
        return this.f6993f;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.f6992e == locationRequest.f6992e && ((w() || this.f6993f == locationRequest.f6993f) && this.f6994g == locationRequest.f6994g && v() == locationRequest.v() && ((!v() || this.f6995h == locationRequest.f6995h) && this.f6996i == locationRequest.f6996i && this.f6997j == locationRequest.f6997j && this.f6998k == locationRequest.f6998k && this.f6999l == locationRequest.f6999l && this.f7001n == locationRequest.f7001n && this.f7002o == locationRequest.f7002o && this.f7003p == locationRequest.f7003p && this.f7004q.equals(locationRequest.f7004q) && q.a(this.f7005r, locationRequest.f7005r)))) {
                return true;
            }
        }
        return false;
    }

    public long f() {
        return this.f7000m;
    }

    public long h() {
        return this.f6995h;
    }

    public int hashCode() {
        return q.b(Integer.valueOf(this.f6992e), Long.valueOf(this.f6993f), Long.valueOf(this.f6994g), this.f7004q);
    }

    public int j() {
        return this.f6997j;
    }

    public float l() {
        return this.f6998k;
    }

    public long s() {
        return this.f6994g;
    }

    public int t() {
        return this.f6992e;
    }

    public String toString() {
        long j10;
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        if (w()) {
            sb.append(t.b(this.f6992e));
            if (this.f6995h > 0) {
                sb.append("/");
                m0.c(this.f6995h, sb);
            }
        } else {
            sb.append("@");
            if (v()) {
                m0.c(this.f6993f, sb);
                sb.append("/");
                j10 = this.f6995h;
            } else {
                j10 = this.f6993f;
            }
            m0.c(j10, sb);
            sb.append(" ");
            sb.append(t.b(this.f6992e));
        }
        if (w() || this.f6994g != this.f6993f) {
            sb.append(", minUpdateInterval=");
            sb.append(G(this.f6994g));
        }
        if (this.f6998k > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(this.f6998k);
        }
        boolean w9 = w();
        long j11 = this.f7000m;
        if (!w9 ? j11 != this.f6993f : j11 != Long.MAX_VALUE) {
            sb.append(", maxUpdateAge=");
            sb.append(G(this.f7000m));
        }
        if (this.f6996i != Long.MAX_VALUE) {
            sb.append(", duration=");
            m0.c(this.f6996i, sb);
        }
        if (this.f6997j != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(this.f6997j);
        }
        if (this.f7002o != 0) {
            sb.append(", ");
            sb.append(u.b(this.f7002o));
        }
        if (this.f7001n != 0) {
            sb.append(", ");
            sb.append(w.b(this.f7001n));
        }
        if (this.f6999l) {
            sb.append(", waitForAccurateLocation");
        }
        if (this.f7003p) {
            sb.append(", bypass");
        }
        if (!h.b(this.f7004q)) {
            sb.append(", ");
            sb.append(this.f7004q);
        }
        if (this.f7005r != null) {
            sb.append(", impersonation=");
            sb.append(this.f7005r);
        }
        sb.append(']');
        return sb.toString();
    }

    public boolean v() {
        long j10 = this.f6995h;
        return j10 > 0 && (j10 >> 1) >= this.f6993f;
    }

    public boolean w() {
        return this.f6992e == 105;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, t());
        c3.c.k(parcel, 2, e());
        c3.c.k(parcel, 3, s());
        c3.c.i(parcel, 6, j());
        c3.c.g(parcel, 7, l());
        c3.c.k(parcel, 8, h());
        c3.c.c(parcel, 9, x());
        c3.c.k(parcel, 10, c());
        c3.c.k(parcel, 11, f());
        c3.c.i(parcel, 12, d());
        c3.c.i(parcel, 13, this.f7002o);
        c3.c.c(parcel, 15, this.f7003p);
        c3.c.m(parcel, 16, this.f7004q, i10, false);
        c3.c.m(parcel, 17, this.f7005r, i10, false);
        c3.c.b(parcel, a10);
    }

    public boolean x() {
        return this.f6999l;
    }

    @Deprecated
    public LocationRequest y(long j10) {
        r.c(j10 >= 0, "illegal fastest interval: %d", Long.valueOf(j10));
        this.f6994g = j10;
        return this;
    }

    @Deprecated
    public LocationRequest z(long j10) {
        r.b(j10 >= 0, "intervalMillis must be greater than or equal to 0");
        long j11 = this.f6994g;
        long j12 = this.f6993f;
        if (j11 == j12 / 6) {
            this.f6994g = j10 / 6;
        }
        if (this.f7000m == j12) {
            this.f7000m = j10;
        }
        this.f6993f = j10;
        return this;
    }
}
