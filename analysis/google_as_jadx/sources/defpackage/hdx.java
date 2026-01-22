package defpackage;

import android.util.Base64;
/* compiled from: PG */
/* renamed from: hdx  reason: default package */
/* loaded from: classes.dex */
public abstract class hdx implements hei {
    private static final mjx a = mjx.f(",").h().d();

    private static void p(String str, String str2, Throwable th) {
        ((lnz) ((lnz) ((lnz) hdw.a.h()).i(th)).j("com/google/android/apps/miphone/astrea/common/config/AbstractFlagManager", "logReadWarning", 158, "AbstractFlagManager.java")).G("Failed to get a property for name %s with type %s, returning safe value", str, str2);
    }

    @Override // defpackage.hei
    public final /* synthetic */ lgq a(heh hehVar) {
        return hfc.b(this, hehVar);
    }

    @Override // defpackage.hei
    public final lgq b(heh hehVar, lgq lgqVar) {
        Object obj;
        String o = o(hehVar.a);
        if (o != null) {
            try {
                String str = hehVar.a;
                mrd mrdVar = mrd.a;
                String o2 = o(str);
                if (hgz.ay(o2)) {
                    obj = mrdVar;
                } else {
                    byte[] decode = Base64.decode(o2, 0);
                    mpr parserForType = mrdVar.getParserForType();
                    mnl mnlVar = mnl.a;
                    mpt mptVar = mpt.a;
                    obj = parserForType.h(decode, mnl.a);
                }
                return lgq.j(((mrd) obj).b);
            } catch (IllegalArgumentException | mor unused) {
                ((lnz) ((lnz) hdw.a.f()).j("com/google/android/apps/miphone/astrea/common/config/AbstractFlagManager", "get", 128, "AbstractFlagManager.java")).v("Flag: %s can't be parsed as a StringListParam. Fallback to the string list parsing.", hehVar.a);
                return lgq.i(a.a(o));
            }
        }
        return lgqVar;
    }

    @Override // defpackage.hei
    public final /* synthetic */ Boolean c(heb hebVar) {
        return hfc.c(this, hebVar);
    }

    @Override // defpackage.hei
    public final Boolean d(heb hebVar, Boolean bool) {
        char c;
        String o = o(hebVar.a);
        if (o == null) {
            return bool;
        }
        int hashCode = o.hashCode();
        if (hashCode != 3569038) {
            if (hashCode == 97196323 && o.equals("false")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (o.equals("true")) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                p(hebVar.a, "boolean", new IllegalStateException(a.am(o, "Value ", " is not a valid boolean")));
                return bool;
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.hei
    public final /* synthetic */ Enum e(hec hecVar) {
        return f(hecVar, hecVar.b);
    }

    @Override // defpackage.hei
    public final Enum f(hec hecVar, Enum r7) {
        String o = o(hecVar.a);
        if (o != null) {
            try {
                return Enum.valueOf(hecVar.c, o);
            } catch (IllegalArgumentException e) {
                ((lnz) ((lnz) ((lnz) hdw.a.h()).i(e)).j("com/google/android/apps/miphone/astrea/common/config/AbstractFlagManager", "get", 104, "AbstractFlagManager.java")).G("Received flag value '%s' is not in the values list for enum '%s'. Falling back to defaults.", o, hecVar.c.getName());
            }
        }
        return r7;
    }

    @Override // defpackage.hei
    public final /* synthetic */ Float g(hed hedVar) {
        return hfc.d(this, hedVar);
    }

    @Override // defpackage.hei
    public final Float h(hed hedVar, Float f) {
        String o = o(hedVar.a);
        if (o == null) {
            return f;
        }
        try {
            return Float.valueOf(Float.parseFloat(o));
        } catch (NumberFormatException e) {
            p(hedVar.a, "float", e);
            return f;
        }
    }

    @Override // defpackage.hei
    public final /* synthetic */ Integer i(hee heeVar) {
        return hfc.e(this, heeVar);
    }

    @Override // defpackage.hei
    public final Integer j(hee heeVar, Integer num) {
        String o = o(heeVar.a);
        if (o == null) {
            return num;
        }
        try {
            return Integer.valueOf(Integer.parseInt(o));
        } catch (NumberFormatException e) {
            p(heeVar.a, "integer", e);
            return num;
        }
    }

    @Override // defpackage.hei
    public final /* synthetic */ Long k(hef hefVar) {
        return hfc.f(this, hefVar);
    }

    @Override // defpackage.hei
    public final Long l(hef hefVar, Long l) {
        String o = o(hefVar.a);
        if (o == null) {
            return l;
        }
        try {
            return Long.valueOf(Long.parseLong(o));
        } catch (NumberFormatException e) {
            p(hefVar.a, "long", e);
            return l;
        }
    }

    @Override // defpackage.hei
    public final /* synthetic */ String m(heg hegVar) {
        return hfc.g(this, hegVar);
    }

    @Override // defpackage.hei
    public final String n(heg hegVar, String str) {
        String o = o(hegVar.a);
        if (o == null) {
            return str;
        }
        return o;
    }

    protected abstract String o(String str);
}
