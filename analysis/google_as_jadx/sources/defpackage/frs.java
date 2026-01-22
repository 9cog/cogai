package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: frs  reason: default package */
/* loaded from: classes.dex */
public final class frs {
    public boolean a;
    public String b;
    public boolean c;
    public String d;
    public int e;
    public boolean f;
    public boolean g;
    public fst h;
    public int i;

    public frs() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
        if (r0 == 0) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public frs(Bundle bundle) {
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
        if (bundle.containsKey("invokeRankIndex")) {
            this.e = bundle.getInt("invokeRankIndex");
        }
        if (bundle.containsKey("displayMode")) {
            this.f = true;
            Bundle bundle2 = bundle.getBundle("displayMode");
            if (bundle2 == null) {
                this.i = 0;
            } else {
                int N = dor.N(bundle2.getInt("value"));
                this.i = N;
            }
            this.f = false;
        } else {
            this.f = false;
        }
        if (!bundle.containsKey("actionIntent")) {
            this.g = false;
            return;
        }
        this.g = true;
        Bundle bundle3 = bundle.getBundle("actionIntent");
        if (bundle3 == null) {
            this.h = null;
        } else {
            this.h = new fst(bundle3);
        }
    }
}
