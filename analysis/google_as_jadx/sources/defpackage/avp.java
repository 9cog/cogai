package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: avp  reason: default package */
/* loaded from: classes.dex */
public final class avp implements aue, aqt {
    public static final String a = apt.a("SystemFgDispatcher");
    public static final /* synthetic */ int k = 0;
    public final ask b;
    final Object c = new Object();
    awe d;
    final Map e;
    final Map f;
    final Map g;
    public avo h;
    public final anm i;
    final bdx j;
    private final Context l;

    public avp(Context context) {
        this.l = context;
        ask c = ask.c(context);
        this.b = c;
        this.i = c.j;
        this.d = null;
        this.e = new LinkedHashMap();
        this.g = new HashMap();
        this.f = new HashMap();
        this.j = new bdx(c.k);
        c.f.a(this);
    }

    @Override // defpackage.aqt
    public final void a(awe aweVar, boolean z) {
        olm olmVar;
        Map.Entry entry;
        synchronized (this.c) {
            if (((awp) this.f.remove(aweVar)) != null) {
                olmVar = (olm) this.g.remove(aweVar);
            } else {
                olmVar = null;
            }
            if (olmVar != null) {
                olmVar.s(null);
            }
        }
        aph aphVar = (aph) this.e.remove(aweVar);
        if (aweVar.equals(this.d)) {
            if (this.e.size() > 0) {
                Iterator it = this.e.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                }
                this.d = (awe) entry.getKey();
                if (this.h != null) {
                    aph aphVar2 = (aph) entry.getValue();
                    this.h.c(aphVar2.a, aphVar2.b, aphVar2.c);
                    this.h.a(aphVar2.a);
                }
            } else {
                this.d = null;
            }
        }
        avo avoVar = this.h;
        if (aphVar != null && avoVar != null) {
            apt.b();
            int i = aphVar.a;
            Objects.toString(aweVar);
            int i2 = aphVar.b;
            avoVar.a(aphVar.a);
        }
    }

    public final void b(Intent intent) {
        if (this.h != null) {
            int i = 0;
            int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
            int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
            awe aweVar = new awe(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_GENERATION", 0));
            Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
            apt.b();
            if (notification != null) {
                aph aphVar = new aph(intExtra, notification, intExtra2);
                this.e.put(aweVar, aphVar);
                aph aphVar2 = (aph) this.e.get(this.d);
                if (aphVar2 == null) {
                    this.d = aweVar;
                } else {
                    this.h.b(intExtra, notification);
                    for (Map.Entry entry : this.e.entrySet()) {
                        i |= ((aph) entry.getValue()).b;
                    }
                    aphVar = new aph(aphVar2.a, aphVar2.c, i);
                }
                this.h.c(aphVar.a, aphVar.b, aphVar.c);
                return;
            }
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
    }

    public final void c() {
        this.h = null;
        synchronized (this.c) {
            for (olm olmVar : this.g.values()) {
                olmVar.s(null);
            }
        }
        this.b.f.b(this);
    }

    public final void d(int i) {
        apt.b();
        Log.i(a, a.ak(i, "Foreground service timed out, FGS type: "));
        for (Map.Entry entry : this.e.entrySet()) {
            if (((aph) entry.getValue()).b == i) {
                this.b.g((awe) entry.getKey(), -128);
            }
        }
        avo avoVar = this.h;
        if (avoVar != null) {
            avoVar.d();
        }
    }

    @Override // defpackage.aue
    public final void e(awp awpVar, wn wnVar) {
        if (wnVar instanceof atx) {
            String str = awpVar.a;
            apt.b();
            this.b.g(wn.P(awpVar), ((atx) wnVar).a);
        }
    }
}
