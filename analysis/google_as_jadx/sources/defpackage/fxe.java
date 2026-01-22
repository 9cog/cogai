package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: fxe  reason: default package */
/* loaded from: classes.dex */
final class fxe extends ogp implements oft {
    public static final fxe a = new fxe();

    public fxe() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ogo.e(entry, "it");
        String name = ((Class) entry.getKey()).getName();
        Object value = entry.getValue();
        return "<" + name + " = " + value + ">";
    }
}
