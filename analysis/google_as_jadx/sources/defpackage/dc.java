package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
/* compiled from: PG */
/* renamed from: dc  reason: default package */
/* loaded from: classes.dex */
public abstract class dc {
    static final da a = new da(new db());
    public static final int b = -100;
    private static Boolean f = null;
    public static boolean c = false;
    public static final pv d = new pv();
    public static final Object e = new Object();

    public static void i(dc dcVar) {
        synchronized (e) {
            pu puVar = new pu(d);
            while (puVar.hasNext()) {
                dc dcVar2 = (dc) ((WeakReference) puVar.next()).get();
                if (dcVar2 == dcVar || dcVar2 == null) {
                    puVar.remove();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean n(Context context) {
        if (f == null) {
            try {
                ServiceInfo serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context, dw.class), 640);
                if (serviceInfo.metaData != null) {
                    f = Boolean.valueOf(serviceInfo.metaData.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f = false;
            }
        }
        return f.booleanValue();
    }

    public Context a() {
        throw null;
    }

    public abstract ck b();

    public abstract View c(int i);

    public abstract void d(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void e();

    public abstract void f();

    public abstract void g();

    public abstract void h();

    public abstract void j(int i);

    public abstract void k(View view);

    public abstract void l(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void m(CharSequence charSequence);

    public abstract void o();

    public abstract void p(int i);
}
