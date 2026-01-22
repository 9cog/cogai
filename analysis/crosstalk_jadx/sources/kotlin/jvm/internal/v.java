package kotlin.jvm.internal;
/* loaded from: classes.dex */
public class v {
    public f8.e a(i iVar) {
        return iVar;
    }

    public f8.c b(Class cls) {
        return new e(cls);
    }

    public f8.d c(Class cls, String str) {
        return new m(cls, str);
    }

    public f8.f d(n nVar) {
        return nVar;
    }

    public f8.g e(p pVar) {
        return pVar;
    }

    public String f(h hVar) {
        String obj = hVar.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }

    public String g(l lVar) {
        return f(lVar);
    }
}
