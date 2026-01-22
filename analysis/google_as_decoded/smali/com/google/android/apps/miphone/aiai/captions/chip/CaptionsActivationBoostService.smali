.class public Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;
.super Lcgp;
.source "PG"

# interfaces
.implements Lcos;


# static fields
.field public static final synthetic g:I

.field private static final h:Llph;


# instance fields
.field public a:Ljava/lang/String;

.field public b:Lcot;

.field public c:Ldle;

.field public d:Lmar;

.field public e:Lcnt;

.field public f:Lj$/util/Optional;

.field private i:Lcgs;

.field private j:Landroid/view/accessibility/AccessibilityManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->h:Llph;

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
    .locals 1

    .line 1
    invoke-direct {p0}, Lcgp;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->f:Lj$/util/Optional;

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


# virtual methods
.method public final a(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->b:Lcot;

    .line 4
    .line 5
    invoke-interface {p1}, Lcot;->e()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->stopSelf()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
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

.method public final d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->i:Lcgs;

    .line 2
    .line 3
    iget-object v0, v0, Lcgs;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->i:Lcgs;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcgs;->a()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->stopSelf()V

    .line 18
    .line 19
    .line 20
    return-void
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

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 3

    .line 1
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->h:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Llpe;

    .line 8
    .line 9
    const/16 p1, 0x7c

    .line 10
    .line 11
    const-string v0, "com/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService"

    .line 12
    .line 13
    const-string v1, "onBind"

    .line 14
    .line 15
    const-string v2, "CaptionsActivationBoostService.java"

    .line 16
    .line 17
    invoke-interface {p0, v0, v1, p1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llpe;

    .line 22
    .line 23
    invoke-interface {p0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x0

    .line 27
    return-object p0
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
.end method

.method public final onCreate()V
    .locals 5

    .line 1
    invoke-super {p0}, Lcgp;->onCreate()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->h:Llph;

    .line 5
    .line 6
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Llpe;

    .line 11
    .line 12
    const/16 v1, 0x74

    .line 13
    .line 14
    const-string v2, "com/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService"

    .line 15
    .line 16
    const-string v3, "onCreate"

    .line 17
    .line 18
    const-string v4, "CaptionsActivationBoostService.java"

    .line 19
    .line 20
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Llpe;

    .line 25
    .line 26
    invoke-interface {v0, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-class v0, Landroid/view/accessibility/AccessibilityManager;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroid/view/accessibility/AccessibilityManager;

    .line 36
    .line 37
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->j:Landroid/view/accessibility/AccessibilityManager;

    .line 38
    .line 39
    new-instance v0, Lcgs;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->c:Ldle;

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-virtual {v1, v2}, Ldle;->b(I)Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-direct {v0, v1}, Lcgs;-><init>(Landroid/content/Context;)V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->i:Lcgs;

    .line 52
    .line 53
    return-void
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final onDestroy()V
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->h:Llph;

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
    const-string v1, "onDestroy"

    .line 10
    .line 11
    const/16 v2, 0x95

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService"

    .line 14
    .line 15
    const-string v4, "CaptionsActivationBoostService.java"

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
    const-string v1, "onDestroy()"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->b:Lcot;

    .line 29
    .line 30
    invoke-interface {v0, p0}, Lcot;->c(Lcos;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->i:Lcgs;

    .line 34
    .line 35
    new-instance v1, Lcgn;

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    invoke-direct {v1, p0, v2}, Lcgn;-><init>(Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;I)V

    .line 39
    .line 40
    .line 41
    iget-object v0, v0, Lcgs;->c:Ljava/util/Set;

    .line 42
    .line 43
    invoke-interface {v0, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->i:Lcgs;

    .line 47
    .line 48
    new-instance v1, Lcgn;

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    invoke-direct {v1, p0, v2}, Lcgn;-><init>(Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;I)V

    .line 52
    .line 53
    .line 54
    iget-object v0, v0, Lcgs;->b:Ljava/util/Set;

    .line 55
    .line 56
    invoke-interface {v0, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->d()V

    .line 60
    .line 61
    .line 62
    invoke-super {p0}, Lcgp;->onDestroy()V

    .line 63
    .line 64
    .line 65
    return-void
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
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 7

    .line 1
    sget-object p2, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->h:Llph;

    .line 2
    .line 3
    invoke-virtual {p2}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    check-cast p3, Llpe;

    .line 8
    .line 9
    const/16 v0, 0x82

    .line 10
    .line 11
    const-string v1, "com/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService"

    .line 12
    .line 13
    const-string v2, "onStartCommand"

    .line 14
    .line 15
    const-string v3, "CaptionsActivationBoostService.java"

    .line 16
    .line 17
    invoke-interface {p3, v1, v2, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    check-cast p3, Llpe;

    .line 22
    .line 23
    invoke-interface {p3, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    invoke-static {p3}, Lhgz;->at(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p3}, Ljava/lang/String;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const v4, 0x35cb7775

    .line 38
    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    const/4 v6, 0x1

    .line 42
    if-eq v0, v4, :cond_1

    .line 43
    .line 44
    const v4, 0x711cc810

    .line 45
    .line 46
    .line 47
    if-eq v0, v4, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const-string v0, "com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService#ACTION_HIDE_PROMO_CHIP"

    .line 51
    .line 52
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    move v0, v6

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    const-string v0, "com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService#ACTION_SHOW_PROMO_CHIP"

    .line 61
    .line 62
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_2

    .line 67
    .line 68
    move v0, v5

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    :goto_0
    const/4 v0, -0x1

    .line 71
    :goto_1
    const/4 v4, 0x2

    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    if-eq v0, v6, :cond_3

    .line 75
    .line 76
    invoke-virtual {p2}, Llpf;->l()Lloq;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    const/16 p1, 0x8d

    .line 81
    .line 82
    invoke-interface {p0, v1, v2, p1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    check-cast p0, Llpe;

    .line 87
    .line 88
    const-string p1, "unexpected action: %s"

    .line 89
    .line 90
    invoke-interface {p0, p1, p3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    goto/16 :goto_2

    .line 94
    .line 95
    :cond_3
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->d()V

    .line 96
    .line 97
    .line 98
    goto/16 :goto_2

    .line 99
    .line 100
    :cond_4
    const-string p2, "android.intent.extra.PACKAGE_NAME"

    .line 101
    .line 102
    invoke-virtual {p1, p2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    iput-object p2, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->a:Ljava/lang/String;

    .line 107
    .line 108
    const-string p2, "extra_locale"

    .line 109
    .line 110
    const-class p3, Ljava/util/Locale;

    .line 111
    .line 112
    invoke-virtual {p1, p2, p3}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    check-cast p1, Ljava/util/Locale;

    .line 117
    .line 118
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    sget p2, Lus;->a:I

    .line 122
    .line 123
    const-class p2, Landroid/app/NotificationManager;

    .line 124
    .line 125
    invoke-virtual {p0, p2}, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    check-cast p2, Landroid/app/NotificationManager;

    .line 130
    .line 131
    new-instance p3, Landroid/app/NotificationChannel;

    .line 132
    .line 133
    const v0, 0x7f1300a1

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->getString(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    const-string v2, "CaptionsActivationBoostService"

    .line 141
    .line 142
    invoke-direct {p3, v2, v1, v4}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p2, p3}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 146
    .line 147
    .line 148
    new-instance p2, Landroid/content/Intent;

    .line 149
    .line 150
    const-string p3, "com.android.settings.action.live_caption_from_notification"

    .line 151
    .line 152
    invoke-direct {p2, p3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    const-string p3, "com.google.android.as"

    .line 156
    .line 157
    invoke-virtual {p2, p3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 158
    .line 159
    .line 160
    move-result-object p2

    .line 161
    const p3, 0x10008000

    .line 162
    .line 163
    .line 164
    invoke-virtual {p2, p3}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 165
    .line 166
    .line 167
    const/high16 p3, 0x4000000

    .line 168
    .line 169
    const/16 v1, 0x209d

    .line 170
    .line 171
    invoke-static {p0, v1, p2, p3}, Ljkf;->a(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 172
    .line 173
    .line 174
    move-result-object p2

    .line 175
    invoke-virtual {p1, p1}, Ljava/util/Locale;->getDisplayLanguage(Ljava/util/Locale;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p3

    .line 179
    filled-new-array {p3}, [Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p3

    .line 183
    const v1, 0x7f130332

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0, v1, p3}, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object p3

    .line 190
    new-instance v3, Landroid/app/Notification$Builder;

    .line 191
    .line 192
    invoke-direct {v3, p0, v2}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->getString(I)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {v3, v0}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-virtual {v0, p3}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    const v2, 0x7f08012e

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0, v2}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    new-instance v2, Landroid/app/Notification$BigTextStyle;

    .line 215
    .line 216
    invoke-direct {v2}, Landroid/app/Notification$BigTextStyle;-><init>()V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v2, p3}, Landroid/app/Notification$BigTextStyle;->bigText(Ljava/lang/CharSequence;)Landroid/app/Notification$BigTextStyle;

    .line 220
    .line 221
    .line 222
    move-result-object p3

    .line 223
    invoke-virtual {v0, p3}, Landroid/app/Notification$Builder;->setStyle(Landroid/app/Notification$Style;)Landroid/app/Notification$Builder;

    .line 224
    .line 225
    .line 226
    move-result-object p3

    .line 227
    invoke-virtual {p3, p2}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 228
    .line 229
    .line 230
    move-result-object p3

    .line 231
    new-instance v0, Landroid/app/Notification$Action$Builder;

    .line 232
    .line 233
    const v2, 0x7f080106

    .line 234
    .line 235
    .line 236
    invoke-static {p0, v2}, Landroid/graphics/drawable/Icon;->createWithResource(Landroid/content/Context;I)Landroid/graphics/drawable/Icon;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    const v3, 0x7f130331

    .line 241
    .line 242
    .line 243
    invoke-virtual {p0, v3}, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->getString(I)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    invoke-direct {v0, v2, v3, p2}, Landroid/app/Notification$Action$Builder;-><init>(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v0}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    .line 251
    .line 252
    .line 253
    move-result-object p2

    .line 254
    invoke-virtual {p3, p2}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 255
    .line 256
    .line 257
    move-result-object p2

    .line 258
    invoke-virtual {p2}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 259
    .line 260
    .line 261
    move-result-object p2

    .line 262
    const/16 p3, 0x800

    .line 263
    .line 264
    const/16 v0, 0x293

    .line 265
    .line 266
    invoke-virtual {p0, v0, p2, p3}, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->startForeground(ILandroid/app/Notification;I)V

    .line 267
    .line 268
    .line 269
    iget-object p2, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->b:Lcot;

    .line 270
    .line 271
    invoke-interface {p2, p0}, Lcot;->a(Lcos;)V

    .line 272
    .line 273
    .line 274
    iget-object p2, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->i:Lcgs;

    .line 275
    .line 276
    new-instance p3, Lcgn;

    .line 277
    .line 278
    invoke-direct {p3, p0, v6}, Lcgn;-><init>(Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;I)V

    .line 279
    .line 280
    .line 281
    iget-object p2, p2, Lcgs;->c:Ljava/util/Set;

    .line 282
    .line 283
    invoke-interface {p2, p3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    iget-object p2, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->i:Lcgs;

    .line 287
    .line 288
    new-instance p3, Lcgn;

    .line 289
    .line 290
    invoke-direct {p3, p0, v5}, Lcgn;-><init>(Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;I)V

    .line 291
    .line 292
    .line 293
    iget-object p2, p2, Lcgs;->b:Ljava/util/Set;

    .line 294
    .line 295
    invoke-interface {p2, p3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    iget-object p2, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->i:Lcgs;

    .line 299
    .line 300
    invoke-virtual {p1, p1}, Ljava/util/Locale;->getDisplayLanguage(Ljava/util/Locale;)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object p1

    .line 304
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    invoke-virtual {p0, v1, p1}, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    iput-object p1, p2, Lcgs;->e:Ljava/lang/CharSequence;

    .line 313
    .line 314
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->i:Lcgs;

    .line 315
    .line 316
    invoke-virtual {p1}, Lcgs;->b()V

    .line 317
    .line 318
    .line 319
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->f:Lj$/util/Optional;

    .line 320
    .line 321
    new-instance p2, Lcgo;

    .line 322
    .line 323
    invoke-direct {p2, v6}, Lcgo;-><init>(I)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {p1, p2}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 327
    .line 328
    .line 329
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->j:Landroid/view/accessibility/AccessibilityManager;

    .line 330
    .line 331
    sget-object p2, Lchw;->a:Lj$/time/Duration;

    .line 332
    .line 333
    invoke-virtual {p2}, Lj$/time/Duration;->toMillis()J

    .line 334
    .line 335
    .line 336
    move-result-wide p2

    .line 337
    long-to-int p2, p2

    .line 338
    const/4 p3, 0x7

    .line 339
    invoke-virtual {p1, p2, p3}, Landroid/view/accessibility/AccessibilityManager;->getRecommendedTimeoutMillis(II)I

    .line 340
    .line 341
    .line 342
    move-result p1

    .line 343
    int-to-long p1, p1

    .line 344
    new-instance p3, Lcgm;

    .line 345
    .line 346
    invoke-direct {p3, p0}, Lcgm;-><init>(Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;)V

    .line 347
    .line 348
    .line 349
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 350
    .line 351
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->d:Lmar;

    .line 352
    .line 353
    invoke-static {p3, p1, p2, v0, v1}, Lmgb;->K(Llzb;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lman;

    .line 354
    .line 355
    .line 356
    move-result-object p1

    .line 357
    invoke-static {p1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 358
    .line 359
    .line 360
    move-result-object p1

    .line 361
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->f:Lj$/util/Optional;

    .line 362
    .line 363
    :goto_2
    return v4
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

.method public final onTimeout(I)V
    .locals 4

    .line 1
    sget-object p1, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->h:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Llpe;

    .line 8
    .line 9
    const-string v0, "onTimeout"

    .line 10
    .line 11
    const/16 v1, 0x9f

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService"

    .line 14
    .line 15
    const-string v3, "CaptionsActivationBoostService.java"

    .line 16
    .line 17
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Llpe;

    .line 22
    .line 23
    const-string v0, "onTimeout()"

    .line 24
    .line 25
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->stopSelf()V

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
