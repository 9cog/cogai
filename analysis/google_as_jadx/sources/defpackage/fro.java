package defpackage;

import android.os.Bundle;
import java.util.List;
/* compiled from: PG */
/* renamed from: fro  reason: default package */
/* loaded from: classes.dex */
public final class fro {
    public boolean a;
    public List b;
    public boolean c;
    public String d;
    public boolean e;
    public int f;
    public boolean g;
    public String h;
    public boolean i;
    public int j;
    public int k;

    public fro() {
    }

    public final void a(String str) {
        boolean z;
        this.d = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
    }

    public final void b(String str) {
        boolean z;
        this.h = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
    }

    public final void c(List list) {
        boolean z;
        this.b = list;
        if (list != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
    }

    public final void d(int i) {
        boolean z;
        this.k = i;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
        if (r0 == 0) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fro(Bundle bundle) {
        if (bundle.containsKey("rectIndices")) {
            this.a = true;
            this.b = bundle.getIntegerArrayList("rectIndices");
        } else {
            this.a = false;
        }
        if (bundle.containsKey("id")) {
            this.c = true;
            this.d = bundle.getString("id");
        } else {
            this.c = false;
        }
        if (bundle.containsKey("isSmartSelection")) {
            this.e = bundle.getBoolean("isSmartSelection");
        }
        if (bundle.containsKey("suggestedPresentationMode")) {
            this.f = bundle.getInt("suggestedPresentationMode");
        }
        if (bundle.containsKey("opaquePayload")) {
            this.g = true;
            this.h = bundle.getString("opaquePayload");
        } else {
            this.g = false;
        }
        if (bundle.containsKey("interactionType")) {
            this.i = true;
            Bundle bundle2 = bundle.getBundle("interactionType");
            if (bundle2 == null) {
                this.k = 0;
            } else {
                int aB = doz.aB(bundle2);
                this.k = aB;
            }
            this.i = false;
        } else {
            this.i = false;
        }
        if (bundle.containsKey("contentGroupIndex")) {
            this.j = bundle.getInt("contentGroupIndex");
        }
    }
}
