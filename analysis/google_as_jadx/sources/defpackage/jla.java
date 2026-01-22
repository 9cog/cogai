package defpackage;
/* compiled from: PG */
/* renamed from: jla  reason: default package */
/* loaded from: classes.dex */
public final class jla {
    public final jkw a;
    public final kzi b;
    public final kzi c;

    public jla() {
        throw null;
    }

    public static jla a(jkw jkwVar, String str) {
        return new jla(jkwVar, kzi.h(str), kyi.a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jla) {
            jla jlaVar = (jla) obj;
            if (this.a.equals(jlaVar.a) && this.b.equals(jlaVar.b) && this.c.equals(jlaVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        kzi kziVar = this.c;
        kzi kziVar2 = this.b;
        String obj = this.a.toString();
        String obj2 = kziVar2.toString();
        String obj3 = kziVar.toString();
        return "LanguagePackPackage{descriptor=" + obj + ", filesystemPath=" + obj2 + ", trainingPlanZipfile=" + obj3 + "}";
    }

    public jla(jkw jkwVar, kzi kziVar, kzi kziVar2) {
        if (jkwVar == null) {
            throw new NullPointerException("Null descriptor");
        }
        this.a = jkwVar;
        this.b = kziVar;
        this.c = kziVar2;
    }
}
