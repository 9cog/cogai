package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
/* compiled from: PG */
/* renamed from: oq  reason: default package */
/* loaded from: classes.dex */
public final class oq extends op {
    @Override // defpackage.op
    public final /* synthetic */ Object a(int i, Intent intent) {
        boolean z;
        if (i != -1 || intent == null) {
            return odd.a;
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra != null && stringArrayExtra != null) {
            ArrayList arrayList = new ArrayList(intArrayExtra.length);
            for (int i2 : intArrayExtra) {
                if (i2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(Boolean.valueOf(z));
            }
            return obr.F(obr.av(obr.aT(stringArrayExtra), arrayList));
        }
        return odd.a;
    }

    @Override // defpackage.op
    public final /* synthetic */ Intent b(Object obj) {
        Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", (String[]) obj);
        ogo.d(putExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
        return putExtra;
    }

    @Override // defpackage.op
    public final /* synthetic */ bdx c(Context context, Object obj) {
        String[] strArr = (String[]) obj;
        if (strArr.length == 0) {
            return new bdx(odd.a);
        }
        for (String str : strArr) {
            if (tx.b(context, str) != 0) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ogl.i(obr.B(strArr.length), 16));
        for (String str2 : strArr) {
            ocb ocbVar = new ocb(str2, true);
            linkedHashMap.put(ocbVar.a, ocbVar.b);
        }
        return new bdx(linkedHashMap);
    }
}
