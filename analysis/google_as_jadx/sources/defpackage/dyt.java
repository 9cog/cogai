package defpackage;
/* compiled from: PG */
/* renamed from: dyt  reason: default package */
/* loaded from: classes.dex */
public class dyt {
    public final Class a;
    public final String b;

    public dyt() {
        throw null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dyt) {
            dyt dytVar = (dyt) obj;
            if (this.a.equals(dytVar.a) && this.b.equals(dytVar.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.a.toString();
        return "AnnotationDescriptor{annotationType=" + obj + ", annotationIdentifier=" + this.b + "}";
    }

    public dyt(Class cls, String str) {
        this.a = cls;
        this.b = str;
    }
}
