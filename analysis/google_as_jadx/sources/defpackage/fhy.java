package defpackage;

import j$.util.Map;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: fhy  reason: default package */
/* loaded from: classes.dex */
public final class fhy {
    public final Map a;
    public final AtomicBoolean b;
    public final Map c;
    public final lmp d;
    public boolean e;
    private Set f;

    public fhy(fil filVar) {
        ogo.e(filVar, "echoSettingsRepository");
        this.a = obr.D(new ocb("home", new AtomicBoolean(filVar.c("echo_pref_key_all_apps_suggestions_enabled", true))), new ocb("hotseat", new AtomicBoolean(filVar.c("echo_pref_key_hotseat_suggestions_enabled", true))));
        this.b = new AtomicBoolean(filVar.c("echo_pref_key_master_suggestions_enabled", true));
        this.c = new LinkedHashMap();
        this.d = new lfz();
        this.f = ode.a;
    }

    public final int a(String str) {
        ogo.e(str, "uiSurface");
        return ((Number) Map.EL.getOrDefault(this.c, str, 5)).intValue();
    }

    public final String b(Object obj) {
        String str;
        Object obj2;
        synchronized (this) {
            Iterator it = this.d.d().iterator();
            while (true) {
                str = null;
                if (it.hasNext()) {
                    obj2 = it.next();
                    if (ogo.i(((Map.Entry) obj2).getValue(), obj)) {
                        break;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) obj2;
            if (entry != null) {
                str = (String) entry.getKey();
            }
        }
        return str;
    }

    public final Set c() {
        Set set;
        synchronized (this) {
            if (!this.e) {
                this.f = obr.ax(this.d.v());
                this.e = true;
            }
            set = this.f;
        }
        return set;
    }

    public final Set d(String str) {
        ogo.e(str, "uiSurface");
        return this.d.A(str);
    }

    public final void e(Object obj) {
        Object obj2;
        synchronized (this) {
            Iterator it = this.d.d().iterator();
            while (true) {
                if (it.hasNext()) {
                    obj2 = it.next();
                    if (ogo.i(((Map.Entry) obj2).getValue(), obj)) {
                        break;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) obj2;
            if (entry == null) {
                return;
            }
            this.d.y(entry.getKey(), entry.getValue());
            this.e = false;
        }
    }

    public final boolean f(String str) {
        ogo.e(str, "uiSurface");
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.a.get(str);
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        return this.b.get();
    }

    public final boolean g() {
        return this.d.p("hotseat");
    }
}
