package defpackage;

import android.util.Log;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: duo  reason: default package */
/* loaded from: classes.dex */
public final class duo extends ofb implements ofx {
    /* synthetic */ Object a;

    public duo(oei oeiVar) {
        super(2, oeiVar);
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((duo) c((jas) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        obr.k(obj);
        if (((jas) this.a).b) {
            ico icoVar = dup.a;
            Object[] objArr = new Object[0];
            if (Log.isLoggable((String) icoVar.a, 4)) {
                Object obj2 = icoVar.a;
                Object[] copyOf = Arrays.copyOf(objArr, 0);
                String format = String.format("Emergency disable engaged, restarting APK.", Arrays.copyOf(copyOf, copyOf.length));
                ogo.d(format, "format(...)");
                Log.i((String) obj2, format);
            }
            System.exit(0);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        duo duoVar = new duo(oeiVar);
        duoVar.a = obj;
        return duoVar;
    }
}
