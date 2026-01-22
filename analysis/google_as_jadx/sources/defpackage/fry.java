package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: fry  reason: default package */
/* loaded from: classes.dex */
public final class fry {
    public boolean a;
    public String b;
    public boolean c;
    public String d;
    public boolean e;
    public String f;
    public boolean g;
    public String h;

    private fry() {
    }

    public fry(Bundle bundle) {
        if (bundle.containsKey("contentUri")) {
            this.a = true;
            this.b = bundle.getString("contentUri");
        } else {
            this.a = false;
        }
        if (bundle.containsKey("targetPackageName")) {
            this.c = true;
            this.d = bundle.getString("targetPackageName");
        } else {
            this.c = false;
        }
        if (bundle.containsKey("targetClassName")) {
            this.e = true;
            this.f = bundle.getString("targetClassName");
        } else {
            this.e = false;
        }
        if (!bundle.containsKey("targetShortcutId")) {
            this.g = false;
            return;
        }
        this.g = true;
        this.h = bundle.getString("targetShortcutId");
    }
}
