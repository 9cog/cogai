package defpackage;
/* compiled from: PG */
/* renamed from: bcz  reason: default package */
/* loaded from: classes.dex */
public final class bcz implements bcw {
    public final boolean a;
    public final int b;

    public bcz(int i, boolean z) {
        this.b = i;
        this.a = z;
    }

    @Override // defpackage.bcw
    public final bak a(azw azwVar, azj azjVar, bdl bdlVar) {
        if (!azwVar.i) {
            bfq.a("Animation contains merge paths but they are disabled.");
            return null;
        }
        return new bat(this);
    }

    public final String toString() {
        String str;
        int i = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            str = "null";
                        } else {
                            str = "EXCLUDE_INTERSECTIONS";
                        }
                    } else {
                        str = "INTERSECT";
                    }
                } else {
                    str = "SUBTRACT";
                }
            } else {
                str = "ADD";
            }
        } else {
            str = "MERGE";
        }
        return a.am(str, "MergePaths{mode=", "}");
    }
}
