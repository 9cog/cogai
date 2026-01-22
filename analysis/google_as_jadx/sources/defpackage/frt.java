package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: frt  reason: default package */
/* loaded from: classes.dex */
public final class frt {
    public boolean a;
    public String b;
    public int c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;

    private frt() {
    }

    public frt(Bundle bundle) {
        if (bundle.containsKey("actionToken")) {
            this.a = true;
            this.b = bundle.getString("actionToken");
        } else {
            this.a = false;
        }
        if (bundle.containsKey("rank")) {
            this.c = bundle.getInt("rank");
        }
        if (bundle.containsKey("isClicked")) {
            this.d = bundle.getBoolean("isClicked");
        }
        if (bundle.containsKey("isPinned")) {
            this.e = bundle.getBoolean("isPinned");
        }
        if (bundle.containsKey("isOverflow")) {
            this.f = bundle.getBoolean("isOverflow");
        }
        if (bundle.containsKey("isSelectedText")) {
            this.g = bundle.getBoolean("isSelectedText");
        }
    }
}
