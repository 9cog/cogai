package defpackage;

import android.util.Log;
/* compiled from: PG */
/* renamed from: kgk  reason: default package */
/* loaded from: classes.dex */
public final class kgk {
    public static final kgk a = new kgk();
    public final String b;

    public kgk() {
        hgz.ab(true, "Android Logging mandates tags be less than 23 characters.");
        this.b = "VisionKit";
    }

    public final String a(String str, Object... objArr) {
        if (objArr.length > 0) {
            return String.format(str, objArr);
        }
        return str;
    }

    public final String b(Object obj, String str, Object... objArr) {
        String str2;
        String a2 = a(str, objArr);
        if (obj instanceof String) {
            str2 = (String) obj;
        } else {
            String name = obj.getClass().getName();
            if (obj instanceof Class) {
                name = ((Class) obj).getName();
            }
            String[] split = name.split("\\.");
            int length = split.length;
            if (length == 0) {
                str2 = "";
            } else {
                str2 = split[length - 1];
            }
        }
        return "[" + str2 + "] " + a2;
    }

    public final void c(Object obj, String str, Object... objArr) {
        if (d(2)) {
            b(obj, str, objArr);
        }
    }

    public final boolean d(int i) {
        if (Log.isLoggable(this.b, i)) {
            return true;
        }
        return false;
    }
}
