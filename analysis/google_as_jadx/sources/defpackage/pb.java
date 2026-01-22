package defpackage;

import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: pb  reason: default package */
/* loaded from: classes.dex */
public final class pb extends pd implements Iterator {
    final /* synthetic */ pe a;
    private pa b;
    private boolean c = true;

    public pb(pe peVar) {
        this.a = peVar;
    }

    @Override // java.util.Iterator
    /* renamed from: a */
    public final Map.Entry next() {
        pa paVar;
        if (this.c) {
            this.c = false;
            paVar = this.a.b;
        } else {
            pa paVar2 = this.b;
            if (paVar2 != null) {
                paVar = paVar2.c;
            } else {
                paVar = null;
            }
        }
        this.b = paVar;
        return this.b;
    }

    @Override // defpackage.pd
    public final void aM(pa paVar) {
        boolean z;
        pa paVar2 = this.b;
        if (paVar == paVar2) {
            pa paVar3 = paVar2.d;
            this.b = paVar3;
            if (paVar3 == null) {
                z = true;
            } else {
                z = false;
            }
            this.c = z;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c) {
            if (this.a.b != null) {
                return true;
            }
            return false;
        }
        pa paVar = this.b;
        if (paVar != null && paVar.c != null) {
            return true;
        }
        return false;
    }
}
