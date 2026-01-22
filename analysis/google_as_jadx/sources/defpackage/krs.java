package defpackage;

import java.io.Closeable;
import java.io.Flushable;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collections;
import java.util.Map;
/* compiled from: PG */
/* renamed from: krs  reason: default package */
/* loaded from: classes.dex */
public final class krs implements Closeable, Flushable {
    private final mcy a;

    public krs() {
        throw null;
    }

    public final void a(boolean z, Object obj) {
        boolean z2;
        ksd a;
        Map ksiVar;
        Field field;
        boolean z3;
        if (obj == null) {
            return;
        }
        if (kse.c(obj)) {
            b();
        } else if (obj instanceof String) {
            c((String) obj);
        } else {
            boolean z4 = true;
            if (obj instanceof Number) {
                if (z) {
                    c(obj.toString());
                } else if (obj instanceof BigDecimal) {
                    this.a.k((BigDecimal) obj);
                } else if (obj instanceof BigInteger) {
                    this.a.k((BigInteger) obj);
                } else if (obj instanceof Long) {
                    this.a.j(((Long) obj).longValue());
                } else if (obj instanceof Float) {
                    float floatValue = ((Number) obj).floatValue();
                    hgz.aa((Float.isInfinite(floatValue) || Float.isNaN(floatValue)) ? false : false);
                    mcy mcyVar = this.a;
                    mcyVar.c();
                    if (mcyVar.b != mcl.LENIENT && (Float.isNaN(floatValue) || Float.isInfinite(floatValue))) {
                        throw new IllegalArgumentException("Numeric values must be finite, but was " + floatValue);
                    }
                    mcyVar.a();
                    mcyVar.a.append((CharSequence) Float.toString(floatValue));
                } else if (!(obj instanceof Integer) && !(obj instanceof Short) && !(obj instanceof Byte)) {
                    double doubleValue = ((Number) obj).doubleValue();
                    hgz.aa((Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) ? false : false);
                    mcy mcyVar2 = this.a;
                    mcyVar2.c();
                    if (mcyVar2.b != mcl.LENIENT && (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue))) {
                        throw new IllegalArgumentException("Numeric values must be finite, but was " + doubleValue);
                    }
                    mcyVar2.a();
                    mcyVar2.a.append((CharSequence) Double.toString(doubleValue));
                } else {
                    this.a.j(((Number) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                this.a.m(((Boolean) obj).booleanValue());
            } else if (obj instanceof ksj) {
                c(((ksj) obj).a());
            } else {
                Class<?> cls = obj.getClass();
                if (((obj instanceof Iterable) || cls.isArray()) && !(obj instanceof Map) && !(obj instanceof kso)) {
                    this.a.d();
                    for (Object obj2 : kjt.q(obj)) {
                        a(z, obj2);
                    }
                    this.a.f();
                } else if (cls.isEnum()) {
                    String str = ksk.a((Enum) obj).c;
                    if (str == null) {
                        b();
                    } else {
                        c(str);
                    }
                } else {
                    this.a.e();
                    boolean z5 = obj instanceof Map;
                    if (z5 && !(obj instanceof kso)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        a = null;
                    } else {
                        a = ksd.a(cls);
                    }
                    if (kse.c(obj)) {
                        ksiVar = Collections.emptyMap();
                    } else if (z5) {
                        ksiVar = (Map) obj;
                    } else {
                        ksiVar = new ksi(obj, false);
                    }
                    for (Map.Entry entry : ksiVar.entrySet()) {
                        Object value = entry.getValue();
                        if (value != null) {
                            String str2 = (String) entry.getKey();
                            if (z2) {
                                z3 = z;
                            } else {
                                ksk c = a.c(str2);
                                if (c == null) {
                                    field = null;
                                } else {
                                    field = c.b;
                                }
                                if (field != null && field.getAnnotation(krt.class) != null) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            }
                            this.a.h(str2);
                            a(z3, value);
                        }
                    }
                    this.a.g();
                }
            }
        }
    }

    public final void b() {
        this.a.i();
    }

    public final void c(String str) {
        this.a.l(str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.a.flush();
    }

    public krs(mcy mcyVar) {
        this.a = mcyVar;
        mcyVar.b(mcl.LENIENT);
    }
}
