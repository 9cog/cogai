package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ekv  reason: default package */
/* loaded from: classes.dex */
public abstract class ekv implements ekz {
    public static final lph b = fly.a;
    private final Context a;
    private Object c;
    private final ilk d;

    public ekv(Context context, Executor executor) {
        ogo.e(context, "context");
        ogo.e(executor, "listenableExecutor");
        this.a = context;
        Resources resources = context.getResources();
        ogo.d(resources, "getResources(...)");
        this.c = b(resources);
        this.d = new ilm(executor);
    }

    public static final String e(SharedPreferences sharedPreferences, Resources resources, int i, int i2, String str) {
        ogo.e(sharedPreferences, "prefs");
        ogo.e(resources, "res");
        ogo.e(str, "safeDefault");
        try {
            String string = sharedPreferences.getString(resources.getString(i), resources.getString(i2));
            if (string != null) {
                return string;
            }
            return str;
        } catch (Exception unused) {
            return str;
        }
    }

    public static final int g(SharedPreferences sharedPreferences, Resources resources, int i, int i2) {
        return doz.o(sharedPreferences, resources, i, i2, 0);
    }

    protected abstract Object a(SharedPreferences sharedPreferences, Resources resources);

    protected abstract Object b(Resources resources);

    @Override // defpackage.ekz
    public final ilk c() {
        return this.d;
    }

    @Override // defpackage.ekz
    public final synchronized Object d() {
        return this.c;
    }

    public final void f(SharedPreferences sharedPreferences) {
        ogo.e(sharedPreferences, "sharedPreferences");
        final ogw ogwVar = new ogw();
        synchronized (this) {
            Resources resources = this.a.getResources();
            ogo.d(resources, "getResources(...)");
            this.c = a(sharedPreferences, resources);
            ogwVar.a = d();
        }
        ((ilm) this.d).c(new ihn() { // from class: eku
            @Override // defpackage.ihn
            public final void a(Object obj) {
                lph lphVar = ekv.b;
                ((eky) obj).a(ogw.this.a);
            }
        });
    }
}
