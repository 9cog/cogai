package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;
/* loaded from: classes.dex */
class t {

    /* renamed from: c  reason: collision with root package name */
    private static final t f7541c = new t(null, null);

    /* renamed from: a  reason: collision with root package name */
    private final Long f7542a;

    /* renamed from: b  reason: collision with root package name */
    private final TimeZone f7543b;

    private t(Long l10, TimeZone timeZone) {
        this.f7542a = l10;
        this.f7543b = timeZone;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t c() {
        return f7541c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Calendar a() {
        return b(this.f7543b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l10 = this.f7542a;
        if (l10 != null) {
            calendar.setTimeInMillis(l10.longValue());
        }
        return calendar;
    }
}
