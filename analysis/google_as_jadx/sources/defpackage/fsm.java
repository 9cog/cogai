package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: fsm  reason: default package */
/* loaded from: classes.dex */
public final class fsm {
    public boolean a;
    public String b;
    public boolean c;
    public String d;
    public boolean e;
    public fsl f;
    public boolean g;
    public List h;
    public boolean i;
    public boolean j;
    public String k;

    public fsm() {
    }

    public final void a(List list) {
        this.h = list;
        this.g = true;
    }

    public final void b(String str) {
        boolean z;
        this.d = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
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

    public final void d(fsl fslVar) {
        this.f = fslVar;
        this.e = true;
    }

    public final void e(String str) {
        boolean z;
        this.k = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
    }

    public fsm(Bundle bundle) {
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
        if (bundle.containsKey("mainAction")) {
            this.e = true;
            Bundle bundle2 = bundle.getBundle("mainAction");
            if (bundle2 == null) {
                this.f = null;
            } else {
                this.f = new fsl(bundle2);
            }
        } else {
            this.e = false;
        }
        if (bundle.containsKey("alternateActions")) {
            this.g = true;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("alternateActions");
            if (parcelableArrayList == null) {
                this.h = null;
            } else {
                this.h = new ArrayList(parcelableArrayList.size());
                int size = parcelableArrayList.size();
                for (int i = 0; i < size; i++) {
                    Bundle bundle3 = (Bundle) parcelableArrayList.get(i);
                    if (bundle3 == null) {
                        this.h.add(null);
                    } else {
                        this.h.add(new fsl(bundle3));
                    }
                }
            }
        } else {
            this.g = false;
        }
        if (bundle.containsKey("isHiddenAction")) {
            this.i = bundle.getBoolean("isHiddenAction");
        }
        if (!bundle.containsKey("opaquePayload")) {
            this.j = false;
            return;
        }
        this.j = true;
        this.k = bundle.getString("opaquePayload");
    }
}
