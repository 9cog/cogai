package j2;

import j2.l;
import java.util.Arrays;
/* loaded from: classes.dex */
final class f extends l {

    /* renamed from: a  reason: collision with root package name */
    private final long f10890a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f10891b;

    /* renamed from: c  reason: collision with root package name */
    private final long f10892c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f10893d;

    /* renamed from: e  reason: collision with root package name */
    private final String f10894e;

    /* renamed from: f  reason: collision with root package name */
    private final long f10895f;

    /* renamed from: g  reason: collision with root package name */
    private final o f10896g;

    /* loaded from: classes.dex */
    static final class b extends l.a {

        /* renamed from: a  reason: collision with root package name */
        private Long f10897a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f10898b;

        /* renamed from: c  reason: collision with root package name */
        private Long f10899c;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f10900d;

        /* renamed from: e  reason: collision with root package name */
        private String f10901e;

        /* renamed from: f  reason: collision with root package name */
        private Long f10902f;

        /* renamed from: g  reason: collision with root package name */
        private o f10903g;

        @Override // j2.l.a
        public l a() {
            String str = "";
            if (this.f10897a == null) {
                str = " eventTimeMs";
            }
            if (this.f10899c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f10902f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new f(this.f10897a.longValue(), this.f10898b, this.f10899c.longValue(), this.f10900d, this.f10901e, this.f10902f.longValue(), this.f10903g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // j2.l.a
        public l.a b(Integer num) {
            this.f10898b = num;
            return this;
        }

        @Override // j2.l.a
        public l.a c(long j10) {
            this.f10897a = Long.valueOf(j10);
            return this;
        }

        @Override // j2.l.a
        public l.a d(long j10) {
            this.f10899c = Long.valueOf(j10);
            return this;
        }

        @Override // j2.l.a
        public l.a e(o oVar) {
            this.f10903g = oVar;
            return this;
        }

        @Override // j2.l.a
        l.a f(byte[] bArr) {
            this.f10900d = bArr;
            return this;
        }

        @Override // j2.l.a
        l.a g(String str) {
            this.f10901e = str;
            return this;
        }

        @Override // j2.l.a
        public l.a h(long j10) {
            this.f10902f = Long.valueOf(j10);
            return this;
        }
    }

    private f(long j10, Integer num, long j11, byte[] bArr, String str, long j12, o oVar) {
        this.f10890a = j10;
        this.f10891b = num;
        this.f10892c = j11;
        this.f10893d = bArr;
        this.f10894e = str;
        this.f10895f = j12;
        this.f10896g = oVar;
    }

    @Override // j2.l
    public Integer b() {
        return this.f10891b;
    }

    @Override // j2.l
    public long c() {
        return this.f10890a;
    }

    @Override // j2.l
    public long d() {
        return this.f10892c;
    }

    @Override // j2.l
    public o e() {
        return this.f10896g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f10890a == lVar.c() && ((num = this.f10891b) != null ? num.equals(lVar.b()) : lVar.b() == null) && this.f10892c == lVar.d()) {
                if (Arrays.equals(this.f10893d, lVar instanceof f ? ((f) lVar).f10893d : lVar.f()) && ((str = this.f10894e) != null ? str.equals(lVar.g()) : lVar.g() == null) && this.f10895f == lVar.h()) {
                    o oVar = this.f10896g;
                    o e10 = lVar.e();
                    if (oVar == null) {
                        if (e10 == null) {
                            return true;
                        }
                    } else if (oVar.equals(e10)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    @Override // j2.l
    public byte[] f() {
        return this.f10893d;
    }

    @Override // j2.l
    public String g() {
        return this.f10894e;
    }

    @Override // j2.l
    public long h() {
        return this.f10895f;
    }

    public int hashCode() {
        long j10 = this.f10890a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f10891b;
        int hashCode = num == null ? 0 : num.hashCode();
        long j11 = this.f10892c;
        int hashCode2 = (((((i10 ^ hashCode) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f10893d)) * 1000003;
        String str = this.f10894e;
        int hashCode3 = str == null ? 0 : str.hashCode();
        long j12 = this.f10895f;
        int i11 = (((hashCode2 ^ hashCode3) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        o oVar = this.f10896g;
        return i11 ^ (oVar != null ? oVar.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f10890a + ", eventCode=" + this.f10891b + ", eventUptimeMs=" + this.f10892c + ", sourceExtension=" + Arrays.toString(this.f10893d) + ", sourceExtensionJsonProto3=" + this.f10894e + ", timezoneOffsetSeconds=" + this.f10895f + ", networkConnectionInfo=" + this.f10896g + "}";
    }
}
