package s5;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public class c implements Closeable, Flushable {

    /* renamed from: n  reason: collision with root package name */
    private static final Pattern f15390n = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: o  reason: collision with root package name */
    private static final String[] f15391o = new String[RecognitionOptions.ITF];

    /* renamed from: p  reason: collision with root package name */
    private static final String[] f15392p;

    /* renamed from: e  reason: collision with root package name */
    private final Writer f15393e;

    /* renamed from: f  reason: collision with root package name */
    private int[] f15394f = new int[32];

    /* renamed from: g  reason: collision with root package name */
    private int f15395g = 0;

    /* renamed from: h  reason: collision with root package name */
    private String f15396h;

    /* renamed from: i  reason: collision with root package name */
    private String f15397i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f15398j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f15399k;

    /* renamed from: l  reason: collision with root package name */
    private String f15400l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f15401m;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f15391o[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f15391o;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f15392p = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        D(6);
        this.f15397i = ":";
        this.f15401m = true;
        Objects.requireNonNull(writer, "out == null");
        this.f15393e = writer;
    }

    private int B() {
        int i10 = this.f15395g;
        if (i10 != 0) {
            return this.f15394f[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void D(int i10) {
        int i11 = this.f15395g;
        int[] iArr = this.f15394f;
        if (i11 == iArr.length) {
            this.f15394f = Arrays.copyOf(iArr, i11 * 2);
        }
        int[] iArr2 = this.f15394f;
        int i12 = this.f15395g;
        this.f15395g = i12 + 1;
        iArr2[i12] = i10;
    }

    private void F(int i10) {
        this.f15394f[this.f15395g - 1] = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void N(String str) {
        int i10;
        String str2;
        String[] strArr = this.f15399k ? f15392p : f15391o;
        this.f15393e.write(34);
        int length = str.length();
        int i11 = 0;
        while (i10 < length) {
            char charAt = str.charAt(i10);
            if (charAt < 128) {
                str2 = strArr[charAt];
                i10 = str2 == null ? i10 + 1 : 0;
                if (i11 < i10) {
                    this.f15393e.write(str, i11, i10 - i11);
                }
                this.f15393e.write(str2);
                i11 = i10 + 1;
            } else {
                if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i11 < i10) {
                }
                this.f15393e.write(str2);
                i11 = i10 + 1;
            }
        }
        if (i11 < length) {
            this.f15393e.write(str, i11, length - i11);
        }
        this.f15393e.write(34);
    }

    private void U() {
        if (this.f15400l != null) {
            a();
            N(this.f15400l);
            this.f15400l = null;
        }
    }

    private void a() {
        int B = B();
        if (B == 5) {
            this.f15393e.write(44);
        } else if (B != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        v();
        F(4);
    }

    private void b() {
        int B = B();
        if (B == 1) {
            F(2);
        } else if (B != 2) {
            if (B == 4) {
                this.f15393e.append((CharSequence) this.f15397i);
                F(5);
                return;
            }
            if (B != 6) {
                if (B != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f15398j) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            F(7);
            return;
        } else {
            this.f15393e.append(',');
        }
        v();
    }

    private c h(int i10, int i11, char c10) {
        int B = B();
        if (B == i11 || B == i10) {
            if (this.f15400l != null) {
                throw new IllegalStateException("Dangling name: " + this.f15400l);
            }
            this.f15395g--;
            if (B == i11) {
                v();
            }
            this.f15393e.write(c10);
            return this;
        }
        throw new IllegalStateException("Nesting problem.");
    }

    private static boolean t(Class<? extends Number> cls) {
        return cls == Integer.class || cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    private void v() {
        if (this.f15396h == null) {
            return;
        }
        this.f15393e.write(10);
        int i10 = this.f15395g;
        for (int i11 = 1; i11 < i10; i11++) {
            this.f15393e.write(this.f15396h);
        }
    }

    private c z(int i10, char c10) {
        b();
        D(i10);
        this.f15393e.write(c10);
        return this;
    }

    public final void G(boolean z9) {
        this.f15399k = z9;
    }

    public final void I(String str) {
        String str2;
        if (str.length() == 0) {
            this.f15396h = null;
            str2 = ":";
        } else {
            this.f15396h = str;
            str2 = ": ";
        }
        this.f15397i = str2;
    }

    public final void J(boolean z9) {
        this.f15398j = z9;
    }

    public final void K(boolean z9) {
        this.f15401m = z9;
    }

    public c O(double d10) {
        U();
        if (this.f15398j || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
            b();
            this.f15393e.append((CharSequence) Double.toString(d10));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d10);
    }

    public c P(long j10) {
        U();
        b();
        this.f15393e.write(Long.toString(j10));
        return this;
    }

    public c Q(Boolean bool) {
        if (bool == null) {
            return y();
        }
        U();
        b();
        this.f15393e.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public c R(Number number) {
        if (number == null) {
            return y();
        }
        U();
        String obj = number.toString();
        if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!t(cls) && !f15390n.matcher(obj).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + obj);
            }
        } else if (!this.f15398j) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + obj);
        }
        b();
        this.f15393e.append((CharSequence) obj);
        return this;
    }

    public c S(String str) {
        if (str == null) {
            return y();
        }
        U();
        b();
        N(str);
        return this;
    }

    public c T(boolean z9) {
        U();
        b();
        this.f15393e.write(z9 ? "true" : "false");
        return this;
    }

    public c c() {
        U();
        return z(1, '[');
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f15393e.close();
        int i10 = this.f15395g;
        if (i10 > 1 || (i10 == 1 && this.f15394f[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f15395g = 0;
    }

    public void flush() {
        if (this.f15395g == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f15393e.flush();
    }

    public c g() {
        U();
        return z(3, '{');
    }

    public c i() {
        return h(1, 2, ']');
    }

    public c l() {
        return h(3, 5, '}');
    }

    public final boolean n() {
        return this.f15401m;
    }

    public final boolean p() {
        return this.f15399k;
    }

    public boolean r() {
        return this.f15398j;
    }

    public c u(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f15400l == null) {
            if (this.f15395g != 0) {
                this.f15400l = str;
                return this;
            }
            throw new IllegalStateException("JsonWriter is closed.");
        }
        throw new IllegalStateException();
    }

    public c y() {
        if (this.f15400l != null) {
            if (!this.f15401m) {
                this.f15400l = null;
                return this;
            }
            U();
        }
        b();
        this.f15393e.write("null");
        return this;
    }
}
