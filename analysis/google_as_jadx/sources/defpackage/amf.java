package defpackage;

import java.util.ArrayList;
import java.util.Collection;
/* compiled from: PG */
/* renamed from: amf  reason: default package */
/* loaded from: classes.dex */
public final class amf extends amg {
    private final Object a;
    private final String b;
    private final ami c;
    private final amj d;

    public amf(Object obj, String str, ami amiVar) {
        Collection collection;
        ogo.e(str, "tag");
        ogo.e(amiVar, "verificationMode");
        this.a = obj;
        this.b = str;
        this.c = amiVar;
        amj amjVar = new amj(b(obj));
        StackTraceElement[] stackTrace = amjVar.getStackTrace();
        ogo.d(stackTrace, "getStackTrace(...)");
        ogo.e(stackTrace, "<this>");
        int length = stackTrace.length;
        ogo.e(stackTrace, "<this>");
        int i = ogl.i(length - 2, 0);
        if (i >= 0) {
            if (i == 0) {
                collection = odc.a;
            } else if (i >= length) {
                collection = obr.aU(stackTrace);
            } else if (i == 1) {
                collection = obr.P(stackTrace[length - 1]);
            } else {
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = length - i; i2 < length; i2++) {
                    arrayList.add(stackTrace[i2]);
                }
                collection = arrayList;
            }
            amjVar.setStackTrace((StackTraceElement[]) collection.toArray(new StackTraceElement[0]));
            this.d = amjVar;
            return;
        }
        throw new IllegalArgumentException(a.ar(i, "Requested element count ", " is less than zero."));
    }

    @Override // defpackage.amg
    public final Object a() {
        int ordinal = this.c.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    throw new obz();
                }
                return null;
            }
            String str = this.b;
            b(this.a);
            ogo.e(str, "tag");
            return null;
        }
        throw this.d;
    }
}
