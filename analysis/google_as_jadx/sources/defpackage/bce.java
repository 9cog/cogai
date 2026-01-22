package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* renamed from: bce  reason: default package */
/* loaded from: classes.dex */
public final class bce {
    public static final bce a = new bce("COMPOSITION");
    public bcf b;
    private final List c;

    private bce(bce bceVar) {
        this.c = new ArrayList(bceVar.c);
        this.b = bceVar.b;
    }

    private final boolean g() {
        return ((String) this.c.get(this.c.size() - 1)).equals("**");
    }

    private static final boolean h(String str) {
        return "__container".equals(str);
    }

    public final int a(String str, int i) {
        if (h(str)) {
            return 0;
        }
        if (!((String) this.c.get(i)).equals("**")) {
            return 1;
        }
        if (i == this.c.size() - 1 || !((String) this.c.get(i + 1)).equals(str)) {
            return 0;
        }
        return 2;
    }

    public final bce b(String str) {
        bce bceVar = new bce(this);
        bceVar.c.add(str);
        return bceVar;
    }

    public final bce c(bcf bcfVar) {
        bce bceVar = new bce(this);
        bceVar.b = bcfVar;
        return bceVar;
    }

    public final boolean d(String str, int i) {
        boolean z;
        if (i >= this.c.size()) {
            return false;
        }
        int size = this.c.size() - 1;
        String str2 = (String) this.c.get(i);
        if (!str2.equals("**")) {
            if (!str2.equals(str) && !str2.equals("*")) {
                z = false;
            } else {
                z = true;
            }
            if ((i != size && (i != this.c.size() - 2 || !g())) || !z) {
                return false;
            }
            return true;
        } else if (i == size) {
            return true;
        } else {
            int i2 = i + 1;
            if (((String) this.c.get(i2)).equals(str)) {
                if (i != this.c.size() - 2 && (i != this.c.size() - 3 || !g())) {
                    return false;
                }
                return true;
            } else if (i2 < this.c.size() - 1) {
                return false;
            } else {
                return ((String) this.c.get(i2)).equals(str);
            }
        }
    }

    public final boolean e(String str, int i) {
        if (h(str)) {
            return true;
        }
        if (i >= this.c.size()) {
            return false;
        }
        if (((String) this.c.get(i)).equals(str) || ((String) this.c.get(i)).equals("**") || ((String) this.c.get(i)).equals("*")) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        bce bceVar = (bce) obj;
        if (!this.c.equals(bceVar.c)) {
            return false;
        }
        bcf bcfVar = this.b;
        if (bcfVar != null) {
            return bcfVar.equals(bceVar.b);
        }
        if (bceVar.b == null) {
            return true;
        }
        return false;
    }

    public final boolean f(String str, int i) {
        if ("__container".equals(str) || i < this.c.size() - 1 || ((String) this.c.get(i)).equals("**")) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.c.hashCode() * 31;
        bcf bcfVar = this.b;
        if (bcfVar != null) {
            i = bcfVar.hashCode();
        } else {
            i = 0;
        }
        return hashCode + i;
    }

    public final String toString() {
        boolean z;
        String valueOf = String.valueOf(this.c);
        bcf bcfVar = this.b;
        StringBuilder sb = new StringBuilder("KeyPath{keys=");
        sb.append(valueOf);
        sb.append(",resolved=");
        if (bcfVar != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    public bce(String... strArr) {
        this.c = Arrays.asList(strArr);
    }
}
