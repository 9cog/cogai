.class public final Lckm;
.super Lbjp;
.source "PG"

# interfaces
.implements Lckn;


# instance fields
.field final synthetic a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    const-string v0, "com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadService"

    invoke-direct {p0, v0}, Lbjp;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    const-string p1, "com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadService"

    invoke-direct {p0, p1}, Lbjp;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method private final c()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lckm;->o()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const-string v0, "multilang is disabled."

    .line 6
    .line 7
    invoke-static {p0, v0}, Lhgz;->an(ZLjava/lang/Object;)V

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
.end method

.method private final d()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lckm;->p()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    const-string v0, "translate is disabled."

    .line 6
    .line 7
    invoke-static {p0, v0}, Lhgz;->an(ZLjava/lang/Object;)V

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
.end method

.method private final o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->h:Lcji;

    .line 4
    .line 5
    invoke-interface {v0}, Lcji;->T()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->g:Lj$/util/Optional;

    .line 14
    .line 15
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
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

.method private final p()V
    .locals 0

    .line 1
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->h:Lcji;

    .line 4
    .line 5
    invoke-interface {p0}, Lcji;->am()V

    .line 6
    .line 7
    .line 8
    return-void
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


# virtual methods
.method public final b(Lckq;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->k:Ljava/util/Map;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lckc;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->g:Lj$/util/Optional;

    .line 16
    .line 17
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-interface {p0, p1}, Lclv;->n(Lckc;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
    .line 25
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lckm;->c()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->g:Lj$/util/Optional;

    .line 7
    .line 8
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0}, Lclv;->g()Ljava/util/Locale;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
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
.end method

.method public final f()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lckm;->c()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->g:Lj$/util/Optional;

    .line 7
    .line 8
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0}, Lclv;->h()Ljava/util/Locale;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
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
.end method

