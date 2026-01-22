package com.google.android.apps.miphone.aiai.captions.init.impl;

import android.content.Context;
import android.content.IntentFilter;
import com.google.android.apps.miphone.aiai.captions.init.impl.CaptionsAppInitializer;
import j$.util.function.Consumer$CC;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
/* compiled from: PG */
/* loaded from: classes.dex */
public class CaptionsAppInitializer implements bnt {
    public static final lph a = flc.a;
    public final cic b;
    public final crf c;
    public final cji d;
    public final cot e;
    public final cnt f;
    private final cfb h;
    private final Context i;
    private final cto j;
    private final dct l;
    private final cld m;
    private final cly n;
    private final maq o;
    private final AtomicBoolean k = new AtomicBoolean(false);
    private final cos p = new clf(this);
    final cjh g = new clg(this);

    public CaptionsAppInitializer(Context context, cic cicVar, crf crfVar, cfb cfbVar, cji cjiVar, cot cotVar, cto ctoVar, dct dctVar, cnt cntVar, cly clyVar, maq maqVar, cld cldVar) {
        this.i = context;
        this.b = cicVar;
        this.c = crfVar;
        this.h = cfbVar;
        this.d = cjiVar;
        this.e = cotVar;
        this.j = ctoVar;
        this.l = dctVar;
        this.f = cntVar;
        this.n = clyVar;
        this.m = cldVar;
        this.o = maqVar;
    }

    private final boolean e() {
        if (this.d.I() && this.b.d()) {
            return true;
        }
        return false;
    }

    public final void b(boolean z) {
        if (e()) {
            this.j.b(cre.BACKGROUND, true, false, z);
        }
    }

    public final void c(boolean z) {
        if (!e()) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer", "maybeUpdateComponentsManagerAndRegisterListeners", 208, "CaptionsAppInitializer.java")).s("maybeUpdateComponentsManagerAndRegisterListeners(): should not be enabled");
            this.b.h();
            return;
        }
        if (!this.k.getAndSet(true)) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer", "maybeUpdateComponentsManagerAndRegisterListeners", 215, "CaptionsAppInitializer.java")).s("maybeUpdateComponentsManagerAndRegisterListeners(): registering receivers");
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            this.i.registerReceiver(new clj(this.e), intentFilter);
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("android.intent.action.DREAMING_STARTED");
            intentFilter2.addAction("android.intent.action.DREAMING_STOPPED");
            this.i.registerReceiver(new cli(this.e, this.h), intentFilter2);
            this.l.a();
        }
        this.j.b(cre.BACKGROUND, false, z, true);
    }

    public final void d() {
        this.b.g(2);
        this.e.h("Model is not available");
    }

    @Override // defpackage.bnt
    public final void k() {
        this.e.b();
        final cld cldVar = this.m;
        cldVar.c.a(cldVar.h);
        cldVar.d.a(cldVar);
        cldVar.e.ifPresent(new Consumer() { // from class: cla
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ccv ccvVar = (ccv) obj;
                ccvVar.b();
                ccvVar.a(cld.this);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        cldVar.g.registerOnSharedPreferenceChangeListener(cldVar);
        cldVar.f.f(cldVar.g);
        this.e.a(this.p);
        this.d.A(this.g);
        this.b.a();
        mgb.Q(lys.h(maf.q(this.n.a()), new lzc() { // from class: cle
            @Override // defpackage.lzc
            public final man a(Object obj) {
                Set set = (Set) obj;
                ((lpe) ((lpe) CaptionsAppInitializer.a.f()).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer", "initialize", 145, "CaptionsAppInitializer.java")).v("initialize(): check availability of mandatory languages models: %s.", set.toArray());
                return CaptionsAppInitializer.this.c.a(set);
            }
        }, this.o), new clh(this), this.o);
        this.f.z();
        this.f.A();
    }
}
