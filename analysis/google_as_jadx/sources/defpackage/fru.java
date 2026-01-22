package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: fru  reason: default package */
/* loaded from: classes.dex */
public final class fru {
    public boolean a;
    public int b;
    public boolean c;
    public String d;
    public boolean e;
    public List f;
    public int g;

    private fru() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x003d, code lost:
        if (r1 == 0) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fru(Bundle bundle) {
        int i;
        if (bundle.containsKey("feedbackType")) {
            this.a = true;
            Bundle bundle2 = bundle.getBundle("feedbackType");
            if (bundle2 == null) {
                this.g = 0;
            } else {
                int i2 = bundle2.getInt("value");
                if (i2 == 0) {
                    i = 1;
                } else {
                    i = 2;
                    if (i2 != 1) {
                        int i3 = 3;
                        if (i2 != 2) {
                            i = 4;
                            if (i2 != 3) {
                                i3 = 5;
                                if (i2 != 4) {
                                    i = i2 == 5 ? 6 : 0;
                                }
                            }
                        }
                        i = i3;
                    }
                }
                this.g = i;
            }
            this.a = false;
        } else {
            this.a = false;
        }
        if (bundle.containsKey("itemId")) {
            this.b = bundle.getInt("itemId");
        }
        if (bundle.containsKey("text")) {
            this.c = true;
            this.d = bundle.getString("text");
        } else {
            this.c = false;
        }
        if (!bundle.containsKey("actionFeedback")) {
            this.e = false;
            return;
        }
        this.e = true;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("actionFeedback");
        if (parcelableArrayList == null) {
            this.f = null;
            return;
        }
        this.f = new ArrayList(parcelableArrayList.size());
        int size = parcelableArrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            Bundle bundle3 = (Bundle) parcelableArrayList.get(i4);
            if (bundle3 == null) {
                this.f.add(null);
            } else {
                this.f.add(new frt(bundle3));
            }
        }
    }
}
