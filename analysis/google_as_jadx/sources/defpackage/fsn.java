package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: fsn  reason: default package */
/* loaded from: classes.dex */
public final class fsn {
    public boolean a;
    public fsv b;
    public boolean c;
    public String d;
    public boolean e;
    public int f;
    public boolean g;
    public String h;
    public int i;
    public int j;
    public int k;
    public int l;

    public fsn() {
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        fsv fsvVar = this.b;
        if (fsvVar == null) {
            bundle.putBundle("rect", null);
        } else {
            bundle.putBundle("rect", fsvVar.a());
        }
        bundle.putString("text", this.d);
        int i = this.l;
        if (i == 0) {
            bundle.putBundle("contentType", null);
        } else {
            bundle.putBundle("contentType", fss.a(i));
        }
        bundle.putInt("lineId", this.f);
        bundle.putString("contentUri", this.h);
        bundle.putInt("contentGroupIndex", this.i);
        bundle.putInt("beginChar", this.j);
        bundle.putInt("endChar", this.k);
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

    public final void c(fsv fsvVar) {
        this.b = fsvVar;
        this.a = true;
    }

    public final void d(String str) {
        boolean z;
        this.d = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
    }

    public final void e(int i) {
        boolean z;
        this.l = i;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
        if (r0 == 0) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fsn(Bundle bundle) {
        if (bundle.containsKey("rect")) {
            this.a = true;
            Bundle bundle2 = bundle.getBundle("rect");
            if (bundle2 == null) {
                this.b = null;
            } else {
                this.b = new fsv(bundle2);
            }
        } else {
            this.a = false;
        }
        if (bundle.containsKey("text")) {
            this.c = true;
            this.d = bundle.getString("text");
        } else {
            this.c = false;
        }
        if (bundle.containsKey("contentType")) {
            this.e = true;
            Bundle bundle3 = bundle.getBundle("contentType");
            if (bundle3 == null) {
                this.l = 0;
            } else {
                int c = fss.c(bundle3.getInt("value"));
                this.l = c;
            }
            this.e = false;
        } else {
            this.e = false;
        }
        if (bundle.containsKey("lineId")) {
            this.f = bundle.getInt("lineId");
        }
        if (bundle.containsKey("contentUri")) {
            this.g = true;
            this.h = bundle.getString("contentUri");
        } else {
            this.g = false;
        }
        if (bundle.containsKey("contentGroupIndex")) {
            this.i = bundle.getInt("contentGroupIndex");
        }
        if (bundle.containsKey("beginChar")) {
            this.j = bundle.getInt("beginChar");
        }
        if (bundle.containsKey("endChar")) {
            this.k = bundle.getInt("endChar");
        }
    }
}
