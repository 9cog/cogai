package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import java.util.Set;
/* compiled from: PG */
/* renamed from: kyb  reason: default package */
/* loaded from: classes.dex */
public final class kyb extends ace {
    private static volatile Handler k;
    public kxs d;
    public boolean g;
    public final String j;
    private final abs l;
    public final qb a = new qb();
    public final Set b = new pv();
    public bd c = null;
    public boolean e = false;
    public boolean f = false;
    public boolean i = false;

    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.Map, java.lang.Object] */
    public kyb(abs absVar) {
        this.g = false;
        this.l = absVar;
        Class<?> cls = getClass();
        this.j = kza.class.getName() + ac.class.getName() + cls.getName();
        if (absVar.c()) {
            Bundle bundle = (Bundle) absVar.d();
            this.g = true;
            i(bundle);
            Parcelable[] parcelableArray = bundle.getParcelableArray("futures");
            if (parcelableArray != null) {
                for (Parcelable parcelable : parcelableArray) {
                    this.b.add((kye) parcelable);
                }
            }
        }
        ((osh) absVar.b).c.put("FutureListenerState", new aje() { // from class: kxz
            @Override // defpackage.aje
            public final Bundle a() {
                Bundle bundle2 = new Bundle();
                kyb kybVar = kyb.this;
                bundle2.putString("appVersion", kybVar.j);
                int b = kybVar.a.b();
                int[] iArr = new int[b];
                for (int i = 0; i < b; i++) {
                    iArr[i] = kybVar.a.a(i);
                }
                bundle2.putIntArray("callback_ids", iArr);
                Set set = kybVar.b;
                bundle2.putParcelableArray("futures", (Parcelable[]) set.toArray(new kye[((pv) set).c]));
                return bundle2;
            }
        });
    }

    public static final void g() {
        boolean z;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Must be called from the main thread.");
    }

    private final void i(Bundle bundle) {
        String string = bundle.getString("appVersion");
        if (string != null) {
            if (this.j.equals(string)) {
                return;
            }
            String str = this.j;
            throw new kya("Got data from old app version: expected=" + str + " got=" + string);
        }
        throw new kya("Got key but not value from saved state.");
    }

    public final void a(Runnable runnable) {
        this.i = true;
        try {
            runnable.run();
        } finally {
            this.i = false;
        }
    }

    public final void b(kye kyeVar, Throwable th) {
        d(kyeVar, new kxx(this, kyeVar, th, 2));
    }

    @Override // defpackage.ace
    public final void c() {
        int i = ((pv) this.b).c;
        Log.i("FutureListener", "Dropped results for " + i + " pending futures.");
        pu puVar = new pu((pv) this.b);
        while (puVar.hasNext()) {
            kye kyeVar = (kye) puVar.next();
            if (((pac) qc.a(this.a, kyeVar.a)) != null) {
                a(new kxy(kyeVar, 1));
            }
        }
        this.b.clear();
    }

    public final void d(kye kyeVar, Runnable runnable) {
        if (this.c != null) {
            if (k == null) {
                k = new Handler(Looper.getMainLooper());
            }
            k.post(new kxx(this, kyeVar, runnable, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e(bd bdVar) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        hgz.aa(true);
        bd bdVar2 = this.c;
        if (bdVar2 != null && bdVar != bdVar2) {
            z = false;
        } else {
            z = true;
        }
        hgz.am(z);
        if (!this.f) {
            if (this.l.c()) {
                Bundle bundle = (Bundle) this.l.d();
                i(bundle);
                for (int i : bundle.getIntArray("callback_ids")) {
                    if (qc.a(this.a, i) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hgz.an(z2, "Didn't re-register callback.");
                }
            }
            this.f = true;
        }
        if (!this.e && this.c != null) {
            z3 = false;
        }
        if (this.c == null) {
            this.c = bdVar;
        }
        if (z3) {
            this.e = false;
            pu puVar = new pu((pv) this.b);
            while (puVar.hasNext()) {
                kye kyeVar = (kye) puVar.next();
                if (!kyeVar.b()) {
                    pac pacVar = (pac) qc.a(this.a, kyeVar.a);
                    h(kyeVar);
                }
                kyeVar.c(this);
            }
        }
    }

    public final void h(kye kyeVar) {
        a(new kxy(kyeVar, 0));
    }
}
