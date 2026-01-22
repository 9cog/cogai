.class public Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;
.super Lczi;
.source "PG"

# interfaces
.implements Ldaf;


# static fields
.field public static final p:Llph;


# instance fields
.field public A:Lj$/util/Optional;

.field public B:Lj$/util/Optional;

.field public C:Lcly;

.field public D:Leqg;

.field public final E:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public F:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;

.field public G:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsServiceEnabledPreferenceFragment;

.field public H:Lcyy;

.field public I:Lcyq;

.field public final J:Lcos;

.field public K:Lbdy;

.field private M:Z

.field public q:Lcic;

.field public r:Lcot;

.field public s:Lcrk;

.field public t:Lcji;

.field public u:Lcnt;

.field public v:Lcpc;

.field public w:Lczn;

.field public x:Lj$/util/Optional;

.field public y:Lj$/util/Optional;

.field public z:Lmar;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->p:Llph;

    .line 4
    .line 5
    return-void
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lczi;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->E:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    .line 12
    iput-boolean v1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->M:Z

    .line 13
    .line 14
    new-instance v0, Lczd;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lczd;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->J:Lcos;

    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method private final A()V
    .locals 4

    .line 1
    new-instance v0, Lacj;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lacj;-><init>(Lack;)V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcys;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lacj;->a(Ljava/lang/Class;)Lace;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcys;

    .line 13
    .line 14
    iget-object v1, v0, Lcys;->b:Labl;

    .line 15
    .line 16
    new-instance v2, Lczf;

    .line 17
    .line 18
    const/4 v3, 0x2

    .line 19
    invoke-direct {v2, p0, v3}, Lczf;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, p0, v2}, Labk;->d(Labc;Labm;)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->q:Lcic;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-interface {p0, v1}, Lcic;->f(I)Lman;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    new-instance v1, Lcyr;

    .line 33
    .line 34
    invoke-direct {v1, v0}, Lcyr;-><init>(Lcys;)V

    .line 35
    .line 36
    .line 37
    sget-object v0, Ldwy;->a:Llph;

    .line 38
    .line 39
    sget-object v0, Ldvg;->a:Lmar;

    .line 40
    .line 41
    invoke-static {p0, v1, v0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 42
    .line 43
    .line 44
    return-void
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public static f(Ljava/lang/String;)Landroid/text/SpannableString;
    .locals 6

    .line 1
    new-instance v0, Landroid/text/SpannableString;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0xa

    .line 7
    .line 8
    invoke-static {v1}, Lmjx;->e(C)Lmjx;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, p0}, Lmjx;->a(Ljava/lang/CharSequence;)Ljava/lang/Iterable;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const/4 v1, 0x0

    .line 21
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Ljava/lang/String;

    .line 32
    .line 33
    new-instance v3, Landroid/text/style/BulletSpan;

    .line 34
    .line 35
    const/16 v4, 0x10

    .line 36
    .line 37
    invoke-direct {v3, v4}, Landroid/text/style/BulletSpan;-><init>(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    add-int/2addr v4, v1

    .line 45
    const/16 v5, 0x21

    .line 46
    .line 47
    invoke-virtual {v0, v3, v1, v4, v5}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    add-int/lit8 v2, v2, 0x1

    .line 55
    .line 56
    add-int/2addr v1, v2

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    return-object v0
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method private final y(I)Lcom/android/settingslib/widget/BannerMessagePreference;
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->g(I)Lcom/android/settingslib/widget/BannerMessagePreference;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->M(Z)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->p:Llph;

    .line 13
    .line 14
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Llpe;

    .line 19
    .line 20
    const-string v1, "showBanner"

    .line 21
    .line 22
    const/16 v2, 0x1d7

    .line 23
    .line 24
    const-string v3, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity"

    .line 25
    .line 26
    const-string v4, "CaptionsSettingsActivity.java"

    .line 27
    .line 28
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Llpe;

    .line 33
    .line 34
    const-string v1, "Tried to show banner %s but it was unexpectedly not found"

    .line 35
    .line 36
    invoke-interface {v0, v1, p1}, Llpe;->t(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    :goto_0
    return-object p0
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method private final z(I)V
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->g(I)Lcom/android/settingslib/widget/BannerMessagePreference;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->M(Z)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->p:Llph;

    .line 13
    .line 14
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Llpe;

    .line 19
    .line 20
    const-string v0, "hideBanner"

    .line 21
    .line 22
    const/16 v1, 0x1e3

    .line 23
    .line 24
    const-string v2, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity"

    .line 25
    .line 26
    const-string v3, "CaptionsSettingsActivity.java"

    .line 27
    .line 28
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Llpe;

    .line 33
    .line 34
    const-string v0, "Tried to hide banner %s but it was unexpectedly not found"

    .line 35
    .line 36
    invoke-interface {p0, v0, p1}, Llpe;->t(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    return-void
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method


# virtual methods
.method final g(I)Lcom/android/settingslib/widget/BannerMessagePreference;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->G:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsServiceEnabledPreferenceFragment;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsServiceEnabledPreferenceFragment;->e()Landroidx/preference/PreferenceScreen;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {v0, p0}, Landroidx/preference/PreferenceGroup;->l(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/android/settingslib/widget/BannerMessagePreference;

    .line 20
    .line 21
    return-object p0
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final h(Z)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0x7f1300b6

    .line 3
    .line 4
    .line 5
    const v2, 0x7f1300e6

    .line 6
    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    const-string v4, "handleModelAvailable"

    .line 10
    .line 11
    const-string v5, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity"

    .line 12
    .line 13
    const-string v6, "CaptionsSettingsActivity.java"

    .line 14
    .line 15
    if-nez p1, :cond_2

    .line 16
    .line 17
    sget-object p1, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->p:Llph;

    .line 18
    .line 19
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Llpe;

    .line 24
    .line 25
    const/16 v7, 0x164

    .line 26
    .line 27
    invoke-interface {p1, v5, v4, v7, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Llpe;

    .line 32
    .line 33
    const-string v4, "handleModelAvailableResult(): Model is is not available, showing download view"

    .line 34
    .line 35
    invoke-interface {p1, v4}, Llpe;->s(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->t:Lcji;

    .line 39
    .line 40
    invoke-interface {p1}, Lcji;->R()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    invoke-direct {p0, v1}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->y(I)Lcom/android/settingslib/widget/BannerMessagePreference;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_0

    .line 51
    .line 52
    const v1, 0x7f1300b7

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v1}, Lcom/android/settingslib/widget/BannerMessagePreference;->l(I)V

    .line 56
    .line 57
    .line 58
    new-instance v1, Lczb;

    .line 59
    .line 60
    invoke-direct {v1, p0, v0}, Lczb;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v1}, Lcom/android/settingslib/widget/BannerMessagePreference;->j(Landroid/view/View$OnClickListener;)V

    .line 64
    .line 65
    .line 66
    :cond_0
    new-instance p1, Lacj;

    .line 67
    .line 68
    invoke-direct {p1, p0}, Lacj;-><init>(Lack;)V

    .line 69
    .line 70
    .line 71
    const-class v0, Lcyq;

    .line 72
    .line 73
    invoke-virtual {p1, v0}, Lacj;->a(Ljava/lang/Class;)Lace;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Lcyq;

    .line 78
    .line 79
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->I:Lcyq;

    .line 80
    .line 81
    iget-object p1, p1, Lcyq;->b:Labl;

    .line 82
    .line 83
    new-instance v0, Lczf;

    .line 84
    .line 85
    invoke-direct {v0, p0, v3}, Lczf;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, p0, v0}, Labk;->d(Labc;Labm;)V

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->I:Lcyq;

    .line 92
    .line 93
    invoke-static {p0}, Lckz;->a(Landroid/content/Context;)Lman;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    new-instance v1, Lcyj;

    .line 98
    .line 99
    invoke-direct {v1, p0}, Lcyj;-><init>(Landroid/content/Context;)V

    .line 100
    .line 101
    .line 102
    iget-object p0, p1, Lcyq;->c:Ljava/util/concurrent/ExecutorService;

    .line 103
    .line 104
    invoke-static {v0, v1, p0}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    new-instance v0, Lcym;

    .line 109
    .line 110
    invoke-direct {v0, p1}, Lcym;-><init>(Lcyq;)V

    .line 111
    .line 112
    .line 113
    iget-object p1, p1, Lcyq;->c:Ljava/util/concurrent/ExecutorService;

    .line 114
    .line 115
    invoke-static {p0, v0, p1}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :cond_1
    invoke-direct {p0, v2}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->y(I)Lcom/android/settingslib/widget/BannerMessagePreference;

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_2
    invoke-static {p0}, Ldor;->v(Landroid/content/Context;)Z

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    if-eqz p1, :cond_4

    .line 128
    .line 129
    sget-object p1, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->p:Llph;

    .line 130
    .line 131
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    check-cast v7, Llpe;

    .line 136
    .line 137
    const/16 v8, 0x174

    .line 138
    .line 139
    invoke-interface {v7, v5, v4, v8, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    check-cast v7, Llpe;

    .line 144
    .line 145
    const-string v8, "handleModelAvailableResult(): Model and permissions available, enabling toggle"

    .line 146
    .line 147
    invoke-interface {v7, v8}, Llpe;->s(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    iget-object v7, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->G:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsServiceEnabledPreferenceFragment;

    .line 151
    .line 152
    if-eqz v7, :cond_3

    .line 153
    .line 154
    iget-object p1, v7, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsServiceEnabledPreferenceFragment;->d:Lcom/android/settingslib/widget/MainSwitchPreference;

    .line 155
    .line 156
    invoke-virtual {p1, v3}, Landroidx/preference/Preference;->F(Z)V

    .line 157
    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_3
    invoke-virtual {p1}, Llns;->g()Lloq;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    check-cast p1, Llpe;

    .line 165
    .line 166
    const/16 v7, 0x179

    .line 167
    .line 168
    invoke-interface {p1, v5, v4, v7, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    check-cast p1, Llpe;

    .line 173
    .line 174
    const-string v4, "handleModelAvailableResult(): captionsServiceEnabledPreferenceFragment is null"

    .line 175
    .line 176
    invoke-interface {p1, v4}, Llpe;->s(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    :goto_0
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->t:Lcji;

    .line 180
    .line 181
    invoke-interface {p1}, Lcji;->J()Z

    .line 182
    .line 183
    .line 184
    move-result p1

    .line 185
    if-eqz p1, :cond_4

    .line 186
    .line 187
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->x:Lj$/util/Optional;

    .line 188
    .line 189
    new-instance v4, Lcza;

    .line 190
    .line 191
    invoke-direct {v4, p0, v3}, Lcza;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p1, v4}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 195
    .line 196
    .line 197
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->t:Lcji;

    .line 198
    .line 199
    invoke-interface {p1}, Lcji;->ac()Z

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    if-eqz p1, :cond_4

    .line 204
    .line 205
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->t:Lcji;

    .line 206
    .line 207
    invoke-interface {p1}, Lcji;->ah()Z

    .line 208
    .line 209
    .line 210
    move-result p1

    .line 211
    if-nez p1, :cond_4

    .line 212
    .line 213
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->y:Lj$/util/Optional;

    .line 214
    .line 215
    new-instance v3, Lcza;

    .line 216
    .line 217
    invoke-direct {v3, p0, v0}, Lcza;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;I)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {p1, v3}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 221
    .line 222
    .line 223
    :cond_4
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->t:Lcji;

    .line 224
    .line 225
    invoke-interface {p1}, Lcji;->R()Z

    .line 226
    .line 227
    .line 228
    move-result p1

    .line 229
    if-eqz p1, :cond_5

    .line 230
    .line 231
    invoke-direct {p0, v1}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->z(I)V

    .line 232
    .line 233
    .line 234
    return-void

    .line 235
    :cond_5
    invoke-direct {p0, v2}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->z(I)V

    .line 236
    .line 237
    .line 238
    return-void
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
.end method

.method protected final onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lczi;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/16 p2, 0x7c1

    .line 5
    .line 6
    if-ne p1, p2, :cond_0

    .line 7
    .line 8
    invoke-static {p0}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->A()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lczi;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->D:Leqg;

    .line 5
    .line 6
    const-string v0, "CaptionsSettingsActivity"

    .line 7
    .line 8
    const-string v1, "onCreate"

    .line 9
    .line 10
    invoke-interface {p1, v0, v1}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    new-instance v0, Lczg;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lczg;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1, v0}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final onDestroy()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->D:Leqg;

    .line 2
    .line 3
    const-string v1, "CaptionsSettingsActivity"

    .line 4
    .line 5
    const-string v2, "onDestroy"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcyz;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, v2}, Lcyz;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    invoke-super {p0}, Lczi;->onDestroy()V

    .line 20
    .line 21
    .line 22
    return-void
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 5

    .line 1
    invoke-super {p0, p1, p2, p3}, Lczi;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->p:Llph;

    .line 5
    .line 6
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Llpe;

    .line 11
    .line 12
    const-string v1, "onRequestPermissionsResult"

    .line 13
    .line 14
    const/16 v2, 0x25d

    .line 15
    .line 16
    const-string v3, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity"

    .line 17
    .line 18
    const-string v4, "CaptionsSettingsActivity.java"

    .line 19
    .line 20
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Llpe;

    .line 25
    .line 26
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {p2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {p3}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    const-string v4, "onRequestPermissionsResult(): permission returned: %d, %s, %s"

    .line 39
    .line 40
    invoke-interface {v0, v4, v1, v2, v3}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    const/16 v0, 0x7c0

    .line 44
    .line 45
    if-ne p1, v0, :cond_1

    .line 46
    .line 47
    const/4 p1, 0x0

    .line 48
    aget-object p2, p2, p1

    .line 49
    .line 50
    const-string v0, "android.permission.RECORD_AUDIO"

    .line 51
    .line 52
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    if-eqz p2, :cond_1

    .line 57
    .line 58
    aget p1, p3, p1

    .line 59
    .line 60
    if-eqz p1, :cond_0

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->A()V

    .line 64
    .line 65
    .line 66
    :cond_1
    :goto_0
    return-void
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public final onResume()V
    .locals 5

    .line 1
    invoke-super {p0}, Lczi;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->getIntent()Landroid/content/Intent;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-boolean v1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->M:Z

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const-string v1, "extra_activity_focus_bottom"

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->p:Llph;

    .line 25
    .line 26
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Llpe;

    .line 31
    .line 32
    const-string v1, "maybeFocusBottom"

    .line 33
    .line 34
    const/16 v2, 0x2b0

    .line 35
    .line 36
    const-string v3, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity"

    .line 37
    .line 38
    const-string v4, "CaptionsSettingsActivity.java"

    .line 39
    .line 40
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Llpe;

    .line 45
    .line 46
    const-string v1, "maybeFocusBottom(): Moving scrollview focus to bottom!"

    .line 47
    .line 48
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const v0, 0x7f0a00bb

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Landroidx/core/widget/NestedScrollView;

    .line 59
    .line 60
    new-instance v1, Lcyz;

    .line 61
    .line 62
    const/4 v2, 0x4

    .line 63
    invoke-direct {v1, v0, v2}, Lcyz;-><init>(Ljava/lang/Object;I)V

    .line 64
    .line 65
    .line 66
    const-wide/16 v2, 0x12c

    .line 67
    .line 68
    invoke-virtual {v0, v1, v2, v3}, Landroidx/core/widget/NestedScrollView;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 69
    .line 70
    .line 71
    const/4 v0, 0x1

    .line 72
    iput-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->M:Z

    .line 73
    .line 74
    :cond_1
    :goto_0
    return-void
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method protected final onStart()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->D:Leqg;

    .line 2
    .line 3
    const-string v1, "CaptionsSettingsActivity"

    .line 4
    .line 5
    const-string v2, "onStart"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcyz;

    .line 11
    .line 12
    const/16 v2, 0xa

    .line 13
    .line 14
    invoke-direct {v1, p0, v2}, Lcyz;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    invoke-super {p0}, Lczi;->onStart()V

    .line 21
    .line 22
    .line 23
    return-void
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method protected final onStop()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->D:Leqg;

    .line 2
    .line 3
    const-string v1, "CaptionsSettingsActivity"

    .line 4
    .line 5
    const-string v2, "onStop"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcyz;

    .line 11
    .line 12
    const/4 v2, 0x2

    .line 13
    invoke-direct {v1, p0, v2}, Lcyz;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    invoke-super {p0}, Lczi;->onStop()V

    .line 20
    .line 21
    .line 22
    return-void
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final r(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->A:Lj$/util/Optional;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Lczc;

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-direct {p1, v0}, Lczc;-><init>(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    new-instance p1, Lczc;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-direct {p1, v0}, Lczc;-><init>(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 22
    .line 23
    .line 24
    return-void
    .line 25
.end method

.method public final s()V
    .locals 4

    .line 1
    const v0, 0x7f1300e3

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->g(I)Lcom/android/settingslib/widget/BannerMessagePreference;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->p:Llph;

    .line 11
    .line 12
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Llpe;

    .line 17
    .line 18
    const-string v0, "maybeShowPermissionsView"

    .line 19
    .line 20
    const/16 v1, 0x1a4

    .line 21
    .line 22
    const-string v2, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity"

    .line 23
    .line 24
    const-string v3, "CaptionsSettingsActivity.java"

    .line 25
    .line 26
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Llpe;

    .line 31
    .line 32
    const-string v0, "maybeShowPermissionsView(): Permissions banner message not found, skipping permissions check"

    .line 33
    .line 34
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    invoke-static {p0}, Ldor;->v(Landroid/content/Context;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_1

    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    invoke-virtual {v0, v1}, Landroidx/preference/Preference;->M(Z)V

    .line 46
    .line 47
    .line 48
    const v1, 0x7f1300e4

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Lcom/android/settingslib/widget/BannerMessagePreference;->l(I)V

    .line 52
    .line 53
    .line 54
    new-instance v1, Lczb;

    .line 55
    .line 56
    const/4 v2, 0x4

    .line 57
    invoke-direct {v1, p0, v2}, Lczb;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Lcom/android/settingslib/widget/BannerMessagePreference;->j(Landroid/view/View$OnClickListener;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_1
    const/4 p0, 0x0

    .line 65
    invoke-virtual {v0, p0}, Landroidx/preference/Preference;->M(Z)V

    .line 66
    .line 67
    .line 68
    return-void
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method public final t()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Landroid/content/Intent;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->getPackageName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v2, "package:"

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const-string v2, "android.settings.action.MANAGE_OVERLAY_PERMISSION"

    .line 24
    .line 25
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 30
    .line 31
    .line 32
    const/16 v1, 0x7c1

    .line 33
    .line 34
    invoke-virtual {p0, v0, v1}, Lni;->startActivityForResult(Landroid/content/Intent;I)V

    .line 35
    .line 36
    .line 37
    :cond_0
    const-string v0, "android.permission.RECORD_AUDIO"

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->checkSelfPermission(Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->u()V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method final u()V
    .locals 2

    .line 1
    const-string v0, "android.permission.RECORD_AUDIO"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x7c0

    .line 8
    .line 9
    invoke-static {p0, v0, v1}, Ltk;->a(Landroid/app/Activity;[Ljava/lang/String;I)V

    .line 10
    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final v()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->E:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->K:Lbdy;

    .line 11
    .line 12
    invoke-virtual {v0}, Lbdy;->d()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    const/16 v2, 0x14

    .line 17
    .line 18
    shr-long/2addr v0, v2

    .line 19
    new-instance v2, Landroid/app/AlertDialog$Builder;

    .line 20
    .line 21
    invoke-direct {v2, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const v1, 0x7f1300bb

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v1, v0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v2, v0}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const v1, 0x7f1300ba

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(I)Landroid/app/AlertDialog$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v1, Lcze;

    .line 51
    .line 52
    invoke-direct {v1, p0}, Lcze;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;)V

    .line 53
    .line 54
    .line 55
    const p0, 0x7f1300b9

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, p0, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    const/high16 v0, 0x1040000

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    invoke-virtual {p0, v0, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-virtual {p0}, Landroid/app/AlertDialog;->show()V

    .line 74
    .line 75
    .line 76
    return-void
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method public final w(Z)V
    .locals 4

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const-string p1, "android.permission.RECORD_AUDIO"

    .line 4
    .line 5
    invoke-static {p0, p1}, Ltx;->b(Landroid/content/Context;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object p1, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->p:Llph;

    .line 14
    .line 15
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Llpe;

    .line 20
    .line 21
    const-string v0, "handleVolumeControlSwitchChange"

    .line 22
    .line 23
    const/16 v1, 0x23e

    .line 24
    .line 25
    const-string v2, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity"

    .line 26
    .line 27
    const-string v3, "CaptionsSettingsActivity.java"

    .line 28
    .line 29
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Llpe;

    .line 34
    .line 35
    const-string v0, "handleVolumeControlSwitchChange(): permission denied"

    .line 36
    .line 37
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->u()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    const/4 p1, 0x2

    .line 45
    :goto_0
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->q:Lcic;

    .line 46
    .line 47
    invoke-interface {p0, p1}, Lcic;->g(I)V

    .line 48
    .line 49
    .line 50
    return-void
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
