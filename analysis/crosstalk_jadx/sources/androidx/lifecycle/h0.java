package androidx.lifecycle;

import androidx.lifecycle.g0;
/* loaded from: classes.dex */
public final /* synthetic */ class h0 {
    public static f0 a(g0.b bVar, Class modelClass) {
        kotlin.jvm.internal.k.e(modelClass, "modelClass");
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    public static f0 b(g0.b bVar, Class modelClass, p1.a extras) {
        kotlin.jvm.internal.k.e(modelClass, "modelClass");
        kotlin.jvm.internal.k.e(extras, "extras");
        return bVar.a(modelClass);
    }
}
