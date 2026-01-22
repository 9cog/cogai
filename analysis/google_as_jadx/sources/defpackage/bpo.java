package defpackage;

import android.os.Bundle;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: bpo  reason: default package */
/* loaded from: classes.dex */
public final class bpo {
    public Object a;
    public Object b;
    private String c;
    private Object d;
    private Object e;
    private Object f;

    public bpo() {
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.CharSequence, java.lang.Object] */
    public final bpp a() {
        Object obj;
        Object obj2;
        String str;
        Object obj3 = this.d;
        if (obj3 != null && (obj = this.e) != null && (obj2 = this.f) != null && (str = this.c) != null) {
            return new bpp(this.b, (Bundle) obj3, (lgq) obj, (lgq) obj2, str, this.a);
        }
        StringBuilder sb = new StringBuilder();
        if (this.d == null) {
            sb.append(" extras");
        }
        if (this.e == null) {
            sb.append(" actions");
        }
        if (this.f == null) {
            sb.append(" entityConfidence");
        }
        if (this.c == null) {
            sb.append(" id");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(lgq lgqVar) {
        if (lgqVar != null) {
            this.e = lgqVar;
            return;
        }
        throw new NullPointerException("Null actions");
    }

    public final void c(lgq lgqVar) {
        if (lgqVar != null) {
            this.f = lgqVar;
            return;
        }
        throw new NullPointerException("Null entityConfidence");
    }

    public final void d(Bundle bundle) {
        if (bundle != null) {
            this.d = bundle;
            return;
        }
        throw new NullPointerException("Null extras");
    }

    public final void e(String str) {
        if (str != null) {
            this.c = str;
            return;
        }
        throw new NullPointerException("Null id");
    }

    public final bnz f() {
        String str;
        Object obj = this.a;
        if (obj != null && (str = this.c) != null) {
            Object obj2 = this.d;
            Object obj3 = this.f;
            Optional optional = (Optional) obj3;
            String str2 = (String) obj;
            bnz bnzVar = new bnz(str2, str, (Optional) obj2, optional, (Optional) this.e, (Optional) this.b);
            bnzVar.c.isPresent();
            return bnzVar;
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" name");
        }
        if (this.c == null) {
            sb.append(" type");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void g(String str) {
        if (str != null) {
            this.a = str;
            return;
        }
        throw new NullPointerException("Null name");
    }

    public final void h(String str) {
        if (str != null) {
            this.c = str;
            return;
        }
        throw new NullPointerException("Null type");
    }

    public bpo(byte[] bArr, byte[] bArr2) {
        this.d = Optional.empty();
        this.f = Optional.empty();
        this.e = Optional.empty();
        this.b = Optional.empty();
    }
}
