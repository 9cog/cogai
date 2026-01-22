package defpackage;

import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: hde  reason: default package */
/* loaded from: classes.dex */
public final class hde implements bra {
    private final Map a = new HashMap();

    @Override // defpackage.bra
    public final Collection a() {
        return DesugarCollections.unmodifiableCollection(this.a.values());
    }

    @Override // defpackage.bra
    public final hdg b(bqi bqiVar, bqz bqzVar) {
        hdg hdgVar = (hdg) this.a.get(bqiVar.b());
        if (hdgVar == null) {
            return null;
        }
        hdgVar.d = bqzVar;
        return hdgVar;
    }

    @Override // defpackage.bra
    public final hdg c(String str) {
        return (hdg) this.a.get(str);
    }

    @Override // defpackage.bra
    public final hdg d(bqi bqiVar) {
        return (hdg) this.a.remove(bqiVar.b());
    }

    @Override // defpackage.bra
    public final /* bridge */ /* synthetic */ void e(bqi bqiVar, bqi bqiVar2, brb brbVar, bqz bqzVar) {
        hgz.ab(!TextUtils.isEmpty(bqiVar.b()), "Node id cannot be empty or null");
        hdg hdgVar = (hdg) this.a.remove(bqiVar.b());
        if (brbVar == null) {
            brbVar = brb.a;
        }
        this.a.put(bqiVar.b(), new hdg(bqiVar, bqiVar2, brbVar, bqzVar));
    }
}
