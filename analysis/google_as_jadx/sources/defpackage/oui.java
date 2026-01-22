package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: oui  reason: default package */
/* loaded from: classes.dex */
public final class oui {
    public final osn a;
    public final oum b;
    public out c;
    public ouu d;
    public int e;
    public int f;
    public int g;
    public otv h;
    private final our i;

    public oui(our ourVar, osn osnVar, oum oumVar) {
        this.i = ourVar;
        this.a = osnVar;
        this.b = oumVar;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:382:0x093e
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    public final defpackage.ouz a(defpackage.otm r28, defpackage.ovb r29) {
        /*
            Method dump skipped, instructions count: 2785
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oui.a(otm, ovb):ouz");
    }

    public final void b(IOException iOException) {
        ogo.e(iOException, "e");
        this.h = null;
        if ((iOException instanceof oww) && ((oww) iOException).a == ovo.h) {
            this.e++;
        } else if (iOException instanceof ovn) {
            this.f++;
        } else {
            this.g++;
        }
    }

    public final boolean c(otj otjVar) {
        otj otjVar2 = this.a.i;
        if (otjVar.d == otjVar2.d && ogo.i(otjVar.c, otjVar2.c)) {
            return true;
        }
        return false;
    }
}
