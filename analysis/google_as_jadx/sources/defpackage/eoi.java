package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: eoi  reason: default package */
/* loaded from: classes.dex */
public final class eoi extends ofb implements ofx {
    int a;
    final /* synthetic */ eoj b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eoi(eoj eojVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = eojVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((eoi) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa A[SYNTHETIC] */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        String str;
        ocb ocbVar;
        oeq oeqVar = oeq.a;
        int i = this.a;
        try {
        } catch (Exception e) {
            ((lpe) ((lpe) eoj.a.h()).i(e)).t("Fail to get client file groups. Retry: %s times", this.b.d.incrementAndGet());
            eoj eojVar = this.b;
            this.a = 2;
            obj = eojVar.b(this);
            if (obj == oeqVar) {
                return oeqVar;
            }
        }
        if (i != 0) {
            if (i != 1) {
                obr.k(obj);
                return (Map) obj;
            }
            obr.k(obj);
        } else {
            obr.k(obj);
            eoj eojVar2 = this.b;
            Map map = eojVar2.c;
            if (map != null) {
                return map;
            }
            if (eojVar2.d.get() >= 3) {
                return null;
            }
            hvc a = hvd.a();
            a.b(true);
            man f = this.b.b.f(a.a());
            ogo.d(f, "getFileGroupsByFilter(...)");
            this.a = 1;
            obj = ogy.ah(f, this);
            if (obj == oeqVar) {
                return oeqVar;
            }
        }
        lgq<hug> lgqVar = (lgq) obj;
        ogo.b(lgqVar);
        ArrayList arrayList = new ArrayList();
        for (hug hugVar : lgqVar) {
            int B = dor.B(hugVar.g);
            if (B != 0 && B == 2) {
                moo mooVar = hugVar.h;
                ogo.d(mooVar, "getFileList(...)");
                Iterator<E> it = mooVar.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Uri parse = Uri.parse(((hue) it.next()).d);
                        String scheme = parse.getScheme();
                        String path = parse.getPath();
                        if (ogo.i(scheme, "android") && path != null) {
                            str = eoj.c(path);
                            continue;
                            if (str != null) {
                                break;
                            }
                        }
                        str = null;
                        if (str != null) {
                        }
                    } else {
                        str = null;
                        break;
                    }
                }
                if (str != null) {
                    ocbVar = new ocb(str, hugVar.c + "__" + hugVar.i);
                    if (ocbVar == null) {
                        arrayList.add(ocbVar);
                    }
                }
            }
            ocbVar = null;
            if (ocbVar == null) {
            }
        }
        Map F = obr.F(arrayList);
        eoj eojVar3 = this.b;
        eoj.a.l().v("Mdd file group map: %s", F);
        eojVar3.c = F;
        return F;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new eoi(this.b, oeiVar);
    }
}
