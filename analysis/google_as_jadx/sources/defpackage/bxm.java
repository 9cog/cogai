package defpackage;

import android.app.assist.AssistStructure;
import android.content.ComponentName;
import android.os.LocaleList;
import android.service.autofill.augmented.FillRequest;
import j$.util.Optional;
import java.util.List;
/* compiled from: PG */
/* renamed from: bxm  reason: default package */
/* loaded from: classes.dex */
public final class bxm implements bxg {
    private final bxg a;

    public bxm(bxg bxgVar) {
        this.a = bxgVar;
    }

    @Override // defpackage.bxg
    public final int a(abs absVar) {
        return this.a.a(absVar);
    }

    @Override // defpackage.bxg
    public final LocaleList b(abs absVar) {
        return this.a.b(absVar);
    }

    @Override // defpackage.bxg
    public final brb c(abs absVar, long j) {
        AssistStructure.ViewNode focusedViewNode = ((FillRequest) absVar.b).getFocusedViewNode();
        if (focusedViewNode == null) {
            return null;
        }
        return new ere(focusedViewNode, j);
    }

    @Override // defpackage.bxg
    public final Optional d(abs absVar, boc bocVar, bdy bdyVar, bdy bdyVar2, List list) {
        return this.a.d(absVar, bocVar, bdyVar, bdyVar2, list);
    }

    @Override // defpackage.bxg
    public final lgq e(pac pacVar) {
        return this.a.e(pacVar);
    }

    @Override // defpackage.bxg
    public final boolean f(pac pacVar, ComponentName componentName, bqi bqiVar) {
        return this.a.f(pacVar, componentName, bqiVar);
    }
}
