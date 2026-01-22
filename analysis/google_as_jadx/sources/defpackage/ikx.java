package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
/* compiled from: PG */
/* renamed from: ikx  reason: default package */
/* loaded from: classes.dex */
public final class ikx extends Exception {
    private ikx(String str, Throwable th) {
        super(str, th);
    }

    public static void a(Collection collection, String str, Object... objArr) {
        Iterator it = collection.iterator();
        ArrayList arrayList = null;
        lgl lglVar = null;
        while (it.hasNext()) {
            try {
                mgb.P((man) it.next());
            } catch (ExecutionException e) {
                if (lglVar == null) {
                    int i = lgq.d;
                    lglVar = new lgl();
                }
                lglVar.h(hfc.t(e));
            }
        }
        if (lglVar == null) {
            return;
        }
        lgq f = lglVar.f();
        String format = String.format(Locale.US, str, objArr);
        int i2 = ((lmc) f).c;
        if (i2 > 1) {
            StringBuilder sb = new StringBuilder();
            sb.append(format);
            sb.append("\n");
            sb.append(i2 - 1);
            sb.append(" additional failure(s) besides cause:\n");
            String sb2 = sb.toString();
            StringWriter stringWriter = new StringWriter();
            StringBuffer buffer = stringWriter.getBuffer();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            try {
                printWriter.println(sb2);
                int i3 = 0;
                int i4 = 1;
                while (i4 < ((lmc) f).c) {
                    Throwable th = (Throwable) f.get(i4);
                    i4++;
                    printWriter.printf("--- Failure %d ----------------------------\n", Integer.valueOf(i4));
                    if (i3 > 32) {
                        printWriter.println(hfc.s(th, 1));
                    } else {
                        th.printStackTrace(printWriter);
                        int i5 = 1;
                        for (int length = buffer.length() - 1; length < buffer.length(); length++) {
                            if (buffer.charAt(length) == '\n') {
                                i5++;
                            }
                        }
                        i3 += i5;
                    }
                }
                printWriter.println("-------------------------------------------");
                format = stringWriter.toString();
                for (ild r = hfc.r(format, 0); r != null; r = hfc.r(format, r.b + 1)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    int i6 = 0;
                    int i7 = 0;
                    while (true) {
                        if (i6 < arrayList.size()) {
                            ild ildVar = (ild) arrayList.get(i6);
                            if (ildVar.e >= 0) {
                                i7++;
                            }
                            if (ildVar.hashCode() == r.hashCode()) {
                                r.e = i7;
                                break;
                            }
                            i6++;
                        }
                    }
                    arrayList.add(r);
                }
                if (arrayList != null) {
                    StringBuilder sb3 = new StringBuilder();
                    int i8 = 0;
                    for (int i9 = 0; i9 < arrayList.size(); i9++) {
                        ild ildVar2 = (ild) arrayList.get(i9);
                        sb3.append((CharSequence) format, i8, ildVar2.a);
                        if (ildVar2.e >= 0) {
                            sb3.append("\tSame as stack trace [");
                            sb3.append(ildVar2.e + 1);
                            sb3.append("]\n");
                        } else {
                            sb3.append(ildVar2);
                        }
                        i8 = ildVar2.b + 1;
                    }
                    if (i8 < format.length()) {
                        sb3.append((CharSequence) format, i8, format.length());
                    }
                    format = sb3.toString();
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        throw new ikx(format, (Throwable) f.get(0));
    }
}
