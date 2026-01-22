package defpackage;

import android.util.LruCache;
import java.io.File;
import java.io.PrintWriter;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: iis  reason: default package */
/* loaded from: classes.dex */
public final class iis implements imj {
    public final Map a;
    public final iiq b;
    private final LruCache d;

    public iis(iiq iiqVar, Map map) {
        this.b = iiqVar;
        this.a = map;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:198:0x03cb
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    public final defpackage.ijj a(java.lang.String r22, int r23, java.io.File r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 1166
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iis.a(java.lang.String, int, java.io.File, boolean):ijj");
    }

    public final void b(String str) {
        synchronized (this) {
            for (Map.Entry entry : this.d.snapshot().entrySet()) {
                Object obj = ((iir) entry.getValue()).b;
                if (obj == null || ((ikw) ((ijj) obj).e()).a.equals(str)) {
                    this.d.remove((File) entry.getKey());
                }
            }
        }
    }

    @Override // defpackage.imj
    public final void v(PrintWriter printWriter, boolean z) {
        synchronized (this) {
            printWriter.println("## Manifest parsers");
            printWriter.println();
            imp a = imq.a();
            a.b('|');
            imo a2 = ina.a();
            a.a = "namespace";
            a2.b(a.a());
            a.a = "parser";
            a2.b(a.a());
            a2.b = "-There are manifest parsers-";
            a2.c("<default>", hfc.p(this.b));
            for (Map.Entry entry : this.a.entrySet()) {
                a2.c(entry.getKey(), hfc.p((iiq) entry.getValue()));
            }
            a2.a().m(printWriter);
        }
    }

    public iis(iiq iiqVar, Map map, byte[] bArr) {
        this(iiqVar, map);
        this.d = new LruCache(32);
    }
}
