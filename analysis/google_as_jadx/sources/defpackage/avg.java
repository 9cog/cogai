package defpackage;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.List;
/* compiled from: PG */
/* renamed from: avg  reason: default package */
/* loaded from: classes.dex */
public abstract class avg {
    public final Context a;
    public final Object b;
    public final LinkedHashSet c;
    public Object d;
    private final anm e;

    /* JADX INFO: Access modifiers changed from: protected */
    public avg(Context context, anm anmVar) {
        ogo.e(context, "context");
        this.e = anmVar;
        Context applicationContext = context.getApplicationContext();
        ogo.d(applicationContext, "context.applicationContext");
        this.a = applicationContext;
        this.b = new Object();
        this.c = new LinkedHashSet();
    }

    public abstract Object b();

    public abstract void d();

    public abstract void e();

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final void f(Object obj) {
        synchronized (this.b) {
            Object obj2 = this.d;
            if (obj2 != null && ogo.i(obj2, obj)) {
                return;
            }
            this.d = obj;
            final List as = obr.as(this.c);
            this.e.a.execute(new Runnable() { // from class: avf
                @Override // java.lang.Runnable
                public final void run() {
                    for (aun aunVar : as) {
                        aunVar.a(this.d);
                    }
                }
            });
        }
    }
}
