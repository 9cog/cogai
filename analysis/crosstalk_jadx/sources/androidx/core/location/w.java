package androidx.core.location;

import android.annotation.NonNull;
import android.annotation.SuppressLint;
import android.location.LocationRequest;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    final int f3448a;

    /* renamed from: b  reason: collision with root package name */
    final long f3449b;

    /* renamed from: c  reason: collision with root package name */
    final long f3450c;

    /* renamed from: d  reason: collision with root package name */
    final long f3451d;

    /* renamed from: e  reason: collision with root package name */
    final int f3452e;

    /* renamed from: f  reason: collision with root package name */
    final float f3453f;

    /* renamed from: g  reason: collision with root package name */
    final long f3454g;

    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static Class<?> f3455a;

        /* renamed from: b  reason: collision with root package name */
        private static Method f3456b;

        /* renamed from: c  reason: collision with root package name */
        private static Method f3457c;

        /* renamed from: d  reason: collision with root package name */
        private static Method f3458d;

        /* renamed from: e  reason: collision with root package name */
        private static Method f3459e;

        /* renamed from: f  reason: collision with root package name */
        private static Method f3460f;

        @SuppressLint({"BanUncheckedReflection"})
        public static Object a(w wVar, String str) {
            try {
                if (f3455a == null) {
                    f3455a = Class.forName("android.location.LocationRequest");
                }
                if (f3456b == null) {
                    Method declaredMethod = f3455a.getDeclaredMethod("createFromDeprecatedProvider", String.class, Long.TYPE, Float.TYPE, Boolean.TYPE);
                    f3456b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                Object invoke = f3456b.invoke(null, str, Long.valueOf(wVar.b()), Float.valueOf(wVar.e()), Boolean.FALSE);
                if (invoke == null) {
                    return null;
                }
                if (f3457c == null) {
                    Method declaredMethod2 = f3455a.getDeclaredMethod("setQuality", Integer.TYPE);
                    f3457c = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                f3457c.invoke(invoke, Integer.valueOf(wVar.g()));
                if (f3458d == null) {
                    Method declaredMethod3 = f3455a.getDeclaredMethod("setFastestInterval", Long.TYPE);
                    f3458d = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                f3458d.invoke(invoke, Long.valueOf(wVar.f()));
                if (wVar.d() < Integer.MAX_VALUE) {
                    if (f3459e == null) {
                        Method declaredMethod4 = f3455a.getDeclaredMethod("setNumUpdates", Integer.TYPE);
                        f3459e = declaredMethod4;
                        declaredMethod4.setAccessible(true);
                    }
                    f3459e.invoke(invoke, Integer.valueOf(wVar.d()));
                }
                if (wVar.a() < Long.MAX_VALUE) {
                    if (f3460f == null) {
                        Method declaredMethod5 = f3455a.getDeclaredMethod("setExpireIn", Long.TYPE);
                        f3460f = declaredMethod5;
                        declaredMethod5.setAccessible(true);
                    }
                    f3460f.invoke(invoke, Long.valueOf(wVar.a()));
                }
                return invoke;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {
        /* JADX WARN: Type inference failed for: r0v0, types: [android.location.LocationRequest$Builder] */
        public static LocationRequest a(w wVar) {
            return new Object(wVar.b()) { // from class: android.location.LocationRequest.Builder
                static {
                    throw new NoClassDefFoundError();
                }

                @NonNull
                public native /* synthetic */ LocationRequest build();

                @NonNull
                public native /* synthetic */ Builder setDurationMillis(long j10);

                @NonNull
                public native /* synthetic */ Builder setMaxUpdateDelayMillis(long j10);

                @NonNull
                public native /* synthetic */ Builder setMaxUpdates(int i10);

                @NonNull
                public native /* synthetic */ Builder setMinUpdateDistanceMeters(float f10);

                @NonNull
                public native /* synthetic */ Builder setMinUpdateIntervalMillis(long j10);

                @NonNull
                public native /* synthetic */ Builder setQuality(int i10);
            }.setQuality(wVar.g()).setMinUpdateIntervalMillis(wVar.f()).setDurationMillis(wVar.a()).setMaxUpdates(wVar.d()).setMinUpdateDistanceMeters(wVar.e()).setMaxUpdateDelayMillis(wVar.c()).build();
        }
    }

    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private long f3461a;

        /* renamed from: b  reason: collision with root package name */
        private int f3462b;

        /* renamed from: c  reason: collision with root package name */
        private long f3463c;

        /* renamed from: d  reason: collision with root package name */
        private int f3464d;

        /* renamed from: e  reason: collision with root package name */
        private long f3465e;

        /* renamed from: f  reason: collision with root package name */
        private float f3466f;

        /* renamed from: g  reason: collision with root package name */
        private long f3467g;

        public c(long j10) {
            b(j10);
            this.f3462b = 102;
            this.f3463c = Long.MAX_VALUE;
            this.f3464d = Integer.MAX_VALUE;
            this.f3465e = -1L;
            this.f3466f = 0.0f;
            this.f3467g = 0L;
        }

        public w a() {
            w0.h.n((this.f3461a == Long.MAX_VALUE && this.f3465e == -1) ? false : true, "passive location requests must have an explicit minimum update interval");
            long j10 = this.f3461a;
            return new w(j10, this.f3462b, this.f3463c, this.f3464d, Math.min(this.f3465e, j10), this.f3466f, this.f3467g);
        }

        public c b(long j10) {
            this.f3461a = w0.h.g(j10, 0L, Long.MAX_VALUE, "intervalMillis");
            return this;
        }

        public c c(float f10) {
            this.f3466f = f10;
            this.f3466f = w0.h.e(f10, 0.0f, Float.MAX_VALUE, "minUpdateDistanceMeters");
            return this;
        }

        public c d(long j10) {
            this.f3465e = w0.h.g(j10, 0L, Long.MAX_VALUE, "minUpdateIntervalMillis");
            return this;
        }

        public c e(int i10) {
            w0.h.c(i10 == 104 || i10 == 102 || i10 == 100, "quality must be a defined QUALITY constant, not %d", Integer.valueOf(i10));
            this.f3462b = i10;
            return this;
        }
    }

    w(long j10, int i10, long j11, int i11, long j12, float f10, long j13) {
        this.f3449b = j10;
        this.f3448a = i10;
        this.f3450c = j12;
        this.f3451d = j11;
        this.f3452e = i11;
        this.f3453f = f10;
        this.f3454g = j13;
    }

    public long a() {
        return this.f3451d;
    }

    public long b() {
        return this.f3449b;
    }

    public long c() {
        return this.f3454g;
    }

    public int d() {
        return this.f3452e;
    }

    public float e() {
        return this.f3453f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            return this.f3448a == wVar.f3448a && this.f3449b == wVar.f3449b && this.f3450c == wVar.f3450c && this.f3451d == wVar.f3451d && this.f3452e == wVar.f3452e && Float.compare(wVar.f3453f, this.f3453f) == 0 && this.f3454g == wVar.f3454g;
        }
        return false;
    }

    public long f() {
        long j10 = this.f3450c;
        return j10 == -1 ? this.f3449b : j10;
    }

    public int g() {
        return this.f3448a;
    }

    public LocationRequest h() {
        return b.a(this);
    }

    public int hashCode() {
        long j10 = this.f3449b;
        long j11 = this.f3450c;
        return (((this.f3448a * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + ((int) (j11 ^ (j11 >>> 32)));
    }

    @SuppressLint({"NewApi"})
    public LocationRequest i(String str) {
        return Build.VERSION.SDK_INT >= 31 ? h() : (LocationRequest) a.a(this, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String str;
        long j10;
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        if (this.f3449b != Long.MAX_VALUE) {
            sb.append("@");
            w0.k.b(this.f3449b, sb);
            int i10 = this.f3448a;
            if (i10 == 100) {
                str = " HIGH_ACCURACY";
            } else if (i10 != 102) {
                if (i10 == 104) {
                    str = " LOW_POWER";
                }
                if (this.f3451d != Long.MAX_VALUE) {
                    sb.append(", duration=");
                    w0.k.b(this.f3451d, sb);
                }
                if (this.f3452e != Integer.MAX_VALUE) {
                    sb.append(", maxUpdates=");
                    sb.append(this.f3452e);
                }
                j10 = this.f3450c;
                if (j10 != -1 && j10 < this.f3449b) {
                    sb.append(", minUpdateInterval=");
                    w0.k.b(this.f3450c, sb);
                }
                if (this.f3453f > 0.0d) {
                    sb.append(", minUpdateDistance=");
                    sb.append(this.f3453f);
                }
                if (this.f3454g / 2 > this.f3449b) {
                    sb.append(", maxUpdateDelay=");
                    w0.k.b(this.f3454g, sb);
                }
                sb.append(']');
                return sb.toString();
            } else {
                str = " BALANCED";
            }
        } else {
            str = "PASSIVE";
        }
        sb.append(str);
        if (this.f3451d != Long.MAX_VALUE) {
        }
        if (this.f3452e != Integer.MAX_VALUE) {
        }
        j10 = this.f3450c;
        if (j10 != -1) {
            sb.append(", minUpdateInterval=");
            w0.k.b(this.f3450c, sb);
        }
        if (this.f3453f > 0.0d) {
        }
        if (this.f3454g / 2 > this.f3449b) {
        }
        sb.append(']');
        return sb.toString();
    }
}
