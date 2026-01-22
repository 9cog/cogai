package defpackage;
/* compiled from: PG */
/* renamed from: ize  reason: default package */
/* loaded from: classes.dex */
public final class ize {
    private final jah a;
    private final String b;

    public ize(jah jahVar, String str) {
        ogo.e(jahVar, "trigger");
        ogo.e(str, "targetField");
        this.a = jahVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ize)) {
            return false;
        }
        ize izeVar = (ize) obj;
        if (this.a == izeVar.a && ogo.i(this.b, izeVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "DeletionTrigger(trigger=" + this.a + ", targetField=" + this.b + ")";
    }
}
