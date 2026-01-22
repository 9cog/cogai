package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: iji  reason: default package */
/* loaded from: classes.dex */
public final class iji {
    public String a;
    public int b;
    public lgq c;
    public byte d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public iji() {
    }

    public final ijj a() {
        String str;
        Object obj = this.e;
        if (obj != null) {
            this.f = ((lgu) obj).b();
        } else if (this.f == null) {
            this.f = lmh.a;
        }
        Object obj2 = this.g;
        if (obj2 != null) {
            this.h = ((lgu) obj2).b();
        } else if (this.h == null) {
            this.h = lmh.a;
        }
        if (this.d == 1 && (str = this.a) != null && this.c != null) {
            ihw ihwVar = new ihw(str, this.b, (lgy) this.f, (lgy) this.h);
            iln.e(ihwVar.a);
            ina.s("version", ihwVar.b);
            return ihwVar;
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" name");
        }
        if (this.d == 0) {
            sb.append(" version");
        }
        if (this.c == null) {
            sb.append(" indexSpecs");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Map, java.lang.Object] */
    public final void b(ino inoVar) {
        if (this.g == null) {
            if (this.h == null) {
                this.g = new lgu();
            } else {
                lgu lguVar = new lgu();
                this.g = lguVar;
                lguVar.f(this.h);
                this.h = null;
            }
        }
        ((lgu) this.g).h(inoVar.i(), inoVar);
    }

    public final void c(lgq lgqVar) {
        if (lgqVar != null) {
            this.c = lgqVar;
            return;
        }
        throw new NullPointerException("Null indexSpecs");
    }

    public final void d(String str) {
        if (str != null) {
            this.a = str;
            return;
        }
        throw new NullPointerException("Null name");
    }

    public final void e(int i) {
        this.b = i;
        this.d = (byte) 1;
    }

    public final void f(mmm mmmVar) {
        if (mmmVar != null) {
            this.e = mmmVar;
            return;
        }
        throw new NullPointerException("Null customDownloaderMetadata");
    }

    public final void g(hxp hxpVar) {
        if (hxpVar != null) {
            this.g = hxpVar;
            return;
        }
        throw new NullPointerException("Null downloadConstraints");
    }

    public final void h(lgq lgqVar) {
        if (lgqVar != null) {
            this.c = lgqVar;
            return;
        }
        throw new NullPointerException("Null extraHttpHeaders");
    }

    public final void i(int i) {
        this.b = i;
        this.d = (byte) 1;
    }

    public final bpc j() {
        lgq lgqVar;
        String str;
        Object obj;
        if (this.d == 1 && (lgqVar = this.c) != null && (str = this.a) != null && (obj = this.f) != null) {
            return new bpc(lgqVar, (bpj) this.g, (lgq) this.h, this.b, str, this.e, (Bundle) obj);
        }
        StringBuilder sb = new StringBuilder();
        if (this.c == null) {
            sb.append(" messages");
        }
        if (this.d == 0) {
            sb.append(" maxSuggestions");
        }
        if (this.a == null) {
            sb.append(" callingPackageName");
        }
        if (this.f == null) {
            sb.append(" extras");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void k(String str) {
        if (str != null) {
            this.a = str;
            return;
        }
        throw new NullPointerException("Null callingPackageName");
    }

    public final void l(Bundle bundle) {
        if (bundle != null) {
            this.f = bundle;
            return;
        }
        throw new NullPointerException("Null extras");
    }

    public final void m(int i) {
        this.b = i;
        this.d = (byte) 1;
    }

    public final void n(lgq lgqVar) {
        if (lgqVar != null) {
            this.c = lgqVar;
            return;
        }
        throw new NullPointerException("Null messages");
    }

    public iji(byte[] bArr, byte[] bArr2) {
        this.h = kyi.a;
    }
}
