package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: frn  reason: default package */
/* loaded from: classes.dex */
public final class frn {
    public boolean a;
    public boolean b;
    public boolean c;
    public float d;
    public fss e;
    public fsw f;
    public mjc g;

    public frn() {
    }

    public frn(Bundle bundle) {
        if (bundle.containsKey("appActionSuggestion")) {
            this.a = true;
            Bundle bundle2 = bundle.getBundle("appActionSuggestion");
            if (bundle2 == null) {
                this.e = null;
            } else {
                this.e = new fss(bundle2, null);
            }
        } else {
            this.a = false;
        }
        if (bundle.containsKey("appIcon")) {
            this.b = true;
            Bundle bundle3 = bundle.getBundle("appIcon");
            if (bundle3 == null) {
                this.f = null;
            } else {
                this.f = new fsw(bundle3, null);
            }
        } else {
            this.b = false;
        }
        if (bundle.containsKey("executionInfo")) {
            this.c = true;
            Bundle bundle4 = bundle.getBundle("executionInfo");
            if (bundle4 == null) {
                this.g = null;
            } else {
                this.g = new mjc(bundle4);
            }
        } else {
            this.c = false;
        }
        if (bundle.containsKey("confScore")) {
            this.d = bundle.getFloat("confScore");
        }
    }
}
