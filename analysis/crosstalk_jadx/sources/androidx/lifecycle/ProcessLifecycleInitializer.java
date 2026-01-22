package androidx.lifecycle;

import android.content.Context;
import androidx.lifecycle.w;
import java.util.List;
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements w1.a<l> {
    @Override // w1.a
    public List<Class<? extends w1.a<?>>> a() {
        List<Class<? extends w1.a<?>>> d10;
        d10 = p7.n.d();
        return d10;
    }

    @Override // w1.a
    /* renamed from: c */
    public l b(Context context) {
        kotlin.jvm.internal.k.e(context, "context");
        androidx.startup.a e10 = androidx.startup.a.e(context);
        kotlin.jvm.internal.k.d(e10, "getInstance(context)");
        if (e10.g(ProcessLifecycleInitializer.class)) {
            i.a(context);
            w.b bVar = w.f4642m;
            bVar.b(context);
            return bVar.a();
        }
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
    }
}
