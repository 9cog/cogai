package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: fsp  reason: default package */
/* loaded from: classes.dex */
public final class fsp {
    public boolean A;
    public List B;
    public int C;
    public boolean a;
    public String b;
    public boolean c;
    public List d;
    public boolean e;
    public List f;
    public boolean g;
    public String h;
    public boolean i;
    public String j;
    public boolean k;
    public String l;
    public boolean m;
    public String n;
    public float o;
    public int p;
    public int q;
    public boolean r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public String x;
    public boolean y;
    public boolean z;

    public fsp() {
    }

    public final void a(List list) {
        this.d = list;
        this.c = true;
    }

    public final void b(String str) {
        boolean z;
        this.l = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.k = z;
    }

    public final void c(String str) {
        boolean z;
        this.j = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
    }

    public final void d(List list) {
        this.f = list;
        this.e = true;
    }

    public final void e(String str) {
        boolean z;
        this.b = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
    }

    public final void f(String str) {
        boolean z;
        this.x = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
    }

    public final void g(String str) {
        boolean z;
        this.h = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
    }

    public final void h(String str) {
        boolean z;
        this.n = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.m = z;
    }

    public final void i(int i) {
        boolean z;
        this.C = i;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.y = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x018a, code lost:
        if (r0 == 0) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fsp(Bundle bundle) {
        if (bundle.containsKey("id")) {
            this.a = true;
            this.b = bundle.getString("id");
        } else {
            this.a = false;
        }
        if (bundle.containsKey("actions")) {
            this.c = true;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("actions");
            if (parcelableArrayList == null) {
                this.d = null;
            } else {
                this.d = new ArrayList(parcelableArrayList.size());
                int size = parcelableArrayList.size();
                for (int i = 0; i < size; i++) {
                    Bundle bundle2 = (Bundle) parcelableArrayList.get(i);
                    if (bundle2 == null) {
                        this.d.add(null);
                    } else {
                        this.d.add(new fsm(bundle2));
                    }
                }
            }
        } else {
            this.c = false;
        }
        if (bundle.containsKey("entitySpans")) {
            this.e = true;
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("entitySpans");
            if (parcelableArrayList2 == null) {
                this.f = null;
            } else {
                this.f = new ArrayList(parcelableArrayList2.size());
                int size2 = parcelableArrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Bundle bundle3 = (Bundle) parcelableArrayList2.get(i2);
                    if (bundle3 == null) {
                        this.f.add(null);
                    } else {
                        this.f.add(new fsq(bundle3));
                    }
                }
            }
        } else {
            this.e = false;
        }
        if (bundle.containsKey("searchQueryHint")) {
            this.g = true;
            this.h = bundle.getString("searchQueryHint");
        } else {
            this.g = false;
        }
        if (bundle.containsKey("annotationTypeName")) {
            this.i = true;
            this.j = bundle.getString("annotationTypeName");
        } else {
            this.i = false;
        }
        if (bundle.containsKey("annotationSourceName")) {
            this.k = true;
            this.l = bundle.getString("annotationSourceName");
        } else {
            this.k = false;
        }
        if (bundle.containsKey("verticalTypeName")) {
            this.m = true;
            this.n = bundle.getString("verticalTypeName");
        } else {
            this.m = false;
        }
        if (bundle.containsKey("annotationScore")) {
            this.o = bundle.getFloat("annotationScore");
        }
        if (bundle.containsKey("contentGroupIndex")) {
            this.p = bundle.getInt("contentGroupIndex");
        }
        if (bundle.containsKey("selectionIndex")) {
            this.q = bundle.getInt("selectionIndex");
        }
        if (bundle.containsKey("isSmartSelection")) {
            this.r = bundle.getBoolean("isSmartSelection");
        }
        if (bundle.containsKey("suggestedPresentationMode")) {
            this.s = bundle.getInt("suggestedPresentationMode");
        }
        if (bundle.containsKey("numWords")) {
            this.t = bundle.getInt("numWords");
        }
        if (bundle.containsKey("startIndex")) {
            this.u = bundle.getInt("startIndex");
        }
        if (bundle.containsKey("endIndex")) {
            this.v = bundle.getInt("endIndex");
        }
        if (bundle.containsKey("opaquePayload")) {
            this.w = true;
            this.x = bundle.getString("opaquePayload");
        } else {
            this.w = false;
        }
        if (bundle.containsKey("interactionType")) {
            this.y = true;
            Bundle bundle4 = bundle.getBundle("interactionType");
            if (bundle4 == null) {
                this.C = 0;
            } else {
                int aB = doz.aB(bundle4);
                this.C = aB;
            }
            this.y = false;
        } else {
            this.y = false;
        }
        if (bundle.containsKey("shouldStartForResult")) {
            this.z = bundle.getBoolean("shouldStartForResult");
        }
        if (!bundle.containsKey("kgCollections")) {
            this.A = false;
            return;
        }
        this.A = true;
        this.B = bundle.getStringArrayList("kgCollections");
    }
}
