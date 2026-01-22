package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: fsf  reason: default package */
/* loaded from: classes.dex */
public final class fsf {
    public long a;
    public boolean b;
    public fsv c;
    public boolean d;
    public int e;
    public boolean f;
    public frm g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public boolean m;
    public List n;
    public boolean o;
    public boolean p;
    public int q;

    public fsf() {
    }

    public final void a(int i) {
        boolean z;
        this.q = i;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.o = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x010f, code lost:
        if (r0 == 0) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fsf(Bundle bundle) {
        if (bundle.containsKey("screenSessionId")) {
            this.a = bundle.getLong("screenSessionId");
        }
        if (bundle.containsKey("focusRect")) {
            this.b = true;
            Bundle bundle2 = bundle.getBundle("focusRect");
            if (bundle2 == null) {
                this.c = null;
            } else {
                this.c = new fsv(bundle2);
            }
        } else {
            this.b = false;
        }
        if (bundle.containsKey("expandFocusRect")) {
            this.d = bundle.getBoolean("expandFocusRect");
        }
        if (bundle.containsKey("focusRectExpandPx")) {
            this.e = bundle.getInt("focusRectExpandPx");
        }
        if (bundle.containsKey("previousContents")) {
            this.f = true;
            Bundle bundle3 = bundle.getBundle("previousContents");
            if (bundle3 == null) {
                this.g = null;
            } else {
                this.g = new frm(bundle3);
            }
        } else {
            this.f = false;
        }
        if (bundle.containsKey("requestStats")) {
            this.h = bundle.getBoolean("requestStats");
        }
        if (bundle.containsKey("requestDebugInfo")) {
            this.i = bundle.getBoolean("requestDebugInfo");
        }
        if (bundle.containsKey("isRtlContent")) {
            this.j = bundle.getBoolean("isRtlContent");
        }
        if (bundle.containsKey("disallowCopyPaste")) {
            this.k = bundle.getBoolean("disallowCopyPaste");
        }
        if (bundle.containsKey("versionCode")) {
            this.l = bundle.getInt("versionCode");
        }
        if (bundle.containsKey("interactionEvents")) {
            this.m = true;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("interactionEvents");
            if (parcelableArrayList == null) {
                this.n = null;
            } else {
                this.n = new ArrayList(parcelableArrayList.size());
                int size = parcelableArrayList.size();
                for (int i = 0; i < size; i++) {
                    Bundle bundle4 = (Bundle) parcelableArrayList.get(i);
                    if (bundle4 == null) {
                        this.n.add(null);
                    } else {
                        this.n.add(new fsg(bundle4));
                    }
                }
            }
        } else {
            this.m = false;
        }
        if (bundle.containsKey("interactionType")) {
            this.o = true;
            Bundle bundle5 = bundle.getBundle("interactionType");
            if (bundle5 == null) {
                this.q = 0;
            } else {
                int aB = doz.aB(bundle5);
                this.q = aB;
            }
            this.o = false;
        } else {
            this.o = false;
        }
        if (bundle.containsKey("isPrimaryTask")) {
            this.p = bundle.getBoolean("isPrimaryTask");
        }
    }
}
