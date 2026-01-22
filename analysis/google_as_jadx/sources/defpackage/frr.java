package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: frr  reason: default package */
/* loaded from: classes.dex */
public final class frr {
    public boolean a;
    public boolean b;
    public fsp c;
    public boolean d;
    public List e;
    public boolean f;
    public fsm g;
    public boolean h;
    public int i;
    public boolean j;
    public fsc k;
    public int l;
    public int m;

    public frr() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c5, code lost:
        if (r0 == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
        if (r0 == 0) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public frr(Bundle bundle) {
        if (bundle.containsKey("selectionType")) {
            this.a = true;
            Bundle bundle2 = bundle.getBundle("selectionType");
            if (bundle2 == null) {
                this.l = 0;
            } else {
                int L = dor.L(bundle2);
                this.l = L;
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
        if (bundle.containsKey("actionGroupShown")) {
            this.d = true;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("actionGroupShown");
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
                        this.e.add(new fsm(bundle4));
                    }
                }
            }
        } else {
            this.d = false;
        }
        if (bundle.containsKey("actionGroup")) {
            this.f = true;
            Bundle bundle5 = bundle.getBundle("actionGroup");
            if (bundle5 == null) {
                this.g = null;
            } else {
                this.g = new fsm(bundle5);
            }
        } else {
            this.f = false;
        }
        if (bundle.containsKey("userInteraction")) {
            this.h = true;
            Bundle bundle6 = bundle.getBundle("userInteraction");
            if (bundle6 == null) {
                this.m = 0;
            } else {
                int c = fss.c(bundle6.getInt("value"));
                this.m = c;
            }
            this.h = false;
        } else {
            this.h = false;
        }
        if (bundle.containsKey("actionGroupPresentationMode")) {
            this.i = bundle.getInt("actionGroupPresentationMode");
        }
        if (!bundle.containsKey("selection")) {
            this.j = false;
            return;
        }
        this.j = true;
        Bundle bundle7 = bundle.getBundle("selection");
        if (bundle7 == null) {
            this.k = null;
        } else {
            this.k = new fsc(bundle7);
        }
    }
}
