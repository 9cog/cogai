package defpackage;

import android.content.Context;
import java.io.File;
/* compiled from: PG */
/* renamed from: akc  reason: default package */
/* loaded from: classes.dex */
final class akc extends ogp implements ofi {
    final /* synthetic */ akd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akc(akd akdVar) {
        super(0);
        this.a = akdVar;
    }

    @Override // defpackage.ofi
    public final /* bridge */ /* synthetic */ Object a() {
        akb akbVar;
        akd akdVar = this.a;
        String str = akdVar.b;
        if (str != null && akdVar.d) {
            Context context = akdVar.a;
            ogo.e(context, "context");
            File noBackupFilesDir = context.getNoBackupFilesDir();
            ogo.d(noBackupFilesDir, "context.noBackupFilesDir");
            File file = new File(noBackupFilesDir, this.a.b);
            akd akdVar2 = this.a;
            String absolutePath = file.getAbsolutePath();
            ndp ndpVar = new ndp((short[]) null, (byte[]) null);
            akd akdVar3 = this.a;
            akbVar = new akb(akdVar2.a, absolutePath, ndpVar, akdVar3.c, akdVar3.e);
        } else {
            Context context2 = akdVar.a;
            ndp ndpVar2 = new ndp((short[]) null, (byte[]) null);
            akd akdVar4 = this.a;
            akbVar = new akb(context2, str, ndpVar2, akdVar4.c, akdVar4.e);
        }
        akbVar.setWriteAheadLoggingEnabled(this.a.f);
        return akbVar;
    }
}
