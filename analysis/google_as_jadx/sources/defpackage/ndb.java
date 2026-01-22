package defpackage;

import android.app.Activity;
import android.app.Application;
/* compiled from: PG */
/* renamed from: ndb  reason: default package */
/* loaded from: classes.dex */
public final class ndb implements ndx {
    protected final Activity a;
    public final ndx b;
    private volatile Object c;
    private final Object d = new Object();

    public ndb(Activity activity) {
        this.a = activity;
        this.b = new ndg((ni) activity);
    }

    public final ndp a() {
        ndg ndgVar = (ndg) this.b;
        return ((nde) ndg.a(ndgVar.a, ndgVar.b).a(nde.class)).a;
    }

    @Override // defpackage.ndx
    public final Object bh() {
        String concat;
        if (this.c == null) {
            synchronized (this.d) {
                if (this.c == null) {
                    if (!(this.a.getApplication() instanceof ndx)) {
                        if (Application.class.equals(this.a.getApplication().getClass())) {
                            concat = "Did you forget to specify your Application's class name in your manifest's <application />'s android:name attribute?";
                        } else {
                            concat = "Found: ".concat(String.valueOf(String.valueOf(this.a.getApplication().getClass())));
                        }
                        throw new IllegalStateException("Hilt Activity must be attached to an @HiltAndroidApp Application. ".concat(concat));
                    }
                    iru c = ((nda) mic.H(this.b, nda.class)).c();
                    c.b = this.a;
                    Object obj = c.a;
                    bkc bkcVar = (bkc) obj;
                    this.c = new bjx(bkcVar, (bjy) c.c, (Activity) c.b);
                }
            }
        }
        return this.c;
    }
}
