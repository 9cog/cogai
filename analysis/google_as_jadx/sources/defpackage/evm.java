package defpackage;

import android.content.Context;
import com.google.android.apps.miphone.aiai.echo.cell.room.helpers.CellDatabase;
/* compiled from: PG */
/* renamed from: evm  reason: default package */
/* loaded from: classes.dex */
public final class evm implements ned {
    public static CellDatabase b(Context context) {
        aij aijVar = CellDatabase.m;
        ogo.b(context);
        ogo.e(context, "context");
        Context applicationContext = context.getApplicationContext();
        ogo.d(applicationContext, "getApplicationContext(...)");
        agm f = xf.f(applicationContext, CellDatabase.class, "cell_db");
        f.b(CellDatabase.m, CellDatabase.n, CellDatabase.o, CellDatabase.p, CellDatabase.q);
        f.c();
        CellDatabase cellDatabase = (CellDatabase) f.a();
        ogl.V(cellDatabase);
        return cellDatabase;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
