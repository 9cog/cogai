package defpackage;

import android.os.Bundle;
import j$.time.Duration;
import j$.util.Optional;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: nqj  reason: default package */
/* loaded from: classes.dex */
public final class nqj {
    public Object a;
    public Object b;
    public Object c;

    public nqj() {
    }

    public final njh a() {
        Object obj = this.b;
        return new njh((nkh) obj, (nfs) this.c, (nje) this.a);
    }

    public final void b(nkh nkhVar) {
        a.x(nkhVar, "StatusOr addresses cannot be null.");
        this.b = nkhVar;
    }

    public final void c(String str, Object... objArr) {
        this.a = String.format(Locale.US, str, objArr);
    }

    public final kbm d() {
        Object obj;
        Object obj2;
        Object obj3 = this.b;
        if (obj3 != null && (obj = this.a) != null && (obj2 = this.c) != null) {
            return new kbm((String) obj3, (String) obj, (kbt) obj2);
        }
        StringBuilder sb = new StringBuilder();
        if (this.b == null) {
            sb.append(" sessionId");
        }
        if (this.a == null) {
            sb.append(" triggerId");
        }
        if (this.c == null) {
            sb.append(" surveyStyle");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void e(String str) {
        if (str != null) {
            this.b = str;
            return;
        }
        throw new NullPointerException("Null sessionId");
    }

    public final void f(kbt kbtVar) {
        if (kbtVar != null) {
            this.c = kbtVar;
            return;
        }
        throw new NullPointerException("Null surveyStyle");
    }

    public final void g(String str) {
        if (str != null) {
            this.a = str;
            return;
        }
        throw new NullPointerException("Null triggerId");
    }

    public final gvq h() {
        if (this.a != null) {
            Object obj = this.c;
            return new gvq((Optional) obj, (String) this.a, (Optional) this.b);
        }
        throw new IllegalStateException("Missing required properties: value");
    }

    public final void i(Optional optional) {
        if (optional != null) {
            this.c = optional;
            return;
        }
        throw new NullPointerException("Null node");
    }

    public final void j(Optional optional) {
        if (optional != null) {
            this.b = optional;
            return;
        }
        throw new NullPointerException("Null normalizedBoundingBox");
    }

    public final void k(String str) {
        if (str != null) {
            this.a = str;
            return;
        }
        throw new NullPointerException("Null value");
    }

    public final der l() {
        Object obj = this.c;
        if (obj != null) {
            der derVar = new der((deq) obj, (Optional) this.b, (Optional) this.a);
            boolean z = true;
            if (derVar.b.isPresent()) {
                hgz.aq(!((Duration) derVar.b.get()).isNegative(), "Duration (%s) should be non-negative", derVar.b);
            }
            hgz.am(derVar.c.isPresent());
            int intValue = ((Integer) derVar.c.get()).intValue();
            if (intValue < 0 || intValue > 100) {
                z = false;
            }
            hgz.ao(z, "progress (%s) should be in the range of [0..100]", intValue);
            return derVar;
        }
        throw new IllegalStateException("Missing required properties: request");
    }

    public final void m(Integer num) {
        this.a = Optional.of(num);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.lang.AutoCloseable] */
    public final bri n() {
        Object obj;
        Object obj2 = this.c;
        if (obj2 != null && (obj = this.b) != null) {
            return new bri((lgq) obj2, (ecm) obj, this.a);
        }
        StringBuilder sb = new StringBuilder();
        if (this.c == null) {
            sb.append(" annotatorSpecs");
        }
        if (this.b == null) {
            sb.append(" allowlistSpec");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void o(ecm ecmVar) {
        if (ecmVar != null) {
            this.b = ecmVar;
            return;
        }
        throw new NullPointerException("Null allowlistSpec");
    }

    public final void p(List list) {
        this.c = lgq.j(list);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [bre, java.lang.Object] */
    public final brg q() {
        Object obj;
        Object obj2;
        ?? r0 = this.c;
        if (r0 != 0 && (obj = this.b) != null && (obj2 = this.a) != null) {
            return new brh(r0, (bql) obj, (brf) obj2);
        }
        StringBuilder sb = new StringBuilder();
        if (this.c == null) {
            sb.append(" annotator");
        }
        if (this.b == null) {
            sb.append(" trigger");
        }
        if (this.a == null) {
            sb.append(" outputs");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void r(bre breVar) {
        if (breVar != null) {
            this.c = breVar;
            return;
        }
        throw new NullPointerException("Null annotator");
    }

    public final void s(brf brfVar) {
        if (brfVar != null) {
            this.a = brfVar;
            return;
        }
        throw new NullPointerException("Null outputs");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.CharSequence, java.lang.Object] */
    public final bpr t() {
        Object obj;
        ?? r0 = this.c;
        if (r0 != 0 && (obj = this.b) != null) {
            return new bpr(r0, this.a, (Bundle) obj);
        }
        StringBuilder sb = new StringBuilder();
        if (this.c == null) {
            sb.append(" text");
        }
        if (this.b == null) {
            sb.append(" extras");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void u(Bundle bundle) {
        if (bundle != null) {
            this.b = bundle;
            return;
        }
        throw new NullPointerException("Null extras");
    }

    public final void v(CharSequence charSequence) {
        if (charSequence != null) {
            this.c = charSequence;
            return;
        }
        throw new NullPointerException("Null text");
    }

    public final bol w() {
        Object obj = this.b;
        if (obj != null) {
            this.c = ((lgu) obj).b();
        } else if (this.c == null) {
            this.c = lmh.a;
        }
        return new bnw((Optional) this.a, (lgy) this.c);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Map, java.lang.Object] */
    public final lgu x() {
        if (this.b == null) {
            if (this.c == null) {
                this.b = new lgu();
            } else {
                lgu lguVar = new lgu();
                this.b = lguVar;
                lguVar.f(this.c);
                this.c = null;
            }
        }
        return (lgu) this.b;
    }

    public final void y(boa boaVar, boh bohVar) {
        x().h(boaVar, bohVar);
    }

    public final void z(Optional optional) {
        if (optional != null) {
            this.a = optional;
            return;
        }
        throw new NullPointerException("Null obscuredLogString");
    }

    public nqj(byte[] bArr, char[] cArr) {
        this.a = null;
    }

    public nqj(byte[] bArr) {
        this.b = new nkh(null, Collections.emptyList());
        this.c = nfs.a;
    }

    public nqj(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.a = Optional.empty();
    }

    public nqj(bol bolVar) {
        this.a = Optional.empty();
        bnw bnwVar = (bnw) bolVar;
        this.a = bnwVar.a;
        this.c = bnwVar.b;
    }

    public nqj(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        this.b = Optional.empty();
        this.a = Optional.empty();
    }

    public nqj(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.c = Optional.empty();
        this.b = Optional.empty();
    }
}
