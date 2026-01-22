package me.carda.awesome_notifications.core.managers;

import androidx.lifecycle.g;
import androidx.lifecycle.k;
import androidx.lifecycle.t;
import androidx.lifecycle.w;
import d9.d;
import java.util.ArrayList;
import java.util.List;
import t8.a;
/* loaded from: classes.dex */
public class LifeCycleManager implements k {

    /* renamed from: i  reason: collision with root package name */
    protected static me.carda.awesome_notifications.core.enumerators.k f11822i = me.carda.awesome_notifications.core.enumerators.k.Terminated;

    /* renamed from: j  reason: collision with root package name */
    static LifeCycleManager f11823j;

    /* renamed from: e  reason: collision with root package name */
    List<d> f11824e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    boolean f11825f = false;

    /* renamed from: g  reason: collision with root package name */
    boolean f11826g = false;

    /* renamed from: h  reason: collision with root package name */
    boolean f11827h = true;

    private LifeCycleManager() {
    }

    public static me.carda.awesome_notifications.core.enumerators.k a() {
        return f11822i;
    }

    public static LifeCycleManager c() {
        if (f11823j == null) {
            f11823j = new LifeCycleManager();
        }
        return f11823j;
    }

    public void d(me.carda.awesome_notifications.core.enumerators.k kVar) {
        for (d dVar : this.f11824e) {
            dVar.b(kVar);
        }
    }

    public void e() {
        if (this.f11825f) {
            return;
        }
        this.f11825f = true;
        w.l().getLifecycle().a(this);
        if (a.f15586h.booleanValue()) {
            e9.a.a("LifeCycleManager", "LiceCycleManager listener successfully attached to Android");
        }
    }

    public LifeCycleManager f(d dVar) {
        this.f11824e.add(dVar);
        return this;
    }

    public LifeCycleManager h(d dVar) {
        this.f11824e.remove(dVar);
        return this;
    }

    public void i(me.carda.awesome_notifications.core.enumerators.k kVar) {
        me.carda.awesome_notifications.core.enumerators.k kVar2 = f11822i;
        if (kVar2 == kVar) {
            return;
        }
        this.f11826g = this.f11826g || kVar2 == me.carda.awesome_notifications.core.enumerators.k.Foreground;
        f11822i = kVar;
        d(kVar);
        if (a.f15586h.booleanValue()) {
            e9.a.a("LifeCycleManager", "App is now " + kVar);
        }
    }

    @t(g.a.ON_CREATE)
    public void onCreated() {
        i(this.f11826g ? me.carda.awesome_notifications.core.enumerators.k.Background : me.carda.awesome_notifications.core.enumerators.k.Terminated);
    }

    @t(g.a.ON_DESTROY)
    public void onDestroyed() {
        i(me.carda.awesome_notifications.core.enumerators.k.Terminated);
    }

    @t(g.a.ON_PAUSE)
    public void onPaused() {
        i(me.carda.awesome_notifications.core.enumerators.k.Foreground);
    }

    @t(g.a.ON_RESUME)
    public void onResumed() {
        i(me.carda.awesome_notifications.core.enumerators.k.Foreground);
    }

    @t(g.a.ON_START)
    public void onStarted() {
        i(this.f11826g ? me.carda.awesome_notifications.core.enumerators.k.Background : me.carda.awesome_notifications.core.enumerators.k.Terminated);
    }

    @t(g.a.ON_STOP)
    public void onStopped() {
        i(me.carda.awesome_notifications.core.enumerators.k.Background);
    }
}
