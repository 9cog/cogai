package defpackage;

import java.io.File;
import java.io.RandomAccessFile;
/* compiled from: PG */
/* renamed from: jyp  reason: default package */
/* loaded from: classes.dex */
public final class jyp implements jxh {
    @Override // defpackage.jxh
    public final /* bridge */ /* synthetic */ Object a(mby mbyVar) {
        jyq jyqVar = new jyq();
        jyqVar.b();
        File a = jyqVar.a(mbyVar);
        lre.i(a);
        return new RandomAccessFile(a, "rw");
    }
}
