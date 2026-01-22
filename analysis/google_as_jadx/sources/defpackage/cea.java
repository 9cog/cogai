package defpackage;

import android.content.Context;
import java.io.Closeable;
/* compiled from: PG */
/* renamed from: cea  reason: default package */
/* loaded from: classes.dex */
public abstract class cea implements Closeable, cdm {
    /* JADX INFO: Access modifiers changed from: protected */
    public static mbr c(String str, double d) {
        mns createBuilder = mbr.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mbr mbrVar = (mbr) createBuilder.b;
        mbrVar.b |= 1;
        mbrVar.c = str;
        mns createBuilder2 = mbq.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mbq mbqVar = (mbq) createBuilder2.b;
        mbqVar.b = 2;
        mbqVar.c = Double.valueOf(d);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mbr mbrVar2 = (mbr) createBuilder.b;
        mbq mbqVar2 = (mbq) createBuilder2.m();
        mbqVar2.getClass();
        mbrVar2.d = mbqVar2;
        mbrVar2.b |= 2;
        return (mbr) createBuilder.m();
    }

    public abstract void b(Context context, String str);
}
