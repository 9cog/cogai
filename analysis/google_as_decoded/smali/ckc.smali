.class public final Lckc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lclo;


# instance fields
.field public final synthetic a:Lckq;


# direct methods
.method public constructor <init>(Lckq;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lckc;->a:Lckq;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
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


# virtual methods
.method public final a(Lj$/util/Optional;)V
    .locals 7

    .line 1
    :try_start_0
    iget-object p0, p0, Lckc;->a:Lckq;

    .line 2
    .line 3
    new-instance v0, Lcjx;

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    invoke-direct {v0, v1}, Lcjx;-><init>(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, v0}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ljava/lang/String;

    .line 19
    .line 20
    invoke-interface {p0, p1}, Lckq;->g(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catch_0
    move-exception p0

    .line 25
    move-object v6, p0

    .line 26
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->a:Llph;

    .line 27
    .line 28
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v3, "onLanguageActivityResult"

    .line 33
    .line 34
    const/16 v4, 0x1f5

    .line 35
    .line 36
    const-string v1, "onLanguageActivityResult(): Remote error while updating listener."

    .line 37
    .line 38
    const-string v2, "com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$3"

    .line 39
    .line 40
    const-string v5, "CaptionsDownloadService.java"

    .line 41
    .line 42
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    return-void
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

.method public final aY(Llgy;)V
    .locals 7

    .line 1
    :try_start_0
    iget-object p0, p0, Lckc;->a:Lckq;

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->a:Llph;

    .line 4
    .line 5
    new-instance v0, Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Llgy;->p()Llhz;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Llhz;->br()Llnq;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Ljava/util/Locale;

    .line 29
    .line 30
    invoke-virtual {p1, v2}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Lcll;

    .line 35
    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iget v3, v3, Lcll;->e:I

    .line 43
    .line 44
    invoke-virtual {v0, v2, v3}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    invoke-interface {p0, v0}, Lckq;->h(Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :catch_0
    move-exception p0

    .line 53
    move-object v6, p0

    .line 54
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->a:Llph;

    .line 55
    .line 56
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const-string v3, "onLanguageStatesChanged"

    .line 61
    .line 62
    const/16 v4, 0x1ea

    .line 63
    .line 64
    const-string v1, "onLanguageStatesChanged(): Remote error while updating listener."

    .line 65
    .line 66
    const-string v2, "com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$3"

    .line 67
    .line 68
    const-string v5, "CaptionsDownloadService.java"

    .line 69
    .line 70
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    return-void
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
.end method

.method public final c(Z)V
    .locals 7

    .line 1
    :try_start_0
    iget-object p0, p0, Lckc;->a:Lckq;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lckq;->j(Z)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p0

    .line 8
    move-object v6, p0

    .line 9
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v3, "onShouldShowTranslateChipChanged"

    .line 16
    .line 17
    const/16 v4, 0x1ff

    .line 18
    .line 19
    const-string v1, "onLanguageActivityResult(): Remote error while updating listener."

    .line 20
    .line 21
    const-string v2, "com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$3"

    .line 22
    .line 23
    const-string v5, "CaptionsDownloadService.java"

    .line 24
    .line 25
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    return-void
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
.end method

.method public final d()V
    .locals 7

    .line 1
    :try_start_0
    iget-object p0, p0, Lckc;->a:Lckq;

    .line 2
    .line 3
    invoke-interface {p0}, Lckq;->k()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p0

    .line 8
    move-object v6, p0

    .line 9
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v3, "onTranslateActivated"

    .line 16
    .line 17
    const/16 v4, 0x1d4

    .line 18
    .line 19
    const-string v1, "onTranslateActivated(): Remote error while updating listener."

    .line 20
    .line 21
    const-string v2, "com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$3"

    .line 22
    .line 23
    const-string v5, "CaptionsDownloadService.java"

    .line 24
    .line 25
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    return-void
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

.method public final e()V
    .locals 7

    .line 1
    :try_start_0
    iget-object p0, p0, Lckc;->a:Lckq;

    .line 2
    .line 3
    invoke-interface {p0}, Lckq;->l()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p0

    .line 8
    move-object v6, p0

    .line 9
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v3, "onTranslateDeactivated"

    .line 16
    .line 17
    const/16 v4, 0x1df

    .line 18
    .line 19
    const-string v1, "onTranslateDeactivated(): Remote error while updating listener."

    .line 20
    .line 21
    const-string v2, "com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$3"

    .line 22
    .line 23
    const-string v5, "CaptionsDownloadService.java"

    .line 24
    .line 25
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    return-void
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

.method public final f(Ljava/util/Locale;)V
    .locals 7

    .line 1
    :try_start_0
    iget-object p0, p0, Lckc;->a:Lckq;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lckq;->e(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catch_0
    move-exception p0

    .line 12
    move-object v6, p0

    .line 13
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->a:Llph;

    .line 14
    .line 15
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v3, "onUserSelectedAudioLanguageChanged"

    .line 20
    .line 21
    const/16 v4, 0x1be

    .line 22
    .line 23
    const-string v1, "onUserSelectedAudioLanguageChanged(): Remote error while updating listener."

    .line 24
    .line 25
    const-string v2, "com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$3"

    .line 26
    .line 27
    const-string v5, "CaptionsDownloadService.java"

    .line 28
    .line 29
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    return-void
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
