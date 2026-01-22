package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
/* compiled from: PG */
/* renamed from: keg  reason: default package */
/* loaded from: classes.dex */
public interface keg {
    void dismissAllowingStateLoss();

    Activity getActivity();

    Bundle getArguments();

    Dialog getDialog();

    boolean getShowsDialog();
}
