package defpackage;
/* compiled from: PG */
/* renamed from: bfn */
/* loaded from: classes.dex */
public class bfn {
    public static /* synthetic */ String a(bfm bfmVar, String str) {
        String n = a.n(bfmVar.p());
        String d = bfmVar.d();
        return str + n + " at path " + d;
    }

    public static /* synthetic */ String b(aiz aizVar, aiz aizVar2, String str) {
        String i = wo.i(aizVar2);
        String i2 = wo.i(aizVar);
        return str + i + "\n Found:\n" + i2;
    }

    public static /* synthetic */ String c(Object obj, String str, String str2) {
        String obj2 = obj.toString();
        return str + obj2 + str2;
    }

    public static /* synthetic */ String d(int i, int i2, String str, String str2) {
        return str + i2 + str2 + i;
    }

    public static /* synthetic */ String e(Object obj, String str, String str2) {
        String valueOf = String.valueOf(obj);
        return str + valueOf + str2;
    }
}
