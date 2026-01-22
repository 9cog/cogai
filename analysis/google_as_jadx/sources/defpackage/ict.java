package defpackage;

import java.io.File;
/* compiled from: PG */
/* renamed from: ict  reason: default package */
/* loaded from: classes.dex */
public final class ict {
    public final Object a;
    public final Object b;

    public ict(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public static final boolean a(File file, long j, long j2) {
        if (!file.exists()) {
            return false;
        }
        if (j >= 0 && j2 != j) {
            return false;
        }
        return true;
    }

    public ict(obt obtVar, obt obtVar2) {
        obtVar.getClass();
        this.a = obtVar;
        obtVar2.getClass();
        this.b = obtVar2;
    }

    public ict(bjs bjsVar, kzi kziVar) {
        ogo.e(bjsVar, "enqueueStatus");
        mns createBuilder = bjt.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bjt bjtVar = (bjt) createBuilder.b;
        bjtVar.c = bjsVar.f;
        bjtVar.b |= 1;
        this.a = (bjt) createBuilder.m();
        this.b = kziVar;
    }
}
