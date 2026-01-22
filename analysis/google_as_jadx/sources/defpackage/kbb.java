package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: kbb  reason: default package */
/* loaded from: classes.dex */
public final class kbb {
    public final Uri a;
    public final byte[] b;
    public final lgq c;
    private final String d = "POST";

    public kbb(Uri uri, List list, byte[] bArr) {
        this.a = uri;
        this.b = bArr;
        this.c = lgq.j(list);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        kze kzeVar = new kze(", ");
        ArrayList arrayList = new ArrayList();
        lgq lgqVar = this.c;
        int size = lgqVar.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((kba) lgqVar.get(i)).toString());
        }
        String str = this.d;
        String c = kzeVar.c(lgq.j(arrayList));
        return "HttpRequest(url=" + valueOf + ", httpMethod=" + str + ", headers=[" + c + "])";
    }
}
