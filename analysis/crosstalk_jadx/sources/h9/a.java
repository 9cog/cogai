package h9;

import android.content.Intent;
import g9.g;
import java.util.Calendar;
import java.util.Map;
import k9.d;
import me.carda.awesome_notifications.core.enumerators.k;
/* loaded from: classes.dex */
public class a extends b {

    /* renamed from: g0  reason: collision with root package name */
    public String f9641g0;

    /* renamed from: h0  reason: collision with root package name */
    public String f9642h0;

    /* renamed from: i0  reason: collision with root package name */
    public boolean f9643i0;

    /* renamed from: j0  reason: collision with root package name */
    public Boolean f9644j0;

    /* renamed from: k0  reason: collision with root package name */
    public k f9645k0;

    /* renamed from: l0  reason: collision with root package name */
    public k f9646l0;

    /* renamed from: m0  reason: collision with root package name */
    public Calendar f9647m0;

    /* renamed from: n0  reason: collision with root package name */
    public Calendar f9648n0;

    public a() {
        this.f9643i0 = true;
        this.f9644j0 = Boolean.TRUE;
    }

    public a(g gVar, Intent intent) {
        super(gVar, intent);
        this.f9643i0 = true;
        this.f9644j0 = Boolean.TRUE;
        this.f9644j0 = Boolean.valueOf(intent.getBooleanExtra("isAuthenticationRequired", false));
        this.f9643i0 = this.C.booleanValue();
    }

    @Override // h9.b, g9.g, g9.a
    public String O() {
        return N();
    }

    @Override // h9.b, g9.g, g9.a
    public Map<String, Object> P() {
        Map<String, Object> P = super.P();
        G("actionLifeCycle", P, this.f9645k0);
        G("dismissedLifeCycle", P, this.f9646l0);
        G("buttonKeyPressed", P, this.f9641g0);
        G("buttonKeyInput", P, this.f9642h0);
        H("actionDate", P, this.f9647m0);
        H("dismissedDate", P, this.f9648n0);
        G("isAuthenticationRequired", P, this.f9644j0);
        return P;
    }

    @Override // h9.b, g9.g, g9.a
    /* renamed from: d0 */
    public a c(String str) {
        return (a) super.M(str);
    }

    @Override // h9.b, g9.g, g9.a
    /* renamed from: e0 */
    public a d(Map<String, Object> map) {
        super.d(map);
        this.f9641g0 = j(map, "buttonKeyPressed", String.class, null);
        this.f9642h0 = j(map, "buttonKeyInput", String.class, null);
        this.f9647m0 = k(map, "actionDate", Calendar.class, null);
        this.f9648n0 = k(map, "dismissedDate", Calendar.class, null);
        this.f9645k0 = y(map, "actionLifeCycle", k.class, null);
        this.f9646l0 = y(map, "dismissedLifeCycle", k.class, null);
        this.f9644j0 = e(map, "isAuthenticationRequired", Boolean.class, Boolean.FALSE);
        return this;
    }

    public void f0(k kVar) {
        d g10 = d.g();
        try {
            this.f9646l0 = kVar;
            this.f9648n0 = g10.f(g10.k());
        } catch (b9.a e10) {
            e10.printStackTrace();
        }
    }

    public void g0(k kVar) {
        d g10 = d.g();
        try {
            this.f9645k0 = kVar;
            this.f9647m0 = g10.f(g10.k());
        } catch (b9.a e10) {
            e10.printStackTrace();
        }
    }
}
