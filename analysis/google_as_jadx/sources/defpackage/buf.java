package defpackage;

import android.text.TextUtils;
import java.util.Collection;
/* compiled from: PG */
/* renamed from: buf  reason: default package */
/* loaded from: classes.dex */
public final class buf implements brk {
    private final fhq a;

    public buf(Collection collection) {
        this.a = new fhq(collection);
    }

    @Override // defpackage.bre
    public final /* synthetic */ void a(bqq bqqVar, bqj bqjVar, dyt dytVar) {
        hdg hdgVar;
        String str;
        bqx bqxVar = (bqx) bqjVar;
        bqz bqzVar = bqxVar.i;
        if (bqzVar != null && !TextUtils.isEmpty(bqzVar.a)) {
            brc a = bqqVar.a();
            String str2 = null;
            if (bqjVar != null && a != null && (str = bqxVar.e) != null) {
                hdgVar = a.e().c(str);
            } else {
                hdgVar = null;
            }
            if (hdgVar != null) {
                str2 = hdgVar.b.B();
            }
            if ("android.widget.EditText".equals(str2) == this.a.b(bqqVar.a().d().b)) {
                bqqVar.d(eqt.a, dyv.a);
            }
        }
    }

    @Override // defpackage.bre
    public final void b() {
    }
}
