package b3;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import z2.a;
import z2.f;
/* loaded from: classes.dex */
public abstract class h<T extends IInterface> extends c<T> implements a.f {
    private final e F;
    private final Set G;
    private final Account H;

    /* JADX INFO: Access modifiers changed from: protected */
    public h(Context context, Looper looper, int i10, e eVar, a3.c cVar, a3.h hVar) {
        this(context, looper, i.b(context), y2.d.m(), i10, eVar, (a3.c) r.k(cVar), (a3.h) r.k(hVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public h(Context context, Looper looper, int i10, e eVar, f.a aVar, f.b bVar) {
        this(context, looper, i10, eVar, (a3.c) aVar, (a3.h) bVar);
    }

    protected h(Context context, Looper looper, i iVar, y2.d dVar, int i10, e eVar, a3.c cVar, a3.h hVar) {
        super(context, looper, iVar, dVar, i10, cVar == null ? null : new h0(cVar), hVar == null ? null : new i0(hVar), eVar.h());
        this.F = eVar;
        this.H = eVar.a();
        this.G = i0(eVar.c());
    }

    private final Set i0(Set set) {
        Set<Scope> h02 = h0(set);
        for (Scope scope : h02) {
            if (!set.contains(scope)) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return h02;
    }

    @Override // b3.c
    protected final Set<Scope> B() {
        return this.G;
    }

    @Override // z2.a.f
    public Set<Scope> a() {
        return o() ? this.G : Collections.emptySet();
    }

    protected Set<Scope> h0(Set<Scope> set) {
        return set;
    }

    @Override // b3.c
    public final Account t() {
        return this.H;
    }

    @Override // b3.c
    protected Executor v() {
        return null;
    }
}
