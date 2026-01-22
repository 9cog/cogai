package defpackage;

import java.io.File;
/* compiled from: PG */
/* renamed from: enn  reason: default package */
/* loaded from: classes.dex */
final class enn implements Comparable {
    public final enn a;
    public final File b;
    public final int c;
    public final String d;
    public long e;

    public enn(enn ennVar, File file, int i, String str) {
        ogo.e(file, "baseDir");
        this.a = ennVar;
        this.b = file;
        this.c = i;
        this.d = str;
    }

    public final String a() {
        return String.valueOf(this.b.getAbsolutePath()).concat(this.d);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        enn ennVar = (enn) obj;
        ogo.e(ennVar, "other");
        int i = ennVar.c;
        int i2 = this.c;
        if (i2 != i) {
            return i2 - i;
        }
        return this.d.compareTo(ennVar.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof enn)) {
            return false;
        }
        enn ennVar = (enn) obj;
        if (ogo.i(this.a, ennVar.a) && ogo.i(this.b, ennVar.b) && this.c == ennVar.c && ogo.i(this.d, ennVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        enn ennVar = this.a;
        if (ennVar == null) {
            hashCode = 0;
        } else {
            hashCode = ennVar.hashCode();
        }
        return (((((hashCode * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d.hashCode();
    }

    public final String toString() {
        String a = a();
        return "DirEntry(absolutePath: " + a + ", depth: " + this.c + ")";
    }
}
