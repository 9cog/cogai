package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: fst  reason: default package */
/* loaded from: classes.dex */
public final class fst {
    public boolean a;
    public List b;
    public boolean c;
    public String d;
    public boolean e;
    public String f;
    public boolean g;
    public String h;
    public boolean i;
    public String j;
    public boolean k;
    public String l;
    public int m;
    public boolean n;
    public int o;

    public fst() {
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        List list = this.b;
        if (list == null) {
            bundle.putParcelableArrayList("intentParams", null);
        } else {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list.size());
            for (fsu fsuVar : this.b) {
                if (fsuVar == null) {
                    arrayList.add(null);
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("name", fsuVar.b);
                    int i = fsuVar.n;
                    if (i == 0) {
                        bundle2.putBundle("type", null);
                    } else {
                        bundle2.putBundle("type", fss.a(i));
                    }
                    bundle2.putString("strValue", fsuVar.e);
                    bundle2.putInt("intValue", fsuVar.f);
                    bundle2.putFloat("floatValue", fsuVar.g);
                    bundle2.putLong("longValue", fsuVar.h);
                    bundle2.putBoolean("boolValue", fsuVar.i);
                    fst fstVar = fsuVar.k;
                    if (fstVar == null) {
                        bundle2.putBundle("intentValue", null);
                    } else {
                        bundle2.putBundle("intentValue", fstVar.a());
                    }
                    bundle2.putString("contentUri", fsuVar.m);
                    arrayList.add(bundle2);
                }
            }
            bundle.putParcelableArrayList("intentParams", arrayList);
        }
        bundle.putString("packageName", this.d);
        bundle.putString("className", this.f);
        bundle.putString("action", this.h);
        bundle.putString("uri", this.j);
        bundle.putString("mimeType", this.l);
        bundle.putInt("flags", this.m);
        int i2 = this.o;
        if (i2 == 0) {
            bundle.putBundle("intentType", null);
        } else {
            bundle.putBundle("intentType", fss.a(i2));
        }
        return bundle;
    }

    public final void b(String str) {
        boolean z;
        this.h = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
    }

    public final void c(String str) {
        boolean z;
        this.f = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
    }

    public final void d(List list) {
        this.b = list;
        this.a = true;
    }

    public final void e(String str) {
        boolean z;
        this.l = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.k = z;
    }

    public final void f(String str) {
        boolean z;
        this.d = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
    }

    public final void g(String str) {
        boolean z;
        this.j = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
    }

    public final void h(int i) {
        boolean z;
        this.o = i;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
    }

    public fst(Bundle bundle) {
        if (bundle.containsKey("intentParams")) {
            this.a = true;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("intentParams");
            if (parcelableArrayList == null) {
                this.b = null;
            } else {
                this.b = new ArrayList(parcelableArrayList.size());
                int size = parcelableArrayList.size();
                for (int i = 0; i < size; i++) {
                    Bundle bundle2 = (Bundle) parcelableArrayList.get(i);
                    if (bundle2 == null) {
                        this.b.add(null);
                    } else {
                        this.b.add(new fsu(bundle2));
                    }
                }
            }
        } else {
            this.a = false;
        }
        if (bundle.containsKey("packageName")) {
            this.c = true;
            this.d = bundle.getString("packageName");
        } else {
            this.c = false;
        }
        if (bundle.containsKey("className")) {
            this.e = true;
            this.f = bundle.getString("className");
        } else {
            this.e = false;
        }
        if (bundle.containsKey("action")) {
            this.g = true;
            this.h = bundle.getString("action");
        } else {
            this.g = false;
        }
        if (bundle.containsKey("uri")) {
            this.i = true;
            this.j = bundle.getString("uri");
        } else {
            this.i = false;
        }
        if (bundle.containsKey("mimeType")) {
            this.k = true;
            this.l = bundle.getString("mimeType");
        } else {
            this.k = false;
        }
        if (bundle.containsKey("flags")) {
            this.m = bundle.getInt("flags");
        }
        if (!bundle.containsKey("intentType")) {
            this.n = false;
            return;
        }
        this.n = true;
        Bundle bundle3 = bundle.getBundle("intentType");
        if (bundle3 == null) {
            this.o = 0;
        } else {
            int aC = doz.aC(bundle3.getInt("value"));
            this.o = aC;
            if (aC != 0) {
                return;
            }
        }
        this.n = false;
    }
}
