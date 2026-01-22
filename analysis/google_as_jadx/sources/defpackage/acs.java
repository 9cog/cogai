package defpackage;

import android.util.Log;
import java.io.PrintWriter;
/* compiled from: PG */
/* renamed from: acs  reason: default package */
/* loaded from: classes.dex */
public final class acs {
    public final abc a;
    public final acw b;

    public acs() {
        throw null;
    }

    public static acs a(abc abcVar) {
        return new acs(abcVar, ((ack) abcVar).av());
    }

    public static boolean b(int i) {
        if (Log.isLoggable("LoaderManager", i)) {
            return true;
        }
        return false;
    }

    @Deprecated
    public final void c(String str, PrintWriter printWriter) {
        boolean z;
        acw acwVar = this.b;
        if (acwVar.b.b() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            for (int i = 0; i < acwVar.b.b(); i++) {
                String concat = str.concat("    ");
                act actVar = (act) acwVar.b.c(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(acwVar.b.a(i));
                printWriter.print(": ");
                printWriter.println(actVar.toString());
                printWriter.print(concat);
                printWriter.print("mId=");
                printWriter.print(actVar.j);
                printWriter.print(" mArgs=");
                printWriter.println((Object) null);
                printWriter.print(concat);
                printWriter.print("mLoader=");
                printWriter.println(actVar.k);
                acz aczVar = actVar.k;
                String concat2 = concat.concat("  ");
                printWriter.print(concat2);
                printWriter.print("mId=");
                printWriter.print(aczVar.d);
                printWriter.print(" mListener=");
                printWriter.println(aczVar.j);
                if (aczVar.f || aczVar.i) {
                    printWriter.print(concat2);
                    printWriter.print("mStarted=");
                    printWriter.print(aczVar.f);
                    printWriter.print(" mContentChanged=");
                    printWriter.print(aczVar.i);
                    printWriter.print(" mProcessingChange=");
                    printWriter.println(false);
                }
                if (aczVar.g || aczVar.h) {
                    printWriter.print(concat2);
                    printWriter.print("mAbandoned=");
                    printWriter.print(aczVar.g);
                    printWriter.print(" mReset=");
                    printWriter.println(aczVar.h);
                }
                acy acyVar = (acy) aczVar;
                if (acyVar.a != null) {
                    printWriter.print(concat2);
                    printWriter.print("mTask=");
                    printWriter.print(acyVar.a);
                    printWriter.print(" waiting=");
                    boolean z2 = acyVar.a.a;
                    printWriter.println(false);
                }
                if (acyVar.b != null) {
                    printWriter.print(concat2);
                    printWriter.print("mCancellingTask=");
                    printWriter.print(acyVar.b);
                    printWriter.print(" waiting=");
                    boolean z3 = acyVar.b.a;
                    printWriter.println(false);
                }
                if (actVar.l != null) {
                    printWriter.print(concat);
                    printWriter.print("mCallbacks=");
                    printWriter.println(actVar.l);
                    acu acuVar = actVar.l;
                    printWriter.print(concat.concat("  "));
                    printWriter.print("mDeliveredData=");
                    printWriter.println(acuVar.b);
                }
                printWriter.print(concat);
                printWriter.print("mData=");
                acz aczVar2 = actVar.k;
                printWriter.println(acz.e(actVar.a()));
                printWriter.print(concat);
                printWriter.print("mStarted=");
                if (actVar.d > 0) {
                    z = true;
                } else {
                    z = false;
                }
                printWriter.println(z);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        sb.append(this.a.getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this.a)));
        sb.append("}}");
        return sb.toString();
    }

    public acs(abc abcVar, bdx bdxVar) {
        this.a = abcVar;
        this.b = (acw) new acj(bdxVar, acw.a).a(acw.class);
    }
}
