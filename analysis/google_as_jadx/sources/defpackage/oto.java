package defpackage;

import android.app.PendingIntent;
import android.app.Person;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import j$.time.ZonedDateTime;
import j$.util.DesugarCollections;
import j$.util.Optional;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: oto  reason: default package */
/* loaded from: classes.dex */
public final class oto {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public oto(bpy bpyVar) {
        this.c = bpyVar.a;
        this.a = bpyVar.b;
        this.d = bpyVar.c;
        this.e = bpyVar.d;
        this.b = bpyVar.e;
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.Map, java.lang.Object] */
    public final otp a() {
        Map unmodifiableMap;
        Object obj = this.a;
        if (obj != null) {
            Object obj2 = this.b;
            oth T = ((ftc) this.e).T();
            Object obj3 = this.c;
            ?? r9 = this.d;
            byte[] bArr = oty.a;
            ogo.e(r9, "<this>");
            if (r9.isEmpty()) {
                unmodifiableMap = odd.a;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(new LinkedHashMap((Map) r9));
                ogo.b(unmodifiableMap);
            }
            return new otp((otj) obj, (String) obj2, T, (otq) obj3, unmodifiableMap);
        }
        throw new IllegalStateException("url == null");
    }

    public final void b(String str, String str2) {
        ogo.e(str2, "value");
        ((ftc) this.e).V(str, str2);
    }

    public final void c(String str, otq otqVar) {
        ogo.e(str, "method");
        if (str.length() > 0) {
            if (otqVar == null) {
                ogo.e(str, "method");
                if (ogo.i(str, "POST") || ogo.i(str, "PUT") || ogo.i(str, "PATCH") || ogo.i(str, "PROPPATCH") || ogo.i(str, "REPORT")) {
                    throw new IllegalArgumentException(a.am(str, "method ", " must have a request body."));
                }
            } else if (!nxl.F(str)) {
                throw new IllegalArgumentException(a.am(str, "method ", " must not have a request body."));
            }
            this.b = str;
            this.c = otqVar;
            return;
        }
        throw new IllegalArgumentException("method.isEmpty() == true");
    }

