package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.Set;
/* compiled from: PG */
/* renamed from: hjr  reason: default package */
/* loaded from: classes.dex */
public class hjr {
    public final Context a;
    public final String b;
    public final hjn c;
    public final hki d;
    public final int e;
    protected final hkw f;
    public final ico g;
    public final icq h;

    public hjr(Context context, icq icqVar, hjn hjnVar, hjq hjqVar) {
        String str;
        a.x(context, "Null context is not permitted.");
        a.x(hjqVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        a.x(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        if (context != null) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.g = context != null ? new ico(context.getAttributionSource()) : null;
        this.h = icqVar;
        this.c = hjnVar;
        Looper looper = hjqVar.b;
        this.d = new hki(icqVar, hjnVar, str);
        int i = hkp.a;
        hkw b = hkw.b(applicationContext);
        this.f = b;
        this.e = b.h.getAndIncrement();
        hie hieVar = hjqVar.c;
        Handler handler = b.k;
        handler.sendMessage(handler.obtainMessage(7, this));
    }

    public final hlp a() {
        hlp hlpVar = new hlp();
        hlpVar.a = null;
        Set emptySet = Collections.emptySet();
        if (hlpVar.b == null) {
            hlpVar.b = new pv();
        }
        hlpVar.b.addAll(emptySet);
        hlpVar.d = this.a.getClass().getName();
        hlpVar.c = this.a.getPackageName();
        return hlpVar;
    }

    public final hpd b(hlf hlfVar) {
        ico icoVar = new ico((char[]) null);
        hkf hkfVar = new hkf(0, hlfVar, icoVar);
        hkw hkwVar = this.f;
        hla hlaVar = new hla(hkfVar, hkwVar.i.get(), this);
        Handler handler = hkwVar.k;
        handler.sendMessage(handler.obtainMessage(4, hlaVar));
        return (hpd) icoVar.a;
    }
}
