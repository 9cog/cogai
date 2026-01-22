package defpackage;

import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: oti  reason: default package */
/* loaded from: classes.dex */
public final class oti {
    public String a;
    public String d;
    public final List f;
    public List g;
    public String h;
    public String b = "";
    public String c = "";
    public int e = -1;

    public oti() {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.add("");
    }

    private final int d() {
        int i = this.e;
        if (i != -1) {
            return i;
        }
        char[] cArr = otj.a;
        String str = this.a;
        ogo.b(str);
        return nxl.L(str);
    }

    public final otj a() {
        ArrayList arrayList;
        String str;
        String str2 = this.a;
        if (str2 != null) {
            char[] cArr = otj.a;
            String M = nxl.M(this.b, 0, 0, false, 7);
            String M2 = nxl.M(this.c, 0, 0, false, 7);
            String str3 = this.d;
            if (str3 != null) {
                int d = d();
                List<String> list = this.f;
                ArrayList arrayList2 = new ArrayList(obr.aC(list));
                for (String str4 : list) {
                    arrayList2.add(nxl.M(str4, 0, 0, false, 7));
                }
                List<String> list2 = this.g;
                String str5 = null;
                if (list2 != null) {
                    arrayList = new ArrayList(obr.aC(list2));
                    for (String str6 : list2) {
                        if (str6 != null) {
                            str = nxl.M(str6, 0, 0, true, 3);
                        } else {
                            str = null;
                        }
                        arrayList.add(str);
                    }
                } else {
                    arrayList = null;
                }
                String str7 = this.h;
                if (str7 != null) {
                    str5 = nxl.M(str7, 0, 0, false, 7);
                }
                return new otj(str2, M, M2, str3, d, arrayList, str5, toString());
            }
            throw new IllegalStateException("host == null");
        }
        throw new IllegalStateException("scheme == null");
    }

    public final void b(String str) {
        List list = null;
        if (str != null) {
            char[] cArr = otj.a;
            String O = nxl.O(str, 0, 0, " \"'<>#", true, false, true, false, 211);
            if (O != null) {
                list = nxl.N(O);
            }
        }
        this.g = list;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:114:0x024f
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    public final void c(defpackage.otj r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 1032
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oti.c(otj, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
        if (r1 != defpackage.nxl.L(r3)) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.b.length() > 0 || this.c.length() > 0) {
            sb.append(this.b);
            if (this.c.length() > 0) {
                sb.append(':');
                sb.append(this.c);
            }
            sb.append('@');
        }
        String str2 = this.d;
        if (str2 != null) {
            if (ogy.x(str2, ':')) {
                sb.append('[');
                sb.append(this.d);
                sb.append(']');
            } else {
                sb.append(this.d);
            }
        }
        if (this.e != -1 || this.a != null) {
            int d = d();
            if (this.a != null) {
                char[] cArr = otj.a;
                String str3 = this.a;
                ogo.b(str3);
            }
            sb.append(':');
            sb.append(d);
        }
        char[] cArr2 = otj.a;
        List list = this.f;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append((String) list.get(i));
        }
        if (this.g != null) {
            sb.append('?');
            List list2 = this.g;
            ogo.b(list2);
            ogo.e(list2, "<this>");
            ohi n = ogl.n(ogl.o(0, list2.size()), 2);
            int i2 = n.a;
            int i3 = n.b;
            int i4 = n.c;
            if ((i4 > 0 && i2 <= i3) || (i4 < 0 && i3 <= i2)) {
                while (true) {
                    String str4 = (String) list2.get(i2);
                    String str5 = (String) list2.get(i2 + 1);
                    if (i2 > 0) {
                        sb.append('&');
                    }
                    sb.append(str4);
                    if (str5 != null) {
                        sb.append('=');
                        sb.append(str5);
                    }
                    if (i2 == i3) {
                        break;
                    }
                    i2 += i4;
                }
            }
        }
        if (this.h != null) {
            sb.append('#');
            sb.append(this.h);
        }
        return sb.toString();
    }
}