.method public final g(Lckq;)V
    .locals 3

    .line 1
    new-instance v0, Lcka;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcka;-><init>(Lckm;Lckq;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lckq;->asBinder()Landroid/os/IBinder;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-interface {v1, v0, v2}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, Lckq;->asBinder()Landroid/os/IBinder;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Lckd;

    .line 19
    .line 20
    invoke-direct {v2, p1, v0}, Lckd;-><init>(Lckq;Landroid/os/IBinder$DeathRecipient;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->j:Ljava/util/Map;

    .line 26
    .line 27
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    invoke-direct {p0}, Lckm;->o()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    invoke-direct {p0}, Lckm;->p()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    new-instance v0, Lckc;

    .line 41
    .line 42
    invoke-direct {v0, p1}, Lckc;-><init>(Lckq;)V

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 46
    .line 47
    iget-object v1, v1, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->g:Lj$/util/Optional;

    .line 48
    .line 49
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-interface {v1, v0}, Lclv;->m(Lckc;)V

    .line 54
    .line 55
    .line 56
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 57
    .line 58
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->k:Ljava/util/Map;

    .line 59
    .line 60
    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    return-void
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final h()V
    .locals 10

    .line 1
    iget-object v0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->a:Llph;

    .line 13
    .line 14
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Llpe;

    .line 19
    .line 20
    const-string v0, "downloadResourceInForeground"

    .line 21
    .line 22
    const/16 v1, 0xae

    .line 23
    .line 24
    const-string v2, "com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$2"

    .line 25
    .line 26
    const-string v3, "CaptionsDownloadService.java"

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
    const-string v0, "downloadResourceInForeground(): foreground download is already in progress"

    .line 35
    .line 36
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    iget-object v0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 41
    .line 42
    iget-object v2, v0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->e:Lepa;

    .line 43
    .line 44
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->c:Landroid/content/Context;

    .line 45
    .line 46
    const v3, 0x7f130097

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    iget-object v4, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 54
    .line 55
    iget-object v4, v4, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->c:Landroid/content/Context;

    .line 56
    .line 57
    const v5, 0x7f130098

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v2, v3, v4}, Lepa;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-class v3, Landroid/app/NotificationManager;

    .line 68
    .line 69
    invoke-virtual {v0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Landroid/app/NotificationManager;

    .line 74
    .line 75
    invoke-virtual {v3}, Landroid/app/NotificationManager;->getActiveNotifications()[Landroid/service/notification/StatusBarNotification;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    array-length v5, v4

    .line 80
    const/4 v6, 0x0

    .line 81
    move v7, v6

    .line 82
    :goto_0
    if-ge v7, v5, :cond_2

    .line 83
    .line 84
    aget-object v8, v4, v7

    .line 85
    .line 86
    invoke-virtual {v8}, Landroid/service/notification/StatusBarNotification;->getId()I

    .line 87
    .line 88
    .line 89
    move-result v8

    .line 90
    const v9, 0x83080

    .line 91
    .line 92
    .line 93
    if-ne v8, v9, :cond_1

    .line 94
    .line 95
    invoke-virtual {v2, v0}, Lepa;->a(Landroid/content/Context;)Landroid/app/Notification;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v3, v9, v0}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_2
    :goto_1
    iget-object v0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 107
    .line 108
    iget-object v2, v0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->d:Lcto;

    .line 109
    .line 110
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->i:Lctn;

    .line 111
    .line 112
    invoke-interface {v2, v0}, Lcto;->a(Lctn;)V

    .line 113
    .line 114
    .line 115
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 116
    .line 117
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->d:Lcto;

    .line 118
    .line 119
    sget-object v0, Lcre;->b:Lcre;

    .line 120
    .line 121
    invoke-interface {p0, v0, v6, v6, v1}, Lcto;->b(Lcre;ZZZ)V

    .line 122
    .line 123
    .line 124
    return-void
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

.method public final i(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->g:Lj$/util/Optional;

    .line 4
    .line 5
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p0, p1}, Lclv;->c(Lj$/util/Optional;)V

    .line 14
    .line 15
    .line 16
    return-void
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

.method public final j(Lckq;)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lckm;->b(Lckq;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->j:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {p1}, Lckq;->asBinder()Landroid/os/IBinder;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lckd;

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->a:Llph;

    .line 21
    .line 22
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Llpe;

    .line 27
    .line 28
    const-string p1, "removeListener"

    .line 29
    .line 30
    const/16 v0, 0x14c

    .line 31
    .line 32
    const-string v1, "com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$2"

    .line 33
    .line 34
    const-string v2, "CaptionsDownloadService.java"

    .line 35
    .line 36
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Llpe;

    .line 41
    .line 42
    const-string p1, "removeListener(): listener was not added before, will no-op"

    .line 43
    .line 44
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    invoke-interface {p1}, Lckq;->asBinder()Landroid/os/IBinder;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iget-object v0, v0, Lckd;->b:Landroid/os/IBinder$DeathRecipient;

    .line 53
    .line 54
    const/4 v2, 0x0

    .line 55
    invoke-interface {v1, v0, v2}, Landroid/os/IBinder;->unlinkToDeath(Landroid/os/IBinder$DeathRecipient;I)Z

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 59
    .line 60
    invoke-interface {p1}, Lckq;->asBinder()Landroid/os/IBinder;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->j:Ljava/util/Map;

    .line 65
    .line 66
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final k(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-direct {p0}, Lckm;->c()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 5
    .line 6
    invoke-static {p1}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->g:Lj$/util/Optional;

    .line 11
    .line 12
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p0, p1}, Lclv;->k(Ljava/util/Locale;)V

    .line 17
    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final l(Ljava/lang/String;Lcku;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lckm;->c()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->g:Lj$/util/Optional;

    .line 11
    .line 12
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p2}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    new-instance v0, Lcjx;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-direct {v0, v1}, Lcjx;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-interface {p0, p1, p2}, Lclv;->e(Ljava/util/Locale;Lj$/util/Optional;)V

    .line 31
    .line 32
    .line 33
    return-void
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

.method public final m(Ljava/lang/String;Ljava/lang/String;Lckk;Lckh;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lckm;->c()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcre;

    .line 5
    .line 6
    invoke-static {p1}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {v0, p2}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Lcre;

    .line 15
    .line 16
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 17
    .line 18
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->g:Lj$/util/Optional;

    .line 19
    .line 20
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p3}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    new-instance v0, Lcjx;

    .line 29
    .line 30
    const/4 v1, 0x2

    .line 31
    invoke-direct {v0, v1}, Lcjx;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p3, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-static {p4}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 39
    .line 40
    .line 41
    move-result-object p4

    .line 42
    new-instance v0, Lcjx;

    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    invoke-direct {v0, v1}, Lcjx;-><init>(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p4, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 49
    .line 50
    .line 51
    move-result-object p4

    .line 52
    invoke-interface {p0, p1, p2, p3, p4}, Lclv;->f(Ljava/util/Locale;Lcre;Lj$/util/Optional;Lj$/util/Optional;)V

    .line 53
    .line 54
    .line 55
    return-void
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
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method

.method public final n()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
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

.method protected final x(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 5

    .line 1
    const-string v0, "com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadServiceListener"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    packed-switch p1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :pswitch_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lckm;->i(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_6

    .line 23
    .line 24
    :pswitch_1
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 28
    .line 29
    .line 30
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0}, Lckm;->p()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_6

    .line 40
    .line 41
    :pswitch_2
    invoke-direct {p0}, Lckm;->p()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_6

    .line 48
    .line 49
    :pswitch_3
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-nez p1, :cond_0

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    invoke-interface {p1, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    instance-of v1, v0, Lckq;

    .line 61
    .line 62
    if-eqz v1, :cond_1

    .line 63
    .line 64
    move-object v1, v0

    .line 65
    check-cast v1, Lckq;

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    new-instance v1, Lcko;

    .line 69
    .line 70
    invoke-direct {v1, p1}, Lcko;-><init>(Landroid/os/IBinder;)V

    .line 71
    .line 72
    .line 73
    :goto_0
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v1}, Lckm;->j(Lckq;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 80
    .line 81
    .line 82
    goto/16 :goto_6

    .line 83
    .line 84
    :pswitch_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-nez p1, :cond_2

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_2
    invoke-interface {p1, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    instance-of v1, v0, Lckq;

    .line 96
    .line 97
    if-eqz v1, :cond_3

    .line 98
    .line 99
    move-object v1, v0

    .line 100
    check-cast v1, Lckq;

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_3
    new-instance v1, Lcko;

    .line 104
    .line 105
    invoke-direct {v1, p1}, Lcko;-><init>(Landroid/os/IBinder;)V

    .line 106
    .line 107
    .line 108
    :goto_1
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, v1}, Lckm;->g(Lckq;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 115
    .line 116
    .line 117
    goto/16 :goto_6

    .line 118
    .line 119
    :pswitch_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    if-nez v0, :cond_4

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_4
    const-string v1, "com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadSizeResult"

    .line 131
    .line 132
    invoke-interface {v0, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    instance-of v2, v1, Lckr;

    .line 137
    .line 138
    if-eqz v2, :cond_5

    .line 139
    .line 140
    check-cast v1, Lckr;

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_5
    new-instance v1, Lckr;

    .line 144
    .line 145
    invoke-direct {v1, v0}, Lckr;-><init>(Landroid/os/IBinder;)V

    .line 146
    .line 147
    .line 148
    :goto_2
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 149
    .line 150
    .line 151
    invoke-static {p1}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 156
    .line 157
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->g:Lj$/util/Optional;

    .line 158
    .line 159
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    invoke-interface {p0, p1}, Lclv;->b(Ljava/util/Locale;)Lman;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    new-instance p1, Lckb;

    .line 168
    .line 169
    invoke-direct {p1, v1}, Lckb;-><init>(Lckr;)V

    .line 170
    .line 171
    .line 172
    sget-object p2, Llzj;->a:Llzj;

    .line 173
    .line 174
    invoke-static {p0, p1, p2}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 178
    .line 179
    .line 180
    goto/16 :goto_6

    .line 181
    .line 182
    :pswitch_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    if-nez v0, :cond_6

    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_6
    const-string v1, "com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsLanguageResourcesDeletionErrorListener"

    .line 194
    .line 195
    invoke-interface {v0, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    instance-of v2, v1, Lcku;

    .line 200
    .line 201
    if-eqz v2, :cond_7

    .line 202
    .line 203
    check-cast v1, Lcku;

    .line 204
    .line 205
    goto :goto_3

    .line 206
    :cond_7
    new-instance v1, Lcks;

    .line 207
    .line 208
    invoke-direct {v1, v0}, Lcks;-><init>(Landroid/os/IBinder;)V

    .line 209
    .line 210
    .line 211
    :goto_3
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p0, p1, v1}, Lckm;->l(Ljava/lang/String;Lcku;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 218
    .line 219
    .line 220
    goto/16 :goto_6

    .line 221
    .line 222
    :pswitch_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    if-nez v2, :cond_8

    .line 235
    .line 236
    move-object v3, v1

    .line 237
    goto :goto_4

    .line 238
    :cond_8
    const-string v3, "com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadProgressListener"

    .line 239
    .line 240
    invoke-interface {v2, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 241
    .line 242
    .line 243
    move-result-object v3

    .line 244
    instance-of v4, v3, Lckk;

    .line 245
    .line 246
    if-eqz v4, :cond_9

    .line 247
    .line 248
    check-cast v3, Lckk;

    .line 249
    .line 250
    goto :goto_4

    .line 251
    :cond_9
    new-instance v3, Lcki;

    .line 252
    .line 253
    invoke-direct {v3, v2}, Lcki;-><init>(Landroid/os/IBinder;)V

    .line 254
    .line 255
    .line 256
    :goto_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    if-nez v2, :cond_a

    .line 261
    .line 262
    goto :goto_5

    .line 263
    :cond_a
    const-string v1, "com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadFinishedListener"

    .line 264
    .line 265
    invoke-interface {v2, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    instance-of v4, v1, Lckh;

    .line 270
    .line 271
    if-eqz v4, :cond_b

    .line 272
    .line 273
    check-cast v1, Lckh;

    .line 274
    .line 275
    goto :goto_5

    .line 276
    :cond_b
    new-instance v1, Lckf;

    .line 277
    .line 278
    invoke-direct {v1, v2}, Lckf;-><init>(Landroid/os/IBinder;)V

    .line 279
    .line 280
    .line 281
    :goto_5
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {p0, p1, v0, v3, v1}, Lckm;->m(Ljava/lang/String;Ljava/lang/String;Lckk;Lckh;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 288
    .line 289
    .line 290
    goto/16 :goto_6

    .line 291
    .line 292
    :pswitch_8
    invoke-direct {p0}, Lckm;->d()V

    .line 293
    .line 294
    .line 295
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 296
    .line 297
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->g:Lj$/util/Optional;

    .line 298
    .line 299
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object p0

    .line 303
    invoke-interface {p0}, Lclv;->j()V

    .line 304
    .line 305
    .line 306
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 307
    .line 308
    .line 309
    goto :goto_6

    .line 310
    :pswitch_9
    invoke-direct {p0}, Lckm;->d()V

    .line 311
    .line 312
    .line 313
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 314
    .line 315
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->g:Lj$/util/Optional;

    .line 316
    .line 317
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object p0

    .line 321
    invoke-interface {p0}, Lclv;->i()V

    .line 322
    .line 323
    .line 324
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 325
    .line 326
    .line 327
    goto :goto_6

    .line 328
    :pswitch_a
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object p1

    .line 332
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 333
    .line 334
    .line 335
    invoke-direct {p0}, Lckm;->d()V

    .line 336
    .line 337
    .line 338
    iget-object p0, p0, Lckm;->a:Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 339
    .line 340
    invoke-static {p1}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 341
    .line 342
    .line 343
    move-result-object p1

    .line 344
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->g:Lj$/util/Optional;

    .line 345
    .line 346
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object p0

    .line 350
    invoke-interface {p0, p1}, Lclv;->d(Ljava/util/Locale;)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 354
    .line 355
    .line 356
    goto :goto_6

    .line 357
    :pswitch_b
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object p1

    .line 361
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {p0, p1}, Lckm;->k(Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 368
    .line 369
    .line 370
    goto :goto_6

    .line 371
    :pswitch_c
    invoke-virtual {p0}, Lckm;->f()Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object p0

    .line 375
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 376
    .line 377
    .line 378
    invoke-virtual {p3, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    goto :goto_6

    .line 382
    :pswitch_d
    invoke-virtual {p0}, Lckm;->e()Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object p0

    .line 386
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 387
    .line 388
    .line 389
    invoke-virtual {p3, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    goto :goto_6

    .line 393
    :pswitch_e
    invoke-virtual {p0}, Lckm;->h()V

    .line 394
    .line 395
    .line 396
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 397
    .line 398
    .line 399
    goto :goto_6

    .line 400
    :pswitch_f
    invoke-virtual {p0}, Lckm;->n()Z

    .line 401
    .line 402
    .line 403
    move-result p0

    .line 404
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 405
    .line 406
    .line 407
    sget-object p1, Lbjq;->a:Ljava/lang/ClassLoader;

    .line 408
    .line 409
    invoke-virtual {p3, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 410
    .line 411
    .line 412
    :goto_6
    const/4 p0, 0x1

    .line 413
    return p0

    .line 414
    nop

    .line 415
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
.end method
