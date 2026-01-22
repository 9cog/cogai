.class public final Lcld;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;
.implements Lccu;
.implements Lcos;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Lcji;

.field public final c:Lcto;

.field public final d:Lcot;

.field public final e:Lj$/util/Optional;

.field public final f:Lekv;

.field public final g:Landroid/content/SharedPreferences;

.field public final h:Lctn;

.field private final i:Landroid/content/Context;

.field private final j:Lcic;

.field private final k:Ldcw;

.field private final l:Lcnt;

.field private final m:Lcpd;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcld;->a:Llph;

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

.method public constructor <init>(Landroid/content/Context;Lcic;Ldcw;Lcto;Lcji;Lcnt;Lcpd;Lcot;Lj$/util/Optional;Lekz;Landroid/content/SharedPreferences;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lclb;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lclb;-><init>(Lcld;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcld;->h:Lctn;

    .line 10
    .line 11
    iput-object p1, p0, Lcld;->i:Landroid/content/Context;

    .line 12
    .line 13
    iput-object p2, p0, Lcld;->j:Lcic;

    .line 14
    .line 15
    iput-object p3, p0, Lcld;->k:Ldcw;

    .line 16
    .line 17
    iput-object p5, p0, Lcld;->b:Lcji;

    .line 18
    .line 19
    iput-object p6, p0, Lcld;->l:Lcnt;

    .line 20
    .line 21
    iput-object p7, p0, Lcld;->m:Lcpd;

    .line 22
    .line 23
    iput-object p4, p0, Lcld;->c:Lcto;

    .line 24
    .line 25
    iput-object p8, p0, Lcld;->d:Lcot;

    .line 26
    .line 27
    iput-object p9, p0, Lcld;->e:Lj$/util/Optional;

    .line 28
    .line 29
    check-cast p10, Lekv;

    .line 30
    .line 31
    iput-object p10, p0, Lcld;->f:Lekv;

    .line 32
    .line 33
    iput-object p11, p0, Lcld;->g:Landroid/content/SharedPreferences;

    .line 34
    .line 35
    return-void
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
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
.end method

.method private final h()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcld;->m:Lcpd;

    .line 2
    .line 3
    invoke-interface {v0}, Lcpd;->s()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcld;->i:Landroid/content/Context;

    .line 10
    .line 11
    const-class v1, Landroid/app/ActivityManager;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroid/app/ActivityManager;

    .line 18
    .line 19
    const v1, 0x7fffffff

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/app/ActivityManager;->getRunningServices(I)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Landroid/app/ActivityManager$RunningServiceInfo;

    .line 41
    .line 42
    iget-object v1, v1, Landroid/app/ActivityManager$RunningServiceInfo;->service:Landroid/content/ComponentName;

    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-string v2, "com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService"

    .line 49
    .line 50
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_0

    .line 55
    .line 56
    iget-object v0, p0, Lcld;->i:Landroid/content/Context;

    .line 57
    .line 58
    new-instance v1, Landroid/content/Intent;

    .line 59
    .line 60
    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v3, "com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService#ACTION_HIDE_PROMO_CHIP"

    .line 64
    .line 65
    invoke-virtual {v1, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iget-object v3, p0, Lcld;->i:Landroid/content/Context;

    .line 70
    .line 71
    invoke-virtual {v1, v3, v2}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v0, v1}, Landroid/content/Context;->startForegroundService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 76
    .line 77
    .line 78
    iget-object p0, p0, Lcld;->m:Lcpd;

    .line 79
    .line 80
    invoke-interface {p0}, Lcpd;->h()V

    .line 81
    .line 82
    .line 83
    :cond_1
    return-void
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


# virtual methods
.method public final a(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcld;->f(Z)V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final b()V
    .locals 5

    .line 1
    sget-object v0, Lcld;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onCaptionsEnabled"

    .line 10
    .line 11
    const/16 v2, 0xa0

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsActivationOrchestrator"

    .line 14
    .line 15
    const-string v4, "CaptionsActivationOrchestrator.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "CaptionsActivationOrchestrator::onCaptionsEnabled()"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcld;->b:Lcji;

    .line 29
    .line 30
    invoke-interface {v0}, Lcji;->F()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    invoke-direct {p0}, Lcld;->h()V

    .line 38
    .line 39
    .line 40
    return-void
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

.method public final c(Lcct;Ljava/util/Locale;Ljava/lang/String;)V
    .locals 5

    .line 1
    sget-object v0, Lcld;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onMeetActivationCondition"

    .line 10
    .line 11
    const/16 v2, 0x87

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsActivationOrchestrator"

    .line 14
    .line 15
    const-string v4, "CaptionsActivationOrchestrator.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "CaptionsActivationOrchestrator::onMeetActivationCondition(): event:%s, locale: %s packageName: %s"

    .line 24
    .line 25
    invoke-interface {v0, v1, p1, p2, p3}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcld;->m:Lcpd;

    .line 29
    .line 30
    invoke-interface {p1}, Lcpd;->s()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    iget-object p1, p0, Lcld;->i:Landroid/content/Context;

    .line 37
    .line 38
    new-instance v0, Landroid/content/Intent;

    .line 39
    .line 40
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v1, "com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService#ACTION_SHOW_PROMO_CHIP"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget-object v1, p0, Lcld;->i:Landroid/content/Context;

    .line 50
    .line 51
    const-string v2, "com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService"

    .line 52
    .line 53
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-string v1, "android.intent.extra.PACKAGE_NAME"

    .line 58
    .line 59
    invoke-virtual {v0, v1, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    const-string v0, "extra_locale"

    .line 64
    .line 65
    invoke-virtual {p3, v0, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    invoke-virtual {p1, p2}, Landroid/content/Context;->startForegroundService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcld;->m:Lcpd;

    .line 73
    .line 74
    invoke-interface {p1}, Lcpd;->i()V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcld;->m:Lcpd;

    .line 78
    .line 79
    invoke-interface {p1}, Lcpd;->a()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    const/4 p2, 0x3

    .line 84
    if-lt p1, p2, :cond_0

    .line 85
    .line 86
    iget-object p0, p0, Lcld;->m:Lcpd;

    .line 87
    .line 88
    invoke-interface {p0}, Lcpd;->z()V

    .line 89
    .line 90
    .line 91
    :cond_0
    return-void
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public final d()V
    .locals 5

    .line 1
    sget-object v0, Lcld;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onNoMediaPlaybackStarted"

    .line 10
    .line 11
    const/16 v2, 0x99

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsActivationOrchestrator"

    .line 14
    .line 15
    const-string v4, "CaptionsActivationOrchestrator.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "CaptionsActivationOrchestrator::onNoMediaPlaybackStarted()"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0}, Lcld;->h()V

    .line 29
    .line 30
    .line 31
    return-void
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

.method public final synthetic e()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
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

.method public final declared-synchronized f(Z)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcld;->d:Lcot;

    .line 3
    .line 4
    invoke-interface {v0}, Lcot;->e()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    sget-object v0, Lcld;->a:Llph;

    .line 11
    .line 12
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Llpe;

    .line 17
    .line 18
    const-string v1, "CaptionsActivationOrchestrator.java"

    .line 19
    .line 20
    const-string v2, "com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsActivationOrchestrator"

    .line 21
    .line 22
    const-string v3, "updateTriggerState"

    .line 23
    .line 24
    const/16 v4, 0xdb

    .line 25
    .line 26
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Llpe;

    .line 31
    .line 32
    const-string v1, "updateTriggerState(): starting trigger."

    .line 33
    .line 34
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcld;->k:Ldcw;

    .line 38
    .line 39
    invoke-interface {v0, p1}, Ldcw;->a(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    monitor-exit p0

    .line 43
    return-void

    .line 44
    :cond_0
    :try_start_1
    sget-object v0, Lcld;->a:Llph;

    .line 45
    .line 46
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Llpe;

    .line 51
    .line 52
    const-string v1, "CaptionsActivationOrchestrator.java"

    .line 53
    .line 54
    const-string v2, "com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsActivationOrchestrator"

    .line 55
    .line 56
    const-string v3, "updateTriggerState"

    .line 57
    .line 58
    const/16 v4, 0xde

    .line 59
    .line 60
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Llpe;

    .line 65
    .line 66
    const-string v1, "updateTriggerState(): stopping trigger."

    .line 67
    .line 68
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcld;->k:Ldcw;

    .line 72
    .line 73
    invoke-interface {v0}, Ldcw;->b()V

    .line 74
    .line 75
    .line 76
    if-eqz p1, :cond_1

    .line 77
    .line 78
    iget-object p1, p0, Lcld;->m:Lcpd;

    .line 79
    .line 80
    invoke-interface {p1}, Lcpd;->z()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    .line 82
    .line 83
    monitor-exit p0

    .line 84
    return-void

    .line 85
    :cond_1
    monitor-exit p0

    .line 86
    return-void

    .line 87
    :catchall_0
    move-exception p1

    .line 88
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 89
    throw p1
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
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method final g(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcld;->j:Lcic;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcic;->f(I)Lman;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Lclc;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lclc;-><init>(Lcld;)V

    .line 10
    .line 11
    .line 12
    sget-object p0, Llzj;->a:Llzj;

    .line 13
    .line 14
    invoke-static {p1, v0, p0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 15
    .line 16
    .line 17
    return-void
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcld;->i:Landroid/content/Context;

    .line 2
    .line 3
    const v1, 0x7f1300de

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcld;->l:Lcnt;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-interface {p1, v0, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-interface {v1, p2, v0}, Lcnt;->w(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object p0, p0, Lcld;->f:Lekv;

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lekv;->f(Landroid/content/SharedPreferences;)V

    .line 29
    .line 30
    .line 31
    return-void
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
.end method
