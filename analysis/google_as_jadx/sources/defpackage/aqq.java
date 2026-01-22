package defpackage;

import android.content.ContentValues;
import android.text.TextUtils;
/* compiled from: PG */
/* renamed from: aqq  reason: default package */
/* loaded from: classes.dex */
public final class aqq implements aii {
    @Override // defpackage.aii
    public final void a(ajm ajmVar) {
        String str;
        ajmVar.g("UPDATE workspec SET period_count = 1 WHERE last_enqueue_time <> 0 AND interval_duration <> 0");
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("last_enqueue_time", Long.valueOf(System.currentTimeMillis()));
        int i = 0;
        Object[] objArr = new Object[0];
        if (contentValues.size() != 0) {
            int size = contentValues.size();
            Object[] objArr2 = new Object[size];
            StringBuilder sb = new StringBuilder("UPDATE ");
            sb.append(ajx.a[3]);
            sb.append("WorkSpec SET ");
            for (String str2 : contentValues.keySet()) {
                if (i > 0) {
                    str = ",";
                } else {
                    str = "";
                }
                sb.append(str);
                sb.append(str2);
                objArr2[i] = contentValues.get(str2);
                sb.append("=?");
                i++;
            }
            for (int i2 = size; i2 < size; i2++) {
                objArr2[i2] = objArr[i2 - size];
            }
            if (!TextUtils.isEmpty("last_enqueue_time = 0 AND interval_duration <> 0 ")) {
                sb.append(" WHERE last_enqueue_time = 0 AND interval_duration <> 0 ");
            }
            akg k = ((ajx) ajmVar).k(sb.toString());
            wq.j(k, objArr2);
            k.a();
            return;
        }
        throw new IllegalArgumentException("Empty values");
    }
}
