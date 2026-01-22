package defpackage;

import java.util.Arrays;
import java.util.Map;
/* compiled from: PG */
/* renamed from: aoz  reason: default package */
/* loaded from: classes.dex */
final class aoz extends ogp implements oft {
    public static final aoz a = new aoz();

    public aoz() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ogo.e(entry, "<name for destructuring parameter 0>");
        Object value = entry.getValue();
        StringBuilder sb = new StringBuilder();
        sb.append((String) entry.getKey());
        sb.append(" : ");
        if (value instanceof Object[]) {
            value = Arrays.toString((Object[]) value);
            ogo.d(value, "toString(this)");
        }
        sb.append(value);
        return sb.toString();
    }
}
