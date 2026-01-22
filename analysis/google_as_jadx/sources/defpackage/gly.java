package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: gly  reason: default package */
/* loaded from: classes.dex */
public final class gly {
    public static final /* synthetic */ int d = 0;
    private static final lph e = lph.o("LPSettingsItem");
    public boolean a = false;
    public final gkk b;
    public final Optional c;
    private final int f;

    public gly() {
    }

    public final int a() {
        boolean z = this.a;
        int i = this.f;
        if (z) {
            if (i != 2) {
                ((lpe) ((lpe) e.h()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/utils/LanguagePackItem", "getLocalPromotionState", 54, "LanguagePackItem.java")).s("Language was locally requested but state was not 'DOWNLOAD_AVAILABLE'. This state should not be possible and indicates a bug");
            }
            return 3;
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gly) {
            gly glyVar = (gly) obj;
            if (this.b.equals(glyVar.b) && this.f == glyVar.f && this.c.equals(glyVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f;
        a.J(i);
        return this.c.hashCode() ^ ((((this.b.hashCode() ^ 1000003) * 1000003) ^ i) * 1000003);
    }

    public final String toString() {
        String str;
        int i = this.f;
        String obj = this.b.toString();
        if (i != 1) {
            if (i != 2) {
                str = "DOWNLOAD_REQUESTED";
            } else {
                str = "DOWNLOAD_AVAILABLE";
            }
        } else {
            str = "UP_TO_DATE";
        }
        String obj2 = this.c.toString();
        return "LanguagePackItem{currentPack=" + obj + ", promotionState=" + str + ", newUpdatePack=" + obj2 + "}";
    }

    public gly(gkk gkkVar, int i, Optional optional) {
        if (gkkVar == null) {
            throw new NullPointerException("Null currentPack");
        }
        this.b = gkkVar;
        this.f = i;
        if (optional != null) {
            this.c = optional;
            return;
        }
        throw new NullPointerException("Null newUpdatePack");
    }
}
