package defpackage;

import android.content.ComponentName;
/* compiled from: PG */
/* renamed from: boq  reason: default package */
/* loaded from: classes.dex */
public final class boq {
    public final String a;
    public final String b;
    public final String c;

    public boq() {
        throw null;
    }

    public static boq b(String str, String str2, String str3) {
        if (str2 == null || str2.isEmpty()) {
            str2 = null;
        }
        if (str3 == null || str3.isEmpty()) {
            str3 = null;
        }
        return new boq(str, str2, str3);
    }

    public static boq c(ComponentName componentName) {
        return b(componentName.getPackageName(), componentName.getClassName(), null);
    }

    public static boq d(String str) {
        return b(str, null, null);
    }

    public static boq e(boq boqVar, String str) {
        return b(boqVar.a, boqVar.b, str);
    }

    public static boq f(boq boqVar) {
        return b(boqVar.a, boqVar.b, null);
    }

    public final ComponentName a() {
        String str = this.b;
        if (str == null) {
            str = "";
        }
        return new ComponentName(this.a, str);
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof boq) {
            boq boqVar = (boq) obj;
            if (this.a.equals(boqVar.a) && ((str = this.b) != null ? str.equals(boqVar.b) : boqVar.b == null) && ((str2 = this.c) != null ? str2.equals(boqVar.c) : boqVar.c == null)) {
                return true;
            }
        }
        return false;
    }

    public final boolean g() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    public final boolean h() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() ^ 1000003;
        String str = this.b;
        int i = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i2 = ((hashCode2 * 1000003) ^ hashCode) * 1000003;
        String str2 = this.c;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "ContentSelector{packageName=" + this.a + ", activityName=" + this.b + ", resourceId=" + this.c + "}";
    }

    public boq(String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null packageName");
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
