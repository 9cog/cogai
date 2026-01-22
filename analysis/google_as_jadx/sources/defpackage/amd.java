package defpackage;
/* compiled from: PG */
/* renamed from: amd  reason: default package */
/* loaded from: classes.dex */
public final class amd {
    public final ClassLoader a;

    public amd(ClassLoader classLoader) {
        this.a = classLoader;
    }

    public final Class a() {
        Class<?> loadClass = this.a.loadClass("java.util.function.Consumer");
        ogo.d(loadClass, "loadClass(...)");
        return loadClass;
    }
}
