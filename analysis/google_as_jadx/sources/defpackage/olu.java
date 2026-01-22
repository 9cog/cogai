package defpackage;
/* compiled from: PG */
/* renamed from: olu  reason: default package */
/* loaded from: classes.dex */
public final class olu {
    public static final orr a = new orr("COMPLETING_ALREADY");
    public static final orr b = new orr("COMPLETING_WAITING_CHILDREN");
    public static final orr c = new orr("COMPLETING_RETRY");
    public static final orr d = new orr("TOO_LATE_TO_CANCEL");
    public static final orr e = new orr("SEALED");
    public static final okx f = new okx(false);
    public static final okx g = new okx(true);

    public static final Object a(Object obj) {
        if (obj instanceof olh) {
            return new oli((olh) obj);
        }
        return obj;
    }

    public static final Object b(Object obj) {
        oli oliVar;
        olh olhVar;
        if (obj instanceof oli) {
            oliVar = (oli) obj;
        } else {
            oliVar = null;
        }
        if (oliVar != null && (olhVar = oliVar.a) != null) {
            return olhVar;
        }
        return obj;
    }
}
