package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: faq  reason: default package */
/* loaded from: classes.dex */
public final class faq {
    public final int a;
    public final List b;
    private final String c;
    private final bgf d;

    public faq(String str, bgf bgfVar, int i, List list) {
        ogo.e(str, "uiSurface");
        ogo.e(bgfVar, "source");
        this.c = str;
        this.d = bgfVar;
        this.a = i;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof faq)) {
            return false;
        }
        faq faqVar = (faq) obj;
        if (ogo.i(this.c, faqVar.c) && this.d == faqVar.d && this.a == faqVar.a && ogo.i(this.b, faqVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + this.a) * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "AppPromotionLogResult(uiSurface=" + this.c + ", source=" + this.d + ", contextSessionId=" + this.a + ", appPromotionStateList=" + this.b + ")";
    }
}