    public final void d(String str) {
        ((ftc) this.e).X(str);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ivr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, mar] */
    public final iuh e() {
        ?? r3;
        Object obj;
        Object obj2;
        ?? r1 = this.e;
        if (r1 != 0 && (r3 = this.b) != 0 && (obj = this.d) != null && (obj2 = this.a) != null) {
            return new iuh(r1, (ivc) this.c, r3, (iri) obj, (idq) obj2);
        }
        StringBuilder sb = new StringBuilder();
        if (this.e == null) {
            sb.append(" scheduler");
        }
        if (this.b == null) {
            sb.append(" controlExecutor");
        }
        if (this.d == null) {
            sb.append(" downloadFetcher");
        }
        if (this.a == null) {
            sb.append(" downloadQueue");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void f(mar marVar) {
        if (marVar != null) {
            this.b = marVar;
            return;
        }
        throw new NullPointerException("Null controlExecutor");
    }

    public final void g(ivr ivrVar) {
        if (ivrVar != null) {
            this.e = ivrVar;
            return;
        }
        throw new NullPointerException("Null scheduler");
    }

    public final fps h() {
        if (((Optional) this.b).isPresent() && ((Optional) this.c).isPresent()) {
            throw new IllegalStateException("Invalid - Intent and PendingIntent cannot be defined at the same suggestion.");
        }
        if (((Optional) this.b).isEmpty() && ((Optional) this.c).isEmpty()) {
            throw new IllegalStateException("Invalid - Need Intent or PendingIntent defined.");
        }
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        Optional optional = (Optional) obj3;
        Optional optional2 = (Optional) obj2;
        return new fpl((Optional) obj, optional2, optional, (Optional) this.e, (Optional) this.a);
    }

    public final void i(Drawable drawable) {
        this.d = Optional.ofNullable(drawable);
    }

    public final void j(Intent intent) {
        this.c = Optional.of(intent);
    }

    public final void k(PendingIntent pendingIntent) {
        this.b = Optional.of(pendingIntent);
    }

    public final cnr l() {
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.a;
        Optional optional = (Optional) obj3;
        Optional optional2 = (Optional) obj2;
        return new cnr((Optional) obj, optional2, optional, (Optional) this.e, (Optional) this.b);
    }

    public final void m(Optional optional) {
        if (optional != null) {
            this.b = optional;
            return;
        }
        throw new NullPointerException("Null downloadMode");
    }

    public final void n(Optional optional) {
        if (optional != null) {
            this.d = optional;
            return;
        }
        throw new NullPointerException("Null durationMillis");
    }

    public final void o(Optional optional) {
        if (optional != null) {
            this.c = optional;
            return;
        }
        throw new NullPointerException("Null locale");
    }

    public final void p(Optional optional) {
        if (optional != null) {
            this.e = optional;
            return;
        }
        throw new NullPointerException("Null modelDownloadSource");
    }

    public final cao q() {
        Object obj;
        Object obj2 = this.d;
        if (obj2 != null) {
            this.a = ((lgl) obj2).f();
        } else if (this.a == null) {
            int i = lgq.d;
            this.a = lmc.a;
        }
        Object obj3 = this.b;
        if (obj3 != null && (obj = this.e) != null) {
            return new cao((boq) obj3, (String) obj, (lgq) this.a, (Optional) this.c);
        }
        StringBuilder sb = new StringBuilder();
        if (this.b == null) {
            sb.append(" targetSlot");
        }
        if (this.e == null) {
            sb.append(" autofillId");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void r(cav cavVar) {
        if (this.d == null) {
            int i = lgq.d;
            this.d = new lgl();
        }
        ((lgl) this.d).h(cavVar);
    }

    public final void s(bys bysVar) {
        this.c = Optional.of(bysVar);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.CharSequence, java.lang.Object] */
    public final bpy t() {
        Object obj;
        Object obj2;
        Object obj3 = this.a;
        if (obj3 != null && (obj = this.d) != null && (obj2 = this.b) != null) {
            return new bpy(this.c, (lgq) obj3, (lgq) obj, this.e, (Bundle) obj2);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" links");
        }
        if (this.d == null) {
            sb.append(" hiddenLinks");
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

    public final void v(lgq lgqVar) {
        if (lgqVar != null) {
            this.a = lgqVar;
            return;
        }
        throw new NullPointerException("Null links");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.CharSequence, java.lang.Object] */
    public final bpl w() {
        if (this.d != null) {
            ?? r2 = this.c;
            Object obj = this.b;
            Object obj2 = this.a;
            ZonedDateTime zonedDateTime = (ZonedDateTime) obj2;
            return new bpl(r2, (Person) obj, zonedDateTime, (Bundle) this.d, this.e);
        }
        throw new IllegalStateException("Missing required properties: extras");
    }

    public final void x(Bundle bundle) {
        if (bundle != null) {
            this.d = bundle;
            return;
        }
        throw new NullPointerException("Null extras");
    }

    public oto(byte[] bArr) {
    }

    public oto() {
        this.d = new LinkedHashMap();
        this.b = "GET";
        this.e = new ftc(null, null);
    }

    public oto(byte[] bArr, byte[] bArr2, char[] cArr) {
        this.c = Optional.empty();
    }

    public oto(byte[] bArr, char[] cArr) {
        this.d = Optional.empty();
        this.c = Optional.empty();
        this.a = Optional.empty();
        this.e = Optional.empty();
        this.b = Optional.empty();
    }

    public oto(otp otpVar) {
        Object H;
        this.d = new LinkedHashMap();
        this.a = otpVar.a;
        this.b = otpVar.b;
        this.c = otpVar.d;
        if (otpVar.e.isEmpty()) {
            H = new LinkedHashMap();
        } else {
            H = obr.H(otpVar.e);
        }
        this.d = H;
        this.e = otpVar.c.e();
    }

    public oto(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        this.c = Optional.empty();
        this.b = Optional.empty();
        this.d = Optional.empty();
        this.e = Optional.empty();
        this.a = Optional.empty();
    }
}
