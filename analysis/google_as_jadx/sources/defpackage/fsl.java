package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: fsl  reason: default package */
/* loaded from: classes.dex */
public final class fsl {
    public boolean a;
    public String b;
    public boolean c;
    public String d;
    public boolean e;
    public String f;
    public boolean g;
    public String h;
    public boolean i;
    public fst j;
    public boolean k;
    public fst l;
    public boolean m;
    public String n;

    public fsl() {
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("id", this.b);
        bundle.putString("displayName", this.d);
        bundle.putString("dEPRECATEDIconBitmapId", this.f);
        bundle.putString("fullDisplayName", this.h);
        fst fstVar = this.j;
        if (fstVar == null) {
            bundle.putBundle("dEPRECATEDIntentInfo", null);
        } else {
            bundle.putBundle("dEPRECATEDIntentInfo", fstVar.a());
        }
        fst fstVar2 = this.l;
        if (fstVar2 == null) {
            bundle.putBundle("proxiedIntentInfo", null);
        } else {
            bundle.putBundle("proxiedIntentInfo", fstVar2.a());
        }
        bundle.putString("opaquePayload", this.n);
        return bundle;
    }

    public final void b(String str) {
        boolean z;
        this.f = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
    }

    public final void c(fst fstVar) {
        this.j = fstVar;
        this.i = true;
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

    public final void e(String str) {
        boolean z;
        this.h = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
    }

    public final void f(String str) {
        boolean z;
        this.b = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
    }

    public final void g(String str) {
        boolean z;
        this.n = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.m = z;
    }

    public final void h(fst fstVar) {
        this.l = fstVar;
        this.k = true;
    }

    public fsl(Bundle bundle) {
        if (bundle.containsKey("id")) {
            this.a = true;
            this.b = bundle.getString("id");
        } else {
            this.a = false;
        }
        if (bundle.containsKey("displayName")) {
            this.c = true;
            this.d = bundle.getString("displayName");
        } else {
            this.c = false;
        }
        if (bundle.containsKey("dEPRECATEDIconBitmapId")) {
            this.e = true;
            this.f = bundle.getString("dEPRECATEDIconBitmapId");
        } else {
            this.e = false;
        }
        if (bundle.containsKey("fullDisplayName")) {
            this.g = true;
            this.h = bundle.getString("fullDisplayName");
        } else {
            this.g = false;
        }
        if (bundle.containsKey("dEPRECATEDIntentInfo")) {
            this.i = true;
            Bundle bundle2 = bundle.getBundle("dEPRECATEDIntentInfo");
            if (bundle2 == null) {
                this.j = null;
            } else {
                this.j = new fst(bundle2);
            }
        } else {
            this.i = false;
        }
        if (bundle.containsKey("proxiedIntentInfo")) {
            this.k = true;
            Bundle bundle3 = bundle.getBundle("proxiedIntentInfo");
            if (bundle3 == null) {
                this.l = null;
            } else {
                this.l = new fst(bundle3);
            }
        } else {
            this.k = false;
        }
        if (!bundle.containsKey("opaquePayload")) {
            this.m = false;
            return;
        }
        this.m = true;
        this.n = bundle.getString("opaquePayload");
    }
}
