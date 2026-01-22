package defpackage;

import java.io.IOException;
import java.io.StringWriter;
/* compiled from: PG */
/* renamed from: mcg  reason: default package */
/* loaded from: classes.dex */
public class mcg {
    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            mcy mcyVar = new mcy(stringWriter);
            mcyVar.b(mcl.LENIENT);
            ((mcv) mcw.a).a(mcyVar, this);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
