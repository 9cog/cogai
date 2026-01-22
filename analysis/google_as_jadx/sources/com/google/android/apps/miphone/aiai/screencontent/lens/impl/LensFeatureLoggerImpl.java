package com.google.android.apps.miphone.aiai.screencontent.lens.impl;

import j$.util.Optional;
/* compiled from: PG */
/* loaded from: classes.dex */
public class LensFeatureLoggerImpl implements bnt {
    private final Optional a;
    private final gcr b;

    static {
        lph lphVar = flm.a;
    }

    public LensFeatureLoggerImpl(Optional optional, gcr gcrVar) {
        this.a = optional;
        this.b = gcrVar;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [ehd, java.lang.Object] */
    @Override // defpackage.bnt
    public final void k() {
        if (this.a.isEmpty()) {
            return;
        }
        Optional optional = this.a;
        gcr gcrVar = this.b;
        ?? r0 = optional.get();
        gcu b = gcrVar.b();
        boolean z = b.b;
        ehc ehcVar = ehc.LENS_OVERVIEW_SEARCH;
        boolean z2 = false;
        if (!z && (b.c || b.d)) {
            z2 = true;
        }
        r0.a(ehcVar, z2);
        r0.a(ehc.LENS_OVERVIEW_TRANSLATE, b.e);
        r0.a(ehc.LENS_SCREENSHOTS_TRANSLATE, this.b.c().c);
    }
}
