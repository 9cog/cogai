package defpackage;

import android.util.Log;
/* compiled from: PG */
/* renamed from: jkh  reason: default package */
/* loaded from: classes.dex */
public final class jkh {
    private static final bdy b = new bdy((byte[]) null, (char[]) null);
    private static final Object a = new Object();

    public static void a(int i, String str, Object obj) {
        if (str.length() > 23) {
            str = str.substring(0, 23);
        }
        if (obj == null) {
            obj = "null";
        }
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    Log.e(str, (String) obj);
                } else {
                    Log.w(str, (String) obj);
                }
            } else {
                Log.i(str, (String) obj);
            }
        }
        jkg jkgVar = new jkg(i, str, (String) obj);
        bdy bdyVar = b;
        synchronized (bdyVar.a) {
            Object obj2 = bdyVar.a;
            Object[] objArr = ((jkj) obj2).a;
            int i2 = ((jkj) obj2).b;
            objArr[i2] = jkgVar;
            int a2 = jkj.a(i2);
            ((jkj) obj2).b = a2;
            int i3 = ((jkj) obj2).c;
            if (a2 == i3) {
                ((jkj) obj2).c = jkj.a(i3);
                objArr[a2] = null;
            }
        }
        synchronized (a) {
        }
    }
}
