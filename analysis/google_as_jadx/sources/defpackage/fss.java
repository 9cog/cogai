package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: fss  reason: default package */
/* loaded from: classes.dex */
public final class fss {
    public boolean a;
    public String b;
    public boolean c;
    public String d;

    public fss() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("value", i - 1);
        return bundle;
    }

    public static /* synthetic */ int b(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        return 0;
    }

    public static /* synthetic */ int c(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        return 0;
    }

    public static /* synthetic */ int d(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (i == 5) {
            return 6;
        }
        if (i == 6) {
            return 7;
        }
        if (i == 7) {
            return 8;
        }
        return 0;
    }

    public fss(Bundle bundle) {
        if (bundle.containsKey("name")) {
            this.a = true;
            this.b = bundle.getString("name");
        } else {
            this.a = false;
        }
        if (!bundle.containsKey("value")) {
            this.c = false;
            return;
        }
        this.c = true;
        this.d = bundle.getString("value");
    }

    public fss(Bundle bundle, byte[] bArr) {
        if (bundle.containsKey("displayText")) {
            this.a = true;
            this.b = bundle.getString("displayText");
        } else {
            this.a = false;
        }
        if (!bundle.containsKey("subtitle")) {
            this.c = false;
            return;
        }
        this.c = true;
        this.d = bundle.getString("subtitle");
    }
}
