package defpackage;

import java.io.PrintWriter;
/* compiled from: PG */
/* renamed from: gdw  reason: default package */
/* loaded from: classes.dex */
public final class gdw {
    public static final lph a = flw.a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(fph fphVar, PrintWriter printWriter) {
        String str;
        StringBuilder sb = new StringBuilder();
        if (fphVar == null) {
            sb.append("Error: No setup information (possible incorrect configuration).\n");
        } else {
            sb.append("SetupInfo errorCode: ");
            int E = a.E(fphVar.c);
            if (E != 0 && E != 1) {
                if (E != 2) {
                    if (E != 3) {
                        if (E != 4) {
                            str = "ERROR_CODE_NO_SUPPORTED_LOCALES";
                        } else {
                            str = "ERROR_CODE_NO_SCREEN_CONTENT";
                        }
                    } else {
                        str = "ERROR_CODE_TIMEOUT";
                    }
                } else {
                    str = "ERROR_CODE_UNKNOWN_ERROR";
                }
            } else {
                str = "ERROR_CODE_SUCCESS";
            }
            sb.append(str);
            sb.append("; ");
            sb.append(fphVar.d);
            sb.append("\n\n\n\nFlags:\n");
            for (fpd fpdVar : fphVar.e) {
                sb.append(fpdVar.c);
                sb.append(": ");
                sb.append(fpdVar.d);
                sb.append("\n");
            }
        }
        printWriter.write(sb.toString());
    }
}
