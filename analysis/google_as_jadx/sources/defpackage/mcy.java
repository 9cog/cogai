package defpackage;

import j$.util.Objects;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: mcy  reason: default package */
/* loaded from: classes.dex */
public final class mcy implements Closeable, Flushable {
    private static final Pattern c = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    private static final String[] d = new String[128];
    private static final String[] e;
    public final Writer a;
    public mcl b;
    private int[] f = new int[32];
    private int g = 0;
    private final mce h;
    private final String i;
    private String j;
    private final boolean k;
    private String l;

    static {
        for (int i = 0; i <= 31; i++) {
            d[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = d;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        e = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public mcy(Writer writer) {
        boolean z = false;
        p(6);
        this.b = mcl.LEGACY_STRICT;
        this.a = (Writer) Objects.requireNonNull(writer, "out == null");
        mce mceVar = (mce) Objects.requireNonNull(mce.a);
        this.h = mceVar;
        this.j = ",";
        if (mceVar.d) {
            this.i = ": ";
            if (mceVar.b.isEmpty()) {
                this.j = ", ";
            }
        } else {
            this.i = ":";
        }
        if (mceVar.b.isEmpty() && mceVar.c.isEmpty()) {
            z = true;
        }
        this.k = z;
    }

    private final int n() {
        int i = this.g;
        if (i != 0) {
            return this.f[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private final void o() {
        if (!this.k) {
            this.a.write(this.h.b);
            int i = this.g;
            for (int i2 = 1; i2 < i; i2++) {
                this.a.write(this.h.c);
            }
        }
    }

    private final void p(int i) {
        int i2 = this.g;
        int[] iArr = this.f;
        if (i2 == iArr.length) {
            this.f = Arrays.copyOf(iArr, i2 + i2);
        }
        int[] iArr2 = this.f;
        int i3 = this.g;
        this.g = i3 + 1;
        iArr2[i3] = i;
    }

    private final void q(int i) {
        this.f[this.g - 1] = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void r(String str) {
        String str2;
        Writer writer = this.a;
        String[] strArr = d;
        writer.write(34);
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            char charAt = str.charAt(i);
            if (charAt < 128) {
                str2 = strArr[charAt];
                if (str2 == null) {
                    i = i3;
                }
                if (i2 < i) {
                    this.a.write(str, i2, i - i2);
                }
                this.a.write(str2);
                i2 = i3;
                i = i3;
            } else {
                if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                } else {
                    i = i3;
                }
                if (i2 < i) {
                }
                this.a.write(str2);
                i2 = i3;
                i = i3;
            }
        }
        if (i2 < length) {
            this.a.write(str, i2, length - i2);
        }
        this.a.write(34);
    }

    private final void s(int i, int i2, char c2) {
        int n = n();
        if (n != i2 && n != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        String str = this.l;
        if (str == null) {
            this.g--;
            if (n == i2) {
                o();
            }
            this.a.write(c2);
            return;
        }
        throw new IllegalStateException("Dangling name: ".concat(str));
    }

    private final void t(int i, char c2) {
        a();
        p(i);
        this.a.write(c2);
    }

    public final void a() {
        int n = n();
        if (n != 1) {
            if (n != 2) {
                if (n != 4) {
                    if (n != 6) {
                        if (n == 7) {
                            if (this.b != mcl.LENIENT) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    q(7);
                    return;
                }
                this.a.append((CharSequence) this.i);
                q(5);
                return;
            }
            this.a.append((CharSequence) this.j);
            o();
            return;
        }
        q(2);
        o();
    }

    public final void b(mcl mclVar) {
        this.b = (mcl) Objects.requireNonNull(mclVar);
    }

    public final void c() {
        if (this.l != null) {
            int n = n();
            if (n == 5) {
                this.a.write(this.j);
            } else if (n != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            o();
            q(4);
            r(this.l);
            this.l = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
        int i = this.g;
        if (i <= 1 && (i != 1 || this.f[0] == 7)) {
            this.g = 0;
            return;
        }
        throw new IOException("Incomplete document");
    }

    public final void d() {
        c();
        t(1, '[');
    }

    public final void e() {
        c();
        t(3, '{');
    }

    public final void f() {
        s(1, 2, ']');
    }

    @Override // java.io.Flushable
    public final void flush() {
        if (this.g != 0) {
            this.a.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void g() {
        s(3, 5, '}');
    }

    public final void h(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.l == null) {
            int n = n();
            if (n != 3 && n != 5) {
                throw new IllegalStateException("Please begin an object before writing a name.");
            }
            this.l = str;
            return;
        }
        throw new IllegalStateException("Already wrote a name, expecting a value.");
    }

    public final void i() {
        if (this.l != null) {
            c();
        }
        a();
        this.a.write("null");
    }

    public final void j(long j) {
        c();
        a();
        this.a.write(Long.toString(j));
    }

    public final void k(Number number) {
        if (number == null) {
            i();
            return;
        }
        c();
        String obj = number.toString();
        Class<?> cls = number.getClass();
        if (cls != Integer.class && cls != Long.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
            if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
                if (cls != Float.class && cls != Double.class && !c.matcher(obj).matches()) {
                    String valueOf = String.valueOf(cls);
                    throw new IllegalArgumentException("String created by " + valueOf + " is not a valid JSON number: " + obj);
                }
            } else if (this.b != mcl.LENIENT) {
                throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(String.valueOf(obj)));
            }
        }
        a();
        this.a.append((CharSequence) obj);
    }

    public final void l(String str) {
        if (str == null) {
            i();
            return;
        }
        c();
        a();
        r(str);
    }

    public final void m(boolean z) {
        String str;
        c();
        a();
        if (true != z) {
            str = "false";
        } else {
            str = "true";
        }
        this.a.write(str);
    }
}
