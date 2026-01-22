package defpackage;

import java.lang.reflect.Method;
/* compiled from: PG */
/* renamed from: alx  reason: default package */
/* loaded from: classes.dex */
public final class alx extends ogp implements ofi {
    final /* synthetic */ bdx a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public alx(bdx bdxVar, int i) {
        super(0);
        this.b = i;
        this.a = bdxVar;
    }

    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        if (this.b != 0) {
            Class<?> loadClass = ((ClassLoader) this.a.a).loadClass("androidx.window.extensions.WindowExtensionsProvider");
            ogo.d(loadClass, "loadClass(...)");
            return loadClass;
        }
        Class<?> loadClass2 = ((ClassLoader) this.a.a).loadClass("androidx.window.extensions.WindowExtensionsProvider");
        ogo.d(loadClass2, "loadClass(...)");
        Method declaredMethod = loadClass2.getDeclaredMethod("getWindowExtensions", null);
        Class k = this.a.k();
        ogo.b(declaredMethod);
        boolean z = false;
        if (xf.i(declaredMethod, k) && xf.l(declaredMethod)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
