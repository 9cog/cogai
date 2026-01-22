package defpackage;

import java.io.File;
/* compiled from: PG */
/* renamed from: eno  reason: default package */
/* loaded from: classes.dex */
final class eno {
    public final File a;
    public final int b;

    public eno(File file, int i) {
        ogo.e(file, "rootDir");
        this.a = file;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eno)) {
            return false;
        }
        eno enoVar = (eno) obj;
        if (ogo.i(this.a, enoVar.a) && this.b == enoVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    public final String toString() {
        return "SearchEntryDir(rootDir=" + this.a + ", searchDepth=" + this.b + ")";
    }
}
