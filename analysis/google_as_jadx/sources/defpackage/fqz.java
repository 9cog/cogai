package defpackage;
/* compiled from: PG */
/* renamed from: fqz  reason: default package */
/* loaded from: classes.dex */
public final class fqz {
    public final mlk a;
    public final mlk b;
    public final Float c;
    public final Integer d;

    public fqz() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fqz) {
            fqz fqzVar = (fqz) obj;
            mlk mlkVar = this.a;
            if (mlkVar != null ? mlkVar.equals(fqzVar.a) : fqzVar.a == null) {
                mlk mlkVar2 = this.b;
                if (mlkVar2 != null ? mlkVar2.equals(fqzVar.b) : fqzVar.b == null) {
                    Float f = this.c;
                    if (f != null ? f.equals(fqzVar.c) : fqzVar.c == null) {
                        Integer num = this.d;
                        if (num != null ? num.equals(fqzVar.d) : fqzVar.d == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        mlk mlkVar = this.a;
        int i = 0;
        if (mlkVar == null) {
            hashCode = 0;
        } else {
            hashCode = mlkVar.hashCode();
        }
        mlk mlkVar2 = this.b;
        if (mlkVar2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = mlkVar2.hashCode();
        }
        int i2 = hashCode ^ 1000003;
        Float f = this.c;
        if (f == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = f.hashCode();
        }
        int i3 = ((((i2 * 1000003) ^ hashCode2) * (-721379959)) ^ hashCode3) * 1000003;
        Integer num = this.d;
        if (num != null) {
            i = num.hashCode();
        }
        return i3 ^ i;
    }

    public final String toString() {
        mlk mlkVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(mlkVar);
        return "OcrParams{constraintBox=" + valueOf + ", expandedConstraintBox=" + valueOf2 + ", timeConstraintMs=null, maxAspectRatio=" + this.c + ", minHeight=" + this.d + "}";
    }

    public fqz(mlk mlkVar, mlk mlkVar2, Float f, Integer num) {
        this.a = mlkVar;
        this.b = mlkVar2;
        this.c = f;
        this.d = num;
    }
}
