package defpackage;

import android.os.Bundle;
import java.util.List;
/* compiled from: PG */
/* renamed from: frx  reason: default package */
/* loaded from: classes.dex */
public final class frx {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public String f;
    public boolean g;
    public String h;
    public boolean i;
    public String j;
    public boolean k;
    public List l;
    public int m;

    public frx() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
        if (r0 == 0) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public frx(Bundle bundle) {
        if (bundle.containsKey("userInteraction")) {
            this.a = true;
            Bundle bundle2 = bundle.getBundle("userInteraction");
            if (bundle2 == null) {
                this.m = 0;
            } else {
                int M = dor.M(bundle2.getInt("value"));
                this.m = M;
            }
            this.a = false;
        } else {
            this.a = false;
        }
        if (bundle.containsKey("overviewPresentationMode")) {
            this.b = bundle.getInt("overviewPresentationMode");
        }
        if (bundle.containsKey("numSelectionsSuggested")) {
            this.c = bundle.getInt("numSelectionsSuggested");
        }
        if (bundle.containsKey("numSelectionsInitialized")) {
            this.d = bundle.getInt("numSelectionsInitialized");
        }
        if (bundle.containsKey("overviewSessionId")) {
            this.e = true;
            this.f = bundle.getString("overviewSessionId");
        } else {
            this.e = false;
        }
        if (bundle.containsKey("taskSnapshotSessionId")) {
            this.g = true;
            this.h = bundle.getString("taskSnapshotSessionId");
        } else {
            this.g = false;
        }
        if (bundle.containsKey("primaryTaskAppComponentName")) {
            this.i = true;
            this.j = bundle.getString("primaryTaskAppComponentName");
        } else {
            this.i = false;
        }
        if (!bundle.containsKey("taskAppComponentNameList")) {
            this.k = false;
            return;
        }
        this.k = true;
        this.l = bundle.getStringArrayList("taskAppComponentNameList");
    }
}
