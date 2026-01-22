package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: fsw  reason: default package */
/* loaded from: classes.dex */
public final class fsw {
    public boolean a;
    public boolean b;
    public boolean c;
    public int d;
    public Object e;
    public Object f;

    public fsw() {
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List, java.lang.Object] */
    public final Bundle a() {
        Bundle bundle = new Bundle();
        int i = this.d;
        if (i == 0) {
            bundle.putBundle("errorCode", null);
        } else {
            bundle.putBundle("errorCode", fss.a(i));
        }
        bundle.putString("errorMesssage", (String) this.e);
        ?? r1 = this.f;
        if (r1 == 0) {
            bundle.putParcelableArrayList("setupFlags", null);
        } else {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(r1.size());
            for (fss fssVar : this.f) {
                if (fssVar == null) {
                    arrayList.add(null);
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("name", fssVar.b);
                    bundle2.putString("value", fssVar.d);
                    arrayList.add(bundle2);
                }
            }
            bundle.putParcelableArrayList("setupFlags", arrayList);
        }
        return bundle;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
        if (r0 == 0) goto L31;
     */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fsw(Bundle bundle) {
        if (bundle.containsKey("errorCode")) {
            this.a = true;
            Bundle bundle2 = bundle.getBundle("errorCode");
            if (bundle2 == null) {
                this.d = 0;
            } else {
                int b = fss.b(bundle2.getInt("value"));
                this.d = b;
            }
            this.a = false;
        } else {
            this.a = false;
        }
        if (bundle.containsKey("errorMesssage")) {
            this.b = true;
            this.e = bundle.getString("errorMesssage");
        } else {
            this.b = false;
        }
        if (!bundle.containsKey("setupFlags")) {
            this.c = false;
            return;
        }
        this.c = true;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("setupFlags");
        if (parcelableArrayList == null) {
            this.f = null;
            return;
        }
        this.f = new ArrayList(parcelableArrayList.size());
        int size = parcelableArrayList.size();
        for (int i = 0; i < size; i++) {
            Bundle bundle3 = (Bundle) parcelableArrayList.get(i);
            if (bundle3 == null) {
                this.f.add(null);
            } else {
                this.f.add(new fss(bundle3));
            }
        }
    }

    public fsw(Bundle bundle, byte[] bArr) {
        if (bundle.containsKey("iconUri")) {
            this.c = true;
            this.f = bundle.getString("iconUri");
        } else {
            this.c = false;
        }
        if (bundle.containsKey("appPackage")) {
            this.b = true;
            Bundle bundle2 = bundle.getBundle("appPackage");
            if (bundle2 == null) {
                this.e = null;
            } else {
                this.e = new mjc(bundle2, null);
            }
        } else {
            this.b = false;
        }
        if (!bundle.containsKey("appIconType")) {
            this.a = false;
            return;
        }
        this.a = true;
        Bundle bundle3 = bundle.getBundle("appIconType");
        if (bundle3 == null) {
            this.d = 0;
        } else {
            int O = dor.O(bundle3.getInt("value"));
            this.d = O;
            if (O != 0) {
                return;
            }
        }
        this.a = false;
    }
}
