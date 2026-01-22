package j8;

import android.os.Handler;
import android.os.Looper;
import i8.u1;
import i8.w0;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public final class c extends d {
    private volatile c _immediate;

    /* renamed from: g  reason: collision with root package name */
    private final Handler f10972g;

    /* renamed from: h  reason: collision with root package name */
    private final String f10973h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f10974i;

    /* renamed from: j  reason: collision with root package name */
    private final c f10975j;

    public c(Handler handler, String str) {
        this(handler, str, false);
    }

    public /* synthetic */ c(Handler handler, String str, int i10, g gVar) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    private c(Handler handler, String str, boolean z9) {
        super(null);
        this.f10972g = handler;
        this.f10973h = str;
        this.f10974i = z9;
        this._immediate = z9 ? this : null;
        c cVar = this._immediate;
        if (cVar == null) {
            cVar = new c(handler, str, true);
            this._immediate = cVar;
        }
        this.f10975j = cVar;
    }

    private final void U(q7.g gVar, Runnable runnable) {
        u1.c(gVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        w0.b().P(gVar, runnable);
    }

    @Override // i8.g0
    public void P(q7.g gVar, Runnable runnable) {
        if (this.f10972g.post(runnable)) {
            return;
        }
        U(gVar, runnable);
    }

    @Override // i8.g0
    public boolean Q(q7.g gVar) {
        return (this.f10974i && k.a(Looper.myLooper(), this.f10972g.getLooper())) ? false : true;
    }

    @Override // i8.a2
    /* renamed from: V */
    public c S() {
        return this.f10975j;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && ((c) obj).f10972g == this.f10972g;
    }

    public int hashCode() {
        return System.identityHashCode(this.f10972g);
    }

    @Override // i8.a2, i8.g0
    public String toString() {
        String T = T();
        if (T == null) {
            String str = this.f10973h;
            if (str == null) {
                str = this.f10972g.toString();
            }
            if (this.f10974i) {
                return str + ".immediate";
            }
            return str;
        }
        return T;
    }
}
