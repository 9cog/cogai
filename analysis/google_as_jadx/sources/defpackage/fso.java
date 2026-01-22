package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: fso  reason: default package */
/* loaded from: classes.dex */
public final class fso {
    public boolean a;
    public String b;
    public boolean c;
    public boolean d;
    public List e;
    public boolean f;
    public fsx g;
    public boolean h;
    public boolean i;
    public fsr j;
    public boolean k;
    public String l;
    public boolean m;
    public fsw n;
    public doz o;

    public fso() {
    }

    public fso(Bundle bundle) {
        if (bundle.containsKey("id")) {
            this.a = true;
            this.b = bundle.getString("id");
        } else {
            this.a = false;
        }
        if (bundle.containsKey("success")) {
            this.c = bundle.getBoolean("success");
        }
        if (bundle.containsKey("entities")) {
            this.d = true;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("entities");
            if (parcelableArrayList == null) {
                this.e = null;
            } else {
                this.e = new ArrayList(parcelableArrayList.size());
                int size = parcelableArrayList.size();
                for (int i = 0; i < size; i++) {
                    Bundle bundle2 = (Bundle) parcelableArrayList.get(i);
                    if (bundle2 == null) {
                        this.e.add(null);
                    } else {
                        this.e.add(new fsp(bundle2));
                    }
                }
            }
        } else {
            this.d = false;
        }
        if (bundle.containsKey("stats")) {
            this.f = true;
            Bundle bundle3 = bundle.getBundle("stats");
            if (bundle3 == null) {
                this.g = null;
            } else {
                this.g = new fsx(bundle3);
            }
        } else {
            this.f = false;
        }
        if (bundle.containsKey("debugInfo")) {
            this.h = true;
            if (bundle.getBundle("debugInfo") == null) {
                this.o = null;
            } else {
                this.o = new doz();
            }
        } else {
            this.h = false;
        }
        if (bundle.containsKey("extrasInfo")) {
            this.i = true;
            Bundle bundle4 = bundle.getBundle("extrasInfo");
            if (bundle4 == null) {
                this.j = null;
            } else {
                this.j = new fsr(bundle4);
            }
        } else {
            this.i = false;
        }
        if (bundle.containsKey("opaquePayload")) {
            this.k = true;
            this.l = bundle.getString("opaquePayload");
        } else {
            this.k = false;
        }
        if (!bundle.containsKey("setupInfo")) {
            this.m = false;
            return;
        }
        this.m = true;
        Bundle bundle5 = bundle.getBundle("setupInfo");
        if (bundle5 == null) {
            this.n = null;
        } else {
            this.n = new fsw(bundle5);
        }
    }
}
