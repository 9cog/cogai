package defpackage;

import android.net.Uri;
/* compiled from: PG */
/* renamed from: jzj  reason: default package */
/* loaded from: classes.dex */
public final class jzj {
    public kzi a;
    public boolean b;
    public byte c;
    public Object d;
    public Object e;
    public Object f;
    private Object g;
    private Object h;

    public jzj() {
        throw null;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [mpk, java.lang.Object] */
    public final jzk a() {
        Object obj;
        ?? r3;
        Object obj2;
        Object obj3 = this.h;
        if (obj3 != null) {
            this.e = ((lgl) obj3).f();
        } else if (this.e == null) {
            int i = lgq.d;
            this.e = lmc.a;
        }
        if (this.c == 3 && (obj = this.g) != null && (r3 = this.d) != 0 && (obj2 = this.f) != null) {
            return new jzk((Uri) obj, r3, this.a, (lgq) this.e, (hfc) obj2, this.b);
        }
        StringBuilder sb = new StringBuilder();
        if (this.g == null) {
            sb.append(" uri");
        }
        if (this.d == null) {
            sb.append(" schema");
        }
        if (this.f == null) {
            sb.append(" variantConfig");
        }
        if ((this.c & 1) == 0) {
            sb.append(" useGeneratedExtensionRegistry");
        }
        if ((this.c & 2) == 0) {
            sb.append(" enableTracing");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.lang.Iterable] */
    public final void b(kac kacVar) {
        if (this.h == null) {
            if (this.e == null) {
                int i = lgq.d;
                this.h = new lgl();
            } else {
                int i2 = lgq.d;
                lgl lglVar = new lgl();
                this.h = lglVar;
                lglVar.i(this.e);
                this.e = null;
            }
        }
        ((lgl) this.h).h(kacVar);
    }

    public final void c() {
        this.c = (byte) (this.c | 2);
    }

    public final void d(mpk mpkVar) {
        if (mpkVar != null) {
            this.d = mpkVar;
            return;
        }
        throw new NullPointerException("Null schema");
    }

    public final void e(Uri uri) {
        if (uri != null) {
            this.g = uri;
            return;
        }
        throw new NullPointerException("Null uri");
    }

    public final void f(boolean z) {
        this.b = z;
        this.c = (byte) (this.c | 1);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final jjb g() {
        if (this.h == null) {
            this.h = lmi.a;
        }
        if (this.c == 3 && this.e != null && this.d != null) {
            boolean z = this.b;
            Object obj = this.e;
            Object obj2 = this.g;
            kzi kziVar = (kzi) obj2;
            return new jjb(z, (String) obj, kziVar, this.a, (lhz) this.h, this.d, (kzi) this.f);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.c & 1) == 0) {
            sb.append(" dumpable");
        }
        if (this.e == null) {
            sb.append(" loggerName");
        }
        if ((this.c & 2) == 0) {
            sb.append(" enableTikTokIntegration");
        }
        if (this.d == null) {
            sb.append(" listenerExecutor");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public jzj(byte[] bArr) {
        this.a = kyi.a;
    }

    public jzj(byte[] bArr, byte[] bArr2) {
        kyi kyiVar = kyi.a;
        this.g = kyiVar;
        this.a = kyiVar;
        this.f = kyiVar;
    }
}
