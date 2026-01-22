package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: frq  reason: default package */
/* loaded from: classes.dex */
public final class frq {
    public int A;
    public int B;
    public int C;
    public boolean a;
    public boolean b;
    public fsp c;
    public boolean d;
    public List e;
    public boolean f;
    public fsl g;
    public boolean h;
    public int i;
    public boolean j;
    public fsc k;
    public boolean l;
    public String m;
    public boolean n;
    public String o;
    public boolean p;
    public String q;
    public boolean r;
    public String s;
    public boolean t;
    public String u;
    public boolean v;
    public List w;
    public boolean x;
    public frs y;
    public boolean z;

    public frq() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c5, code lost:
        if (r0 == 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
        if (r0 == 0) goto L112;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public frq(Bundle bundle) {
        if (bundle.containsKey("selectionType")) {
            this.a = true;
            Bundle bundle2 = bundle.getBundle("selectionType");
            if (bundle2 == null) {
                this.A = 0;
            } else {
                int L = dor.L(bundle2);
                this.A = L;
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
        if (bundle.containsKey("actionShown")) {
            this.d = true;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("actionShown");
            if (parcelableArrayList == null) {
                this.e = null;
            } else {
                this.e = new ArrayList(parcelableArrayList.size());
                int size = parcelableArrayList.size();
                for (int i = 0; i < size; i++) {
                    Bundle bundle4 = (Bundle) parcelableArrayList.get(i);
                    if (bundle4 == null) {
                        this.e.add(null);
                    } else {
                        this.e.add(new fsl(bundle4));
                    }
                }
            }
        } else {
            this.d = false;
        }
        if (bundle.containsKey("invokedAction")) {
            this.f = true;
            Bundle bundle5 = bundle.getBundle("invokedAction");
            if (bundle5 == null) {
                this.g = null;
            } else {
                this.g = new fsl(bundle5);
            }
        } else {
            this.f = false;
        }
        if (bundle.containsKey("userInteraction")) {
            this.h = true;
            Bundle bundle6 = bundle.getBundle("userInteraction");
            if (bundle6 == null) {
                this.B = 0;
            } else {
                int b = fss.b(bundle6.getInt("value"));
                this.B = b;
            }
            this.h = false;
        } else {
            this.h = false;
        }
        if (bundle.containsKey("actionPresentationMode")) {
            this.i = bundle.getInt("actionPresentationMode");
        }
        if (bundle.containsKey("selection")) {
            this.j = true;
            Bundle bundle7 = bundle.getBundle("selection");
            if (bundle7 == null) {
                this.k = null;
            } else {
                this.k = new fsc(bundle7);
            }
        } else {
            this.j = false;
        }
        if (bundle.containsKey("overviewSessionId")) {
            this.l = true;
            this.m = bundle.getString("overviewSessionId");
        } else {
            this.l = false;
        }
        if (bundle.containsKey("taskSnapshotSessionId")) {
            this.n = true;
            this.o = bundle.getString("taskSnapshotSessionId");
        } else {
            this.n = false;
        }
        if (bundle.containsKey("interactionSessionId")) {
            this.p = true;
            this.q = bundle.getString("interactionSessionId");
        } else {
            this.p = false;
        }
        if (bundle.containsKey("selectionSessionId")) {
            this.r = true;
            this.s = bundle.getString("selectionSessionId");
        } else {
            this.r = false;
        }
        if (bundle.containsKey("verticalTypeName")) {
            this.t = true;
            this.u = bundle.getString("verticalTypeName");
        } else {
            this.t = false;
        }
        if (bundle.containsKey("actionMenuItems")) {
            this.v = true;
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("actionMenuItems");
            if (parcelableArrayList2 == null) {
                this.w = null;
            } else {
                this.w = new ArrayList(parcelableArrayList2.size());
                int size2 = parcelableArrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Bundle bundle8 = (Bundle) parcelableArrayList2.get(i2);
                    if (bundle8 == null) {
                        this.w.add(null);
                    } else {
                        this.w.add(new frs(bundle8));
                    }
                }
            }
        } else {
            this.v = false;
        }
        if (bundle.containsKey("invokedActionMenuItem")) {
            this.x = true;
            Bundle bundle9 = bundle.getBundle("invokedActionMenuItem");
            if (bundle9 == null) {
                this.y = null;
            } else {
                this.y = new frs(bundle9);
            }
        } else {
            this.x = false;
        }
        if (!bundle.containsKey("interactionType")) {
            this.z = false;
            return;
        }
        this.z = true;
        Bundle bundle10 = bundle.getBundle("interactionType");
        if (bundle10 == null) {
            this.C = 0;
        } else {
            int aB = doz.aB(bundle10);
            this.C = aB;
            if (aB != 0) {
                return;
            }
        }
        this.z = false;
    }
}
