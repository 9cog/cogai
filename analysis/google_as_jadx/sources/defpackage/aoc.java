package defpackage;
/* compiled from: PG */
/* renamed from: aoc  reason: default package */
/* loaded from: classes.dex */
public final class aoc {
    public static final aoc a = new aoc("LOCALE", 0);
    public static final aoc b = new aoc("LEFT_TO_RIGHT", 1);
    public static final aoc c = new aoc("RIGHT_TO_LEFT", 2);
    public static final aoc d = new aoc("TOP_TO_BOTTOM", 3);
    public static final aoc e = new aoc("BOTTOM_TO_TOP", 4);
    private final String f;
    private final int g;

    private aoc(String str, int i) {
        this.f = str;
        this.g = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aoc)) {
            return false;
        }
        aoc aocVar = (aoc) obj;
        if (ogo.i(this.f, aocVar.f) && this.g == aocVar.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f.hashCode() * 31) + this.g;
    }

    public final String toString() {
        return this.f;
    }
}
