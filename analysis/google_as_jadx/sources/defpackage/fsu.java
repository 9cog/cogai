package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: fsu  reason: default package */
/* loaded from: classes.dex */
public final class fsu {
    public boolean a;
    public String b;
    public boolean c;
    public boolean d;
    public String e;
    public int f;
    public float g;
    public long h;
    public boolean i;
    public boolean j;
    public fst k;
    public boolean l;
    public String m;
    public int n;

    public fsu() {
    }

    public final void a(String str) {
        boolean z;
        this.m = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.l = z;
    }

    public final void b(fst fstVar) {
        this.k = fstVar;
        this.j = true;
    }

    public final void c(String str) {
        boolean z;
        this.b = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
    }

    public final void d(String str) {
        boolean z;
        this.e = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
    }

    public final void e(int i) {
        boolean z;
        this.n = i;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
        if (r0 == 0) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fsu(Bundle bundle) {
        if (bundle.containsKey("name")) {
            this.a = true;
            this.b = bundle.getString("name");
        } else {
            this.a = false;
        }
        if (bundle.containsKey("type")) {
            this.c = true;
            Bundle bundle2 = bundle.getBundle("type");
            if (bundle2 == null) {
                this.n = 0;
            } else {
                int d = fss.d(bundle2.getInt("value"));
                this.n = d;
            }
            this.c = false;
        } else {
            this.c = false;
        }
        if (bundle.containsKey("strValue")) {
            this.d = true;
            this.e = bundle.getString("strValue");
        } else {
            this.d = false;
        }
        if (bundle.containsKey("intValue")) {
            this.f = bundle.getInt("intValue");
        }
        if (bundle.containsKey("floatValue")) {
            this.g = bundle.getFloat("floatValue");
        }
        if (bundle.containsKey("longValue")) {
            this.h = bundle.getLong("longValue");
        }
        if (bundle.containsKey("boolValue")) {
            this.i = bundle.getBoolean("boolValue");
        }
        if (bundle.containsKey("intentValue")) {
            this.j = true;
            Bundle bundle3 = bundle.getBundle("intentValue");
            if (bundle3 == null) {
                this.k = null;
            } else {
                this.k = new fst(bundle3);
            }
        } else {
            this.j = false;
        }
        if (!bundle.containsKey("contentUri")) {
            this.l = false;
            return;
        }
        this.l = true;
        this.m = bundle.getString("contentUri");
    }
}
