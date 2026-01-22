package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: lyz  reason: default package */
/* loaded from: classes.dex */
final class lyz extends lyx {
    @Override // defpackage.lyx
    public final int a(lza lzaVar) {
        int i;
        synchronized (lzaVar) {
            i = lzaVar.remaining - 1;
            lzaVar.remaining = i;
        }
        return i;
    }

    @Override // defpackage.lyx
    public final void b(lza lzaVar, Set set) {
        synchronized (lzaVar) {
            if (lzaVar.seenExceptions == null) {
                lzaVar.seenExceptions = set;
            }
        }
    }
}
