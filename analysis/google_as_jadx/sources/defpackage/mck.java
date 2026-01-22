package defpackage;

import j$.util.Objects;
import java.math.BigDecimal;
import java.math.BigInteger;
/* compiled from: PG */
/* renamed from: mck  reason: default package */
/* loaded from: classes.dex */
public final class mck extends mcg {
    public final Object a;

    public mck(String str) {
        this.a = Objects.requireNonNull(str);
    }

    private static boolean h(mck mckVar) {
        Object obj = mckVar.a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        if (!(number instanceof BigInteger) && !(number instanceof Long) && !(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            return false;
        }
        return true;
    }

    public final double a() {
        if (g()) {
            return b().doubleValue();
        }
        return Double.parseDouble(c());
    }

    public final Number b() {
        Object obj = this.a;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new mcm((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public final String c() {
        Object obj = this.a;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (g()) {
            return b().toString();
        }
        if (f()) {
            return ((Boolean) this.a).toString();
        }
        throw new AssertionError("Unexpected value type: ".concat(String.valueOf(String.valueOf(this.a.getClass()))));
    }

    public final BigDecimal d() {
        Object obj = this.a;
        if (obj instanceof BigDecimal) {
            return (BigDecimal) obj;
        }
        return mgb.y(c());
    }

    public final BigInteger e() {
        Object obj = this.a;
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        if (h(this)) {
            return BigInteger.valueOf(b().longValue());
        }
        String c = c();
        mgb.z(c);
        return new BigInteger(c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            mck mckVar = (mck) obj;
            if (this.a == null) {
                if (mckVar.a == null) {
                    return true;
                }
                return false;
            } else if (h(this) && h(mckVar)) {
                if (!(this.a instanceof BigInteger) && !(mckVar.a instanceof BigInteger)) {
                    if (b().longValue() == mckVar.b().longValue()) {
                        return true;
                    }
                    return false;
                }
                return e().equals(mckVar.e());
            } else {
                Object obj2 = this.a;
                if (obj2 instanceof Number) {
                    Object obj3 = mckVar.a;
                    if (obj3 instanceof Number) {
                        if ((obj2 instanceof BigDecimal) && (obj3 instanceof BigDecimal)) {
                            if (d().compareTo(mckVar.d()) == 0) {
                                return true;
                            }
                            return false;
                        }
                        double a = a();
                        double a2 = mckVar.a();
                        if (a == a2) {
                            return true;
                        }
                        if (Double.isNaN(a) && Double.isNaN(a2)) {
                            return true;
                        }
                    }
                }
                return obj2.equals(mckVar.a);
            }
        }
        return false;
    }

    public final boolean f() {
        return this.a instanceof Boolean;
    }

    public final boolean g() {
        return this.a instanceof Number;
    }

    public final int hashCode() {
        long doubleToLongBits;
        if (this.a == null) {
            return 31;
        }
        if (h(this)) {
            doubleToLongBits = b().longValue();
        } else {
            Object obj = this.a;
            if (obj instanceof Number) {
                doubleToLongBits = Double.doubleToLongBits(b().doubleValue());
            } else {
                return obj.hashCode();
            }
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }
}
