package k5;

import java.math.BigInteger;
import java.util.Objects;
/* loaded from: classes.dex */
public final class o extends j {

    /* renamed from: e  reason: collision with root package name */
    private final Object f11212e;

    public o(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f11212e = bool;
    }

    public o(Number number) {
        Objects.requireNonNull(number);
        this.f11212e = number;
    }

    public o(String str) {
        Objects.requireNonNull(str);
        this.f11212e = str;
    }

    private static boolean E(o oVar) {
        Object obj = oVar.f11212e;
        if (obj instanceof Number) {
            Number number = (Number) obj;
            return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
        }
        return false;
    }

    public long A() {
        return F() ? B().longValue() : Long.parseLong(C());
    }

    public Number B() {
        Object obj = this.f11212e;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new m5.g((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public String C() {
        Object obj = this.f11212e;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (F()) {
            return B().toString();
        }
        if (D()) {
            return ((Boolean) this.f11212e).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.f11212e.getClass());
    }

    public boolean D() {
        return this.f11212e instanceof Boolean;
    }

    public boolean F() {
        return this.f11212e instanceof Number;
    }

    public boolean G() {
        return this.f11212e instanceof String;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f11212e == null) {
            return oVar.f11212e == null;
        } else if (E(this) && E(oVar)) {
            return B().longValue() == oVar.B().longValue();
        } else {
            Object obj2 = this.f11212e;
            if ((obj2 instanceof Number) && (oVar.f11212e instanceof Number)) {
                double doubleValue = B().doubleValue();
                double doubleValue2 = oVar.B().doubleValue();
                if (doubleValue != doubleValue2) {
                    return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
                }
                return true;
            }
            return obj2.equals(oVar.f11212e);
        }
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.f11212e == null) {
            return 31;
        }
        if (E(this)) {
            doubleToLongBits = B().longValue();
        } else {
            Object obj = this.f11212e;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(B().doubleValue());
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    public boolean x() {
        return D() ? ((Boolean) this.f11212e).booleanValue() : Boolean.parseBoolean(C());
    }

    public double y() {
        return F() ? B().doubleValue() : Double.parseDouble(C());
    }

    public int z() {
        return F() ? B().intValue() : Integer.parseInt(C());
    }
}
