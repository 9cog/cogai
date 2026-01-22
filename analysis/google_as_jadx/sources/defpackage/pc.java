package defpackage;

import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: pc  reason: default package */
/* loaded from: classes.dex */
public abstract class pc extends pd implements Iterator {
    pa a;
    pa b;

    public pc(pa paVar, pa paVar2) {
        this.a = paVar2;
        this.b = paVar;
    }

    private final pa d() {
        pa paVar = this.b;
        pa paVar2 = this.a;
        if (paVar != paVar2 && paVar2 != null) {
            return b(paVar);
        }
        return null;
    }

    public abstract pa a(pa paVar);

    @Override // defpackage.pd
    public final void aM(pa paVar) {
        if (this.a == paVar && paVar == this.b) {
            this.b = null;
            this.a = null;
        }
        pa paVar2 = this.a;
        if (paVar2 == paVar) {
            this.a = a(paVar2);
        }
        if (this.b == paVar) {
            this.b = d();
        }
    }

    public abstract pa b(pa paVar);

    @Override // java.util.Iterator
    /* renamed from: c */
    public final Map.Entry next() {
        pa paVar = this.b;
        this.b = d();
        return paVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b != null) {
            return true;
        }
        return false;
    }
}
