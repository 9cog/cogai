package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: jbg  reason: default package */
/* loaded from: classes.dex */
public final class jbg {
    public final Object a;
    public final Object b;
    public final Object c;
    public Object d;
    public final Object e;

    public jbg() {
        throw null;
    }

    private final void d() {
        boolean z;
        agn agnVar = agn.WRITE_AHEAD_LOGGING;
        ajr a = a();
        if (a != null) {
            if (((afn) this.c).f == agnVar) {
                z = true;
            } else {
                z = false;
            }
            a.c(z);
        }
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [ajr, java.lang.Object] */
    public final ajr a() {
        Object obj = this.b;
        if (true != (obj instanceof aia)) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        return ((aia) obj).b.a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ajm, java.lang.Object] */
    public final boolean b() {
        ?? r0 = this.d;
        if (r0 != 0) {
            return r0.j();
        }
        return false;
    }

    public final void c(bdx bdxVar) {
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        wp.x(bdxVar, yf.f(((agt) this.a).b));
    }

    public jbg(afn afnVar, agt agtVar) {
        this.c = afnVar;
        this.a = agtVar;
        this.e = afnVar.d;
        ajo i = wq.i(afnVar.a);
        i.a = afnVar.b;
        i.b = new agj(this, agtVar.a);
        this.b = new aia(new bdx(afnVar.c.a(i.a())));
        d();
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [ajr, java.lang.Object] */
    public jbg(afn afnVar, oft oftVar) {
        this.c = afnVar;
        this.a = new agi();
        this.e = afnVar.d;
        List an = obr.an(afnVar.d, new agl(new agk(this)));
        Context context = afnVar.a;
        String str = afnVar.b;
        ajq ajqVar = afnVar.c;
        bdx bdxVar = afnVar.n;
        boolean z = afnVar.e;
        agn agnVar = afnVar.f;
        Executor executor = afnVar.g;
        Executor executor2 = afnVar.h;
        boolean z2 = afnVar.i;
        boolean z3 = afnVar.j;
        Set set = afnVar.k;
        List list = afnVar.l;
        List list2 = afnVar.m;
        ogo.e(context, "context");
        ogo.e(agnVar, "journalMode");
        this.b = new aia(new bdx((ajr) oftVar.a(new afn(context, str, ajqVar, bdxVar, an, z, agnVar, executor, executor2, z2, z3, set, list, list2))));
        d();
    }

    public jbg(Drawable.Callback callback) {
        this.a = new bch();
        this.e = new HashMap();
        this.b = new HashMap();
        this.d = ".ttf";
        if (!(callback instanceof View)) {
            bfq.a("LottieDrawable must be inside of a view for images to work.");
            this.c = null;
            return;
        }
        this.c = ((View) callback).getContext().getAssets();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Map, java.lang.Object] */
    public jbg(jbg jbgVar) {
        this((String) jbgVar.a);
        this.d = jbgVar.d;
        this.c = jbgVar.c;
        this.b.addAll(jbgVar.b);
        this.e.putAll(jbgVar.e);
    }

    public jbg(String str) {
        this.a = str;
        this.d = "";
        this.c = jbl.a;
        this.b = new ArrayList();
        this.e = new LinkedHashMap();
    }
}
