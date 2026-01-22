package defpackage;

import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
/* compiled from: PG */
/* renamed from: nxn  reason: default package */
/* loaded from: classes.dex */
public final class nxn {
    public final Object a;
    public int b;
    public Object c;

    public nxn(Object obj) {
        this.a = obj;
    }

    public static String a(String str, int i) {
        int c = doz.c(str, new Object[0]);
        Object[] objArr = new Object[c];
        doz.c(str, objArr);
        HashMap hashMap = new HashMap();
        hashMap.put("NAMESPACE", "captions_i18n_v0");
        hashMap.put("VERSION", Integer.toString(i));
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < c; i2++) {
            try {
                Object obj = objArr[i2];
                if (obj instanceof dyp) {
                    dyp dypVar = (dyp) obj;
                    Object obj2 = hashMap.get(dypVar.a);
                    if (obj2 != null) {
                        sb.append((CharSequence) obj2.toString());
                    } else {
                        throw new dyq(dypVar.a);
                    }
                } else {
                    sb.append((CharSequence) obj.toString());
                }
            } catch (IOException unused) {
                throw new AssertionError("StringBuilder does not throw IOException");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [cji, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [cji, java.lang.Object] */
    public final Set b() {
        HashSet hashSet = new HashSet();
        if (!this.a.ac()) {
            hashSet.add("input_predictions");
        }
        if (this.a.aj()) {
            hashSet.add("asr");
        }
        return hashSet;
    }

    public nxn(cji cjiVar) {
        this.a = cjiVar;
        this.b = cjiVar.i();
        this.c = a(cjiVar.q(), this.b);
    }
}
