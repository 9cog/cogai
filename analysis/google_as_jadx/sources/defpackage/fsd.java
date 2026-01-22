package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: fsd  reason: default package */
/* loaded from: classes.dex */
public final class fsd {
    public boolean a;
    public boolean b;
    public fsp c;
    public boolean d;
    public fsc e;
    public boolean f;
    public int g;
    public boolean h;
    public String i;
    public boolean j;
    public String k;
    public boolean l;
    public String m;
    public boolean n;
    public String o;
    public boolean p;
    public frm q;
    public boolean r;
    public boolean s;
    public String t;
    public int u;
    public int v;
    public int w;

    public fsd() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0082, code lost:
        if (r0 == 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0119, code lost:
        if (r0 == 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
        if (r0 == 0) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fsd(Bundle bundle) {
        if (bundle.containsKey("type")) {
            this.a = true;
            Bundle bundle2 = bundle.getBundle("type");
            if (bundle2 == null) {
                this.u = 0;
            } else {
                int L = dor.L(bundle2);
                this.u = L;
            }
            this.a = false;
        } else {
            this.a = false;
        }
        if (bundle.containsKey("selectedEntity")) {
            this.b = true;
            Bundle bundle3 = bundle.getBundle("selectedEntity");
            if (bundle3 == null) {
                this.c = null;
            } else {
                this.c = new fsp(bundle3);
            }
        } else {
            this.b = false;
        }
        if (bundle.containsKey("selection")) {
            this.d = true;
            Bundle bundle4 = bundle.getBundle("selection");
            if (bundle4 == null) {
                this.e = null;
            } else {
                this.e = new fsc(bundle4);
            }
        } else {
            this.d = false;
        }
        if (bundle.containsKey("userInteraction")) {
            this.f = true;
            Bundle bundle5 = bundle.getBundle("userInteraction");
            if (bundle5 == null) {
                this.v = 0;
            } else {
                int d = fss.d(bundle5.getInt("value"));
                this.v = d;
            }
            this.f = false;
        } else {
            this.f = false;
        }
        if (bundle.containsKey("selectionPresentationMode")) {
            this.g = bundle.getInt("selectionPresentationMode");
        }
        if (bundle.containsKey("overviewSessionId")) {
            this.h = true;
            this.i = bundle.getString("overviewSessionId");
        } else {
            this.h = false;
        }
        if (bundle.containsKey("taskSnapshotSessionId")) {
            this.j = true;
            this.k = bundle.getString("taskSnapshotSessionId");
        } else {
            this.j = false;
        }
        if (bundle.containsKey("interactionSessionId")) {
            this.l = true;
            this.m = bundle.getString("interactionSessionId");
        } else {
            this.l = false;
        }
        if (bundle.containsKey("selectionSessionId")) {
            this.n = true;
            this.o = bundle.getString("selectionSessionId");
        } else {
            this.n = false;
        }
        if (bundle.containsKey("screenContents")) {
            this.p = true;
            Bundle bundle6 = bundle.getBundle("screenContents");
            if (bundle6 == null) {
                this.q = null;
            } else {
                this.q = new frm(bundle6);
            }
        } else {
            this.p = false;
        }
        if (bundle.containsKey("interactionType")) {
            this.r = true;
            Bundle bundle7 = bundle.getBundle("interactionType");
            if (bundle7 == null) {
                this.w = 0;
            } else {
                int aB = doz.aB(bundle7);
                this.w = aB;
            }
            this.r = false;
        } else {
            this.r = false;
        }
        if (!bundle.containsKey("selectionId")) {
            this.s = false;
            return;
        }
        this.s = true;
        this.t = bundle.getString("selectionId");
    }
}
