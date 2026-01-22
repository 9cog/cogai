package f9;

import android.content.Context;
import android.content.SharedPreferences;
import g9.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class p<T extends g9.a> {

    /* renamed from: e  reason: collision with root package name */
    private static String f8932e;

    /* renamed from: a  reason: collision with root package name */
    private final Class<T> f8933a;

    /* renamed from: b  reason: collision with root package name */
    private z8.g f8934b;

    /* renamed from: c  reason: collision with root package name */
    private String f8935c;

    /* renamed from: d  reason: collision with root package name */
    private final k9.o f8936d;

    public p(k9.o oVar, String str, Class<T> cls, String str2) {
        this.f8935c = "default";
        this.f8933a = cls;
        this.f8936d = oVar;
        String str3 = "sharedManager." + str + "." + str2;
        try {
            this.f8935c = oVar.a(str3);
        } catch (Exception e10) {
            this.f8935c = str3;
            b9.b.e().h("SharedManager", "SHARED_PREFERENCES_NOT_AVAILABLE", "SharedManager could not be correctly initialized: " + e10.getMessage(), "initialization." + str3);
        }
    }

    private z8.g b(Context context, SharedPreferences sharedPreferences) {
        if (this.f8934b.l(context, "conv", this.f8935c, false)) {
            return this.f8934b;
        }
        if (this.f8934b.P(context, this.f8935c) == 0) {
            try {
                Map<String, ?> all = sharedPreferences.getAll();
                if (all != null) {
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof String) {
                            this.f8934b.O(context, this.f8935c, key, (String) value);
                        }
                    }
                }
            } catch (Exception e10) {
                throw b9.b.e().b("SharedManager", "SHARED_PREFERENCES_NOT_AVAILABLE", "sharedPreferences.getAllObjects", e10);
            }
        }
        this.f8934b.J(context, "conv", this.f8935c, true);
        return this.f8934b;
    }

    private z8.g e(Context context) {
        z8.i.a(context);
        if (f8932e == null) {
            f8932e = t8.a.K(context);
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(this.f8935c, 0);
        if (sharedPreferences != null) {
            if (this.f8934b == null) {
                this.f8934b = z8.g.n(context);
            }
            return b(context, sharedPreferences);
        }
        throw b9.b.e().c("SharedManager", "SHARED_PREFERENCES_NOT_AVAILABLE", "SharedPreferences.getSharedPreferences is not available", "sharedPreferences.getSharedInstance");
    }

    public boolean a(Context context) {
        try {
            e(context).b(context);
            return true;
        } catch (Exception e10) {
            throw b9.b.e().b("SharedManager", "SHARED_PREFERENCES_NOT_AVAILABLE", "sharedPreferences.commit", e10);
        }
    }

    public T c(Context context, String str, String str2) {
        try {
            String v9 = e(context).v(context, str, str2, null);
            if (this.f8936d.e(v9).booleanValue()) {
                return null;
            }
            T t9 = (T) this.f8933a.newInstance().c(v9);
            if (t9 != null) {
                return t9;
            }
            return null;
        } catch (b9.a e10) {
            throw e10;
        } catch (Exception e11) {
            throw b9.b.e().b("SharedManager", "SHARED_PREFERENCES_NOT_AVAILABLE", "sharedPreferences.get", e11);
        }
    }

    public List<T> d(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            for (Map.Entry<String, String> entry : e(context).i(context, str).entrySet()) {
                String value = entry.getValue();
                if (value instanceof String) {
                    try {
                        arrayList.add(this.f8933a.newInstance().c(value));
                    } catch (Exception e10) {
                        b9.b.e().g("SharedManager", "SHARED_PREFERENCES_NOT_AVAILABLE", "sharedPreferences.getAllObjects", e10);
                    }
                }
            }
            return arrayList;
        } catch (Exception e11) {
            throw b9.b.e().b("SharedManager", "SHARED_PREFERENCES_NOT_AVAILABLE", "sharedPreferences.getAllObjects", e11);
        }
    }

    public Boolean f(Context context, String str, String str2) {
        try {
            e(context).I(context, str, str2);
            return Boolean.TRUE;
        } catch (b9.a e10) {
            throw e10;
        } catch (Exception e11) {
            throw b9.b.e().b("SharedManager", "SHARED_PREFERENCES_NOT_AVAILABLE", "sharedPreferences.remove", e11);
        }
    }

    public Boolean g(Context context, String str) {
        try {
            e(context).F(context, str);
            return Boolean.TRUE;
        } catch (b9.a e10) {
            throw e10;
        } catch (Exception e11) {
            throw b9.b.e().b("SharedManager", "SHARED_PREFERENCES_NOT_AVAILABLE", "sharedPreferences.removeAll", e11);
        }
    }

    public Boolean h(Context context, String str, String str2, T t9) {
        try {
            e(context).O(context, str, str2, t9.O());
            return Boolean.TRUE;
        } catch (b9.a e10) {
            throw e10;
        } catch (Exception e11) {
            throw b9.b.e().b("SharedManager", "SHARED_PREFERENCES_NOT_AVAILABLE", "sharedPreferences.set", e11);
        }
    }
}
