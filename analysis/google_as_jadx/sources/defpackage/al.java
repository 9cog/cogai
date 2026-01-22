package defpackage;
/* compiled from: PG */
/* renamed from: al  reason: default package */
/* loaded from: classes.dex */
public class al {
    public static final /* synthetic */ int a = 0;
    private static final qa b = new qa();

    public static Class a(ClassLoader classLoader, String str) {
        qa qaVar = b;
        qa qaVar2 = (qa) qaVar.get(classLoader);
        if (qaVar2 == null) {
            qaVar2 = new qa();
            qaVar.put(classLoader, qaVar2);
        }
        Class cls = (Class) qaVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            qaVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public ac b(String str) {
        throw null;
    }
}
