package defpackage;

import android.app.prediction.AppTarget;
import android.app.prediction.AppTargetId;
import android.content.ComponentName;
import android.content.pm.ShortcutInfo;
import android.os.UserHandle;
/* compiled from: PG */
/* renamed from: ewi  reason: default package */
/* loaded from: classes.dex */
public final class ewi {
    public final evx a;
    public final String b;
    public final String c;
    public final int d;
    public final ShortcutInfo e;
    public final float f;

    public ewi(evx evxVar, String str, String str2, int i, ShortcutInfo shortcutInfo, float f) {
        ogo.e(evxVar, "appTargetType");
        ogo.e(str, "packageName");
        ogo.e(str2, "className");
        this.a = evxVar;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = shortcutInfo;
        this.f = f;
    }

    public static /* synthetic */ ewi e(ewi ewiVar, String str, ShortcutInfo shortcutInfo, float f, int i) {
        evx evxVar;
        int i2;
        String str2 = null;
        if ((i & 1) != 0) {
            evxVar = ewiVar.a;
        } else {
            evxVar = null;
        }
        if ((i & 2) != 0) {
            str2 = ewiVar.b;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            str = ewiVar.c;
        }
        String str4 = str;
        if ((i & 8) != 0) {
            i2 = ewiVar.d;
        } else {
            i2 = 0;
        }
        int i3 = i2;
        if ((i & 16) != 0) {
            shortcutInfo = ewiVar.e;
        }
        ShortcutInfo shortcutInfo2 = shortcutInfo;
        if ((i & 32) != 0) {
            f = ewiVar.f;
        }
        ogo.e(evxVar, "appTargetType");
        ogo.e(str3, "packageName");
        ogo.e(str4, "className");
        return new ewi(evxVar, str3, str4, i3, shortcutInfo2, f);
    }

    private final AppTargetId f() {
        evx evxVar = this.a;
        if (evxVar == evx.b) {
            String str = this.b;
            return new AppTargetId(evxVar.i + ":" + str);
        }
        String str2 = this.c;
        return new AppTargetId(evxVar.i + ":" + str2);
    }

    public final AppTarget a(UserHandle userHandle) {
        AppTarget.Builder builder;
        if (this.e != null && this.a == evx.c) {
            builder = new AppTarget.Builder(f(), this.e);
        } else {
            builder = new AppTarget.Builder(f(), this.b, userHandle);
        }
        builder.setClassName(this.c);
        float f = this.f;
        if (f <= 1.0f) {
            builder.setRank((int) ((1.0f - f) * 1000.0f));
        }
        AppTarget build = builder.build();
        ogo.d(build, "build(...)");
        return build;
    }

    public final AppTarget b(UserHandle userHandle) {
        AppTarget.Builder builder;
        if (this.e == null) {
            builder = new AppTarget.Builder(f(), this.b, userHandle);
        } else {
            builder = new AppTarget.Builder(f(), this.e);
        }
        builder.setClassName(this.c);
        float f = this.f;
        if (f >= 0.0f) {
            builder.setRank((int) (f * 1000.0f));
        }
        AppTarget build = builder.build();
        ogo.d(build, "build(...)");
        return build;
    }

    public final fgl c() {
        mns createBuilder = fgl.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        String str = this.b;
        mnz mnzVar = createBuilder.b;
        fgl fglVar = (fgl) mnzVar;
        str.getClass();
        fglVar.b |= 1;
        fglVar.c = str;
        String str2 = this.c;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        fgl fglVar2 = (fgl) mnzVar2;
        str2.getClass();
        fglVar2.b |= 2;
        fglVar2.d = str2;
        int i = this.d;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        fgl fglVar3 = (fgl) mnzVar3;
        fglVar3.b |= 4;
        fglVar3.e = i;
        evx evxVar = this.a;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        int i2 = evxVar.j;
        fgl fglVar4 = (fgl) createBuilder.b;
        fglVar4.b |= 16;
        fglVar4.g = i2;
        if (this.e != null) {
            mns createBuilder2 = fgm.a.createBuilder();
            String id = this.e.getId();
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            fgm fgmVar = (fgm) createBuilder2.b;
            id.getClass();
            fgmVar.b |= 1;
            fgmVar.c = id;
            ComponentName activity = this.e.getActivity();
            if (activity != null) {
                String flattenToShortString = activity.flattenToShortString();
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                fgm fgmVar2 = (fgm) createBuilder2.b;
                flattenToShortString.getClass();
                fgmVar2.b |= 2;
                fgmVar2.d = flattenToShortString;
            }
            CharSequence shortLabel = this.e.getShortLabel();
            if (shortLabel != null) {
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                fgm fgmVar3 = (fgm) createBuilder2.b;
                fgmVar3.b |= 4;
                fgmVar3.e = shortLabel.toString();
            }
            fgm fgmVar4 = (fgm) createBuilder2.m();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fgl fglVar5 = (fgl) createBuilder.b;
            fgmVar4.getClass();
            fglVar5.f = fgmVar4;
            fglVar5.b |= 8;
        }
        mnz m = createBuilder.m();
        ogo.d(m, "build(...)");
        return (fgl) m;
    }

    public final String d() {
        return this.b + ":#" + this.c + ":#" + this.d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ewi) {
            ewi ewiVar = (ewi) obj;
            if (this.a == ewiVar.a && ogo.i(this.b, ewiVar.b) && ogo.i(this.c, ewiVar.c) && this.d == ewiVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d;
    }

    public final String toString() {
        return "EchoAppTarget(appTargetType=" + this.a + ", packageName=" + this.b + ", className=" + this.c + ", userId=" + this.d + ", shortcutInfo=" + this.e + ", score=" + this.f + ")";
    }

    public /* synthetic */ ewi(evx evxVar, String str, String str2, int i, ShortcutInfo shortcutInfo, float f, int i2) {
        this(evxVar, str, str2, i, (i2 & 16) != 0 ? null : shortcutInfo, (i2 & 32) != 0 ? 0.0f : f);
    }
}
