.class public abstract Ldai;
.super Laen;
.source "PG"

# interfaces
.implements Lndy;


# instance fields
.field private volatile ae:Lndj;

.field private final af:Ljava/lang/Object;

.field private ag:Z

.field private c:Landroid/content/ContextWrapper;

.field private d:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Laen;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ldai;->af:Ljava/lang/Object;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Ldai;->ag:Z

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private final aD()V
    .locals 2

    .line 1
    iget-object v0, p0, Ldai;->c:Landroid/content/ContextWrapper;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Laen;->u()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lndt;

    .line 10
    .line 11
    invoke-direct {v1, v0, p0}, Lndt;-><init>(Landroid/content/Context;Lac;)V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Ldai;->c:Landroid/content/ContextWrapper;

    .line 15
    .line 16
    invoke-super {p0}, Laen;->u()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lmic;->F(Landroid/content/Context;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput-boolean v0, p0, Ldai;->d:Z

    .line 25
    .line 26
    :cond_0
    return-void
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


# virtual methods
.method public final K()Lacg;
    .locals 1

    .line 1
    invoke-super {p0}, Laen;->K()Lacg;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Logl;->aa(Lac;Lacg;)Lacg;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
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

.method public final R(Landroid/app/Activity;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Laen;->R(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Ldai;->c:Landroid/content/ContextWrapper;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-static {v0}, Lndj;->a(Landroid/content/Context;)Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-ne v0, p1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v2, v1

    .line 18
    :cond_1
    :goto_0
    new-array p1, v1, [Ljava/lang/Object;

    .line 19
    .line 20
    const-string v0, "onAttach called multiple times with different Context! Hilt Fragments should not be retained."

    .line 21
    .line 22
    invoke-static {v2, v0, p1}, Logl;->W(ZLjava/lang/String;[Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0}, Ldai;->aD()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Ldai;->aH()V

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

.method public final aG()Lndj;
    .locals 2

    .line 1
    iget-object v0, p0, Ldai;->ae:Lndj;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Ldai;->af:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Ldai;->ae:Lndj;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lndj;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lndj;-><init>(Lac;)V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Ldai;->ae:Lndj;

    .line 18
    .line 19
    :cond_0
    monitor-exit v0

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p0

    .line 24
    :cond_1
    :goto_0
    iget-object p0, p0, Ldai;->ae:Lndj;

    .line 25
    .line 26
    return-object p0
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

.method protected final aH()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Ldai;->ag:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Ldai;->ag:Z

    .line 7
    .line 8
    invoke-virtual {p0}, Ldai;->bh()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;

    .line 13
    .line 14
    check-cast v0, Lbjz;

    .line 15
    .line 16
    iget-object v1, v0, Lbjz;->b:Lbkc;

    .line 17
    .line 18
    iget-object v1, v1, Lbkc;->aI:Lneh;

    .line 19
    .line 20
    invoke-interface {v1}, Lneh;->a()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcrk;

    .line 25
    .line 26
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->ak:Lcrk;

    .line 27
    .line 28
    iget-object v1, v0, Lbjz;->b:Lbkc;

    .line 29
    .line 30
    iget-object v1, v1, Lbkc;->aK:Lneh;

    .line 31
    .line 32
    invoke-interface {v1}, Lneh;->a()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Lcic;

    .line 37
    .line 38
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->al:Lcic;

    .line 39
    .line 40
    iget-object v1, v0, Lbjz;->b:Lbkc;

    .line 41
    .line 42
    iget-object v1, v1, Lbkc;->aA:Lneh;

    .line 43
    .line 44
    invoke-interface {v1}, Lneh;->a()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Lcpc;

    .line 49
    .line 50
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->am:Lcpc;

    .line 51
    .line 52
    iget-object v1, v0, Lbjz;->b:Lbkc;

    .line 53
    .line 54
    iget-object v1, v1, Lbkc;->ay:Lneh;

    .line 55
    .line 56
    invoke-interface {v1}, Lneh;->a()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Lcji;

    .line 61
    .line 62
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->an:Lcji;

    .line 63
    .line 64
    iget-object v1, v0, Lbjz;->c:Lbjx;

    .line 65
    .line 66
    invoke-virtual {v1}, Lbjx;->c()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->ao:Lj$/util/Optional;

    .line 75
    .line 76
    iget-object v1, v0, Lbjz;->c:Lbjx;

    .line 77
    .line 78
    invoke-virtual {v1}, Lbjx;->b()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->ap:Lj$/util/Optional;

    .line 87
    .line 88
    iget-object v1, v0, Lbjz;->b:Lbkc;

    .line 89
    .line 90
    iget-object v1, v1, Lbkc;->aE:Lneh;

    .line 91
    .line 92
    invoke-interface {v1}, Lneh;->a()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    check-cast v1, Lcnt;

    .line 97
    .line 98
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->aq:Lcnt;

    .line 99
    .line 100
    iget-object v0, v0, Lbjz;->b:Lbkc;

    .line 101
    .line 102
    iget-object v0, v0, Lbkc;->aH:Lneh;

    .line 103
    .line 104
    invoke-interface {v0}, Lneh;->a()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Lcly;

    .line 109
    .line 110
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->ar:Lcly;

    .line 111
    .line 112
    :cond_0
    return-void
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

.method public final bridge synthetic aV()Lndx;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ldai;->aG()Lndj;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final bh()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ldai;->aG()Lndj;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lndj;->bh()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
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

.method public final d(Landroid/os/Bundle;)Landroid/view/LayoutInflater;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lac;->am()Landroid/view/LayoutInflater;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lndt;

    .line 6
    .line 7
    invoke-direct {v0, p1, p0}, Lndt;-><init>(Landroid/view/LayoutInflater;Lac;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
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

.method public final f(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Laen;->f(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Ldai;->aD()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Ldai;->aH()V

    .line 8
    .line 9
    .line 10
    return-void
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

.method public final u()Landroid/content/Context;
    .locals 1

    .line 1
    invoke-super {p0}, Laen;->u()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Ldai;->d:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-direct {p0}, Ldai;->aD()V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Ldai;->c:Landroid/content/ContextWrapper;

    .line 17
    .line 18
    return-object p0
.end method
