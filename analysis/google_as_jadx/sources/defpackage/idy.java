package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: idy  reason: default package */
/* loaded from: classes.dex */
public final class idy implements ned {
    private final obt a;
    private final obt b;

    public idy(obt obtVar, obt obtVar2) {
        this.a = obtVar;
        this.b = obtVar2;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        Context a = ((icp) this.a).a();
        Pattern pattern = jxl.a;
        jxk jxkVar = new jxk(a);
        jxkVar.c("mdd_pds_config");
        jxkVar.d(hie.e("DestSharedFiles", (kzi) this.b.a()));
        Uri a2 = jxkVar.a();
        ogl.V(a2);
        return a2;
    }
}
