package com.google.android.apps.miphone.aiai.common.superpacks.impl;

import android.app.Notification;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AiAiForegroundTaskService extends epb {
    public Set a;
    public nco b;
    public nco c;
    public mar d;

    @Override // defpackage.itw
    protected final Notification a() {
        return ((epa) this.b.a()).a(getApplicationContext());
    }

    @Override // defpackage.ium
    protected final mar d() {
        return this.d;
    }

    @Override // defpackage.ium
    protected final List e() {
        return eor.a(this, lgq.j(this.a));
    }

    @Override // defpackage.ium
    protected final ivr f() {
        return (ivr) this.c.a();
    }
}
