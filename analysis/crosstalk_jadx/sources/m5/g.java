package m5;

import java.math.BigDecimal;
/* loaded from: classes.dex */
public final class g extends Number {

    /* renamed from: e  reason: collision with root package name */
    private final String f11740e;

    public g(String str) {
        this.f11740e = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f11740e);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            String str = this.f11740e;
            String str2 = ((g) obj).f11740e;
            return str == str2 || str.equals(str2);
        }
        return false;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f11740e);
    }

    public int hashCode() {
        return this.f11740e.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f11740e);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f11740e);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f11740e).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f11740e);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f11740e).longValue();
        }
    }

    public String toString() {
        return this.f11740e;
    }
}
