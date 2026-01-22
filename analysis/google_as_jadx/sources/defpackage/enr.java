package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: enr  reason: default package */
/* loaded from: classes.dex */
public final class enr implements enm {
    public static final lph a = fmd.a;
    private final Context b;
    private final okd c;
    private final hdy d;

    public enr(Context context, okd okdVar, hdy hdyVar) {
        ogo.e(context, "context");
        ogo.e(hdyVar, "configReader");
        this.b = context;
        this.c = okdVar;
        this.d = hdyVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7 A[LOOP:1: B:35:0x00b1->B:37:0x00b7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4 A[EDGE_INSN: B:41:0x00a4->B:34:0x00a4 ?: BREAK  , SYNTHETIC] */
    @Override // defpackage.enm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(oei oeiVar) {
        enp enpVar;
        int i;
        eno enoVar;
        File dataDir;
        int size;
        if (oeiVar instanceof enp) {
            enpVar = (enp) oeiVar;
            int i2 = enpVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                enpVar.c = i2 - Integer.MIN_VALUE;
                Object obj = enpVar.a;
                oeq oeqVar = oeq.a;
                i = enpVar.c;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    try {
                        dataDir = this.b.getDataDir();
                    } catch (Exception e) {
                        ((lpe) ((lpe) a.h()).i(e)).s("Fail to get data directory.");
                    }
                    if (!dataDir.exists()) {
                        ((lpe) a.h()).s("Cannot find data directory.");
                        enoVar = null;
                        if (enoVar != null) {
                            return null;
                        }
                        enpVar.c = 1;
                        obj = ogo.u(this.c, new enq(enoVar, null), enpVar);
                        if (obj == oeqVar) {
                            return oeqVar;
                        }
                    } else {
                        ogo.b(dataDir);
                        enoVar = new eno(dataDir, ((ent) this.d.f()).b);
                        if (enoVar != null) {
                        }
                    }
                }
                List<enn> list = (List) obj;
                size = list.size();
                while (true) {
                    size--;
                    if (size >= 0) {
                        break;
                    }
                    enn ennVar = (enn) list.get(size);
                    enn ennVar2 = ennVar.a;
                    if (ennVar2 != null) {
                        ennVar2.e += ennVar.e;
                    }
                }
                ArrayList arrayList = new ArrayList(obr.aC(list));
                for (enn ennVar3 : list) {
                    arrayList.add(new env(ennVar3.d, ennVar3.e));
                }
                return new enw(arrayList);
            }
        }
        enpVar = new enp(this, oeiVar);
        Object obj2 = enpVar.a;
        oeq oeqVar2 = oeq.a;
        i = enpVar.c;
        if (i == 0) {
        }
        List<enn> list2 = (List) obj2;
        size = list2.size();
        while (true) {
            size--;
            if (size >= 0) {
            }
        }
        ArrayList arrayList2 = new ArrayList(obr.aC(list2));
        while (r7.hasNext()) {
        }
        return new enw(arrayList2);
    }
}
