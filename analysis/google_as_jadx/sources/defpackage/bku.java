package defpackage;
/* compiled from: PG */
/* renamed from: bku  reason: default package */
/* loaded from: classes.dex */
public abstract class bku implements dyk {
    public static final lgq a;
    public static final Float b;
    public static final Float c;
    public final boolean d;
    public final lgq e;
    public final String f;
    public final float g;
    private final String h;
    private final int i;
    private final float j;

    static {
        int i = lgq.d;
        a = lmc.a;
        b = Float.valueOf(0.005f);
        c = Float.valueOf(0.0f);
    }

    public bku() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bku) {
            bku bkuVar = (bku) obj;
            if (this.d == bkuVar.d && this.h.equals(bkuVar.h) && this.i == bkuVar.i && hie.T(this.e, bkuVar.e) && this.f.equals(bkuVar.f)) {
                if (Float.floatToIntBits(this.j) == Float.floatToIntBits(bkuVar.j)) {
                    if (Float.floatToIntBits(this.g) == Float.floatToIntBits(bkuVar.g)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        if (true != this.d) {
            i = 1237;
        } else {
            i = 1231;
        }
        int hashCode = ((((((((i ^ 1000003) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.i) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
        return Float.floatToIntBits(this.g) ^ (((hashCode * 1000003) ^ Float.floatToIntBits(this.j)) * 1000003);
    }

    public final String toString() {
        String obj = this.e.toString();
        return "ActionRankingConfig{enableActionRankingLearning=" + this.d + ", learningPopulationName=" + this.h + ", learningExampleTtlDays=" + this.i + ", actionRankingTypeByEntityType=" + obj + ", actionRankingType=" + this.f + ", randomRankingProb=" + this.j + ", irrelevantDeviceSelectionProb=" + this.g + "}";
    }

    public bku(boolean z, String str, int i, lgq lgqVar, String str2, float f, float f2) {
        this.d = z;
        if (str == null) {
            throw new NullPointerException("Null learningPopulationName");
        }
        this.h = str;
        this.i = i;
        if (lgqVar != null) {
            this.e = lgqVar;
            if (str2 != null) {
                this.f = str2;
                this.j = f;
                this.g = f2;
                return;
            }
            throw new NullPointerException("Null actionRankingType");
        }
        throw new NullPointerException("Null actionRankingTypeByEntityType");
    }
}
