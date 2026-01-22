package defpackage;

import android.view.WindowInsetsAnimation;
import com.google.android.material.behavior.SwipeDismissBehavior;
import j$.time.Instant;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: ndp  reason: default package */
/* loaded from: classes.dex */
public final class ndp {
    public Object a;

    public ndp() {
    }

    public final void a() {
        this.a = null;
    }

    public final boolean b() {
        if (this.a == null) {
            return true;
        }
        return false;
    }

    public final void c(int i) {
        Object obj = this.a;
        if (obj != null) {
            dmc dmcVar = (dmc) obj;
            dmcVar.af();
            dmcVar.ai();
            dmcVar.W(i);
        }
        this.a = null;
    }

    public final void d(dmc dmcVar, int i) {
        if (dmcVar == this.a) {
            return;
        }
        c(i);
        this.a = dmcVar;
        dmcVar.L();
        ((dmc) this.a).ah();
        ((dmc) this.a).ag();
    }

    public final bzm e() {
        Object obj = this.a;
        if (obj != null) {
            return new bzm((jcf) obj);
        }
        throw new IllegalStateException("Missing required properties: screenContextEvent");
    }

    public final void f(jcf jcfVar) {
        if (jcfVar != null) {
            this.a = jcfVar;
            return;
        }
        throw new NullPointerException("Null screenContextEvent");
    }

    public final void g(int i) {
        this.a = Integer.valueOf(i | (-16777216));
    }

    public final bdx h() {
        return new bdx(this.a, (byte[]) null);
    }

    public ndp(aco acoVar) {
        this.a = acoVar;
    }

    public ndp(short[] sArr, byte[] bArr) {
        this.a = null;
    }

    public ndp(WindowInsetsAnimation windowInsetsAnimation) {
        this.a = new bdx(new WindowInsetsAnimation(0, null, 0L));
        this.a = new bdx(windowInsetsAnimation);
    }

    public ndp(SwipeDismissBehavior swipeDismissBehavior) {
        swipeDismissBehavior.d = SwipeDismissBehavior.af(0.1f);
        swipeDismissBehavior.e = SwipeDismissBehavior.af(0.6f);
        swipeDismissBehavior.c = 0;
    }

    public ndp(byte[] bArr, char[] cArr) {
        this.a = Optional.empty();
    }

    public ndp(lxu lxuVar) {
        ogo.e(lxuVar, "timeSource");
        Instant now = Instant.now();
        ogo.d(now, "instant(...)");
        this.a = new eyj(now);
    }

    public ndp(byte[] bArr) {
        this.a = Optional.empty();
    }
}
