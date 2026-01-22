package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;
/* loaded from: classes.dex */
public interface d<S> extends Parcelable {
    String g(Context context);

    Collection<w0.d<Long, Long>> i();

    View k(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, a aVar, q<S> qVar);

    String m(Context context);

    int n(Context context);

    boolean p();

    Collection<Long> q();

    S r();

    void u(long j10);
}
