package kotlin.coroutines.jvm.internal;

import q7.g;
/* loaded from: classes.dex */
public abstract class d extends a {
    private final q7.g _context;
    private transient q7.d<Object> intercepted;

    public d(q7.d<Object> dVar) {
        this(dVar, dVar != null ? dVar.getContext() : null);
    }

    public d(q7.d<Object> dVar, q7.g gVar) {
        super(dVar);
        this._context = gVar;
    }

    @Override // q7.d
    public q7.g getContext() {
        q7.g gVar = this._context;
        kotlin.jvm.internal.k.b(gVar);
        return gVar;
    }

    public final q7.d<Object> intercepted() {
        q7.d<Object> dVar = this.intercepted;
        if (dVar == null) {
            q7.e eVar = (q7.e) getContext().b(q7.e.f14061d);
            if (eVar == null || (dVar = eVar.G(this)) == null) {
                dVar = this;
            }
            this.intercepted = dVar;
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.coroutines.jvm.internal.a
    public void releaseIntercepted() {
        q7.d<?> dVar = this.intercepted;
        if (dVar != null && dVar != this) {
            g.b b10 = getContext().b(q7.e.f14061d);
            kotlin.jvm.internal.k.b(b10);
            ((q7.e) b10).r(dVar);
        }
        this.intercepted = c.f11444e;
    }
}
