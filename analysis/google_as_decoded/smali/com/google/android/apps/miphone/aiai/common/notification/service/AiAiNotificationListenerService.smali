.class public Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;
.super Leix;
.source "PG"


# static fields
.field public static final a:Llph;


# instance fields
.field public b:Lnco;

.field public c:Ljava/util/concurrent/Executor;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflq;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;->a:Llph;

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
    .locals 0

    .line 1
    invoke-direct {p0}, Leix;-><init>()V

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
.end method

.method private static final d(Landroid/service/notification/StatusBarNotification;)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/service/notification/StatusBarNotification;->getNotification()Landroid/app/Notification;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/service/notification/StatusBarNotification;->getPackageName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "onBind"

    .line 8
    .line 9
    const/16 v2, 0x47

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService"

    .line 12
    .line 13
    const-string v4, "AiAiNotificationListenerService.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "Notification listener bound."

    .line 22
    .line 23
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-super {p0, p1}, Leix;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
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
    invoke-super {p0}, Leix;->onCreate()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;->a:Llph;

    .line 5
    .line 6
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "onCreate"

    .line 11
    .line 12
    const/16 v2, 0x31

    .line 13
    .line 14
    const-string v3, "com/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService"

    .line 15
    .line 16
    const-string v4, "AiAiNotificationListenerService.java"

    .line 17
    .line 18
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Llpe;

    .line 23
    .line 24
    const-string v1, "Notification listener service created."

    .line 25
    .line 26
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;->c:Ljava/util/concurrent/Executor;

    .line 30
    .line 31
    new-instance v1, Leiw;

    .line 32
    .line 33
    invoke-direct {v1, p0}, Leiw;-><init>(Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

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
.end method

.method public final onDestroy()V
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x4d

    .line 8
    .line 9
    const-string v2, "com/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService"

    .line 10
    .line 11
    const-string v3, "onDestroy"

    .line 12
    .line 13
    const-string v4, "AiAiNotificationListenerService.java"

    .line 14
    .line 15
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "Destroyed. If this happens, onCreate should be called after,as this service should always be running."

    .line 22
    .line 23
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;->b:Lnco;

    .line 27
    .line 28
    invoke-interface {v0}, Lnco;->a()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/util/Set;

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_0

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Leis;

    .line 49
    .line 50
    invoke-interface {v1}, Leis;->b()V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    invoke-super {p0}, Leix;->onDestroy()V

    .line 55
    .line 56
    .line 57
    sget-object p0, Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;->a:Llph;

    .line 58
    .line 59
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    const/16 v0, 0x54

    .line 64
    .line 65
    invoke-interface {p0, v2, v3, v0, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    check-cast p0, Llpe;

    .line 70
    .line 71
    const-string v0, "Notification listener service destroyed."

    .line 72
    .line 73
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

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

.method public final onNotificationPosted(Landroid/service/notification/StatusBarNotification;Landroid/service/notification/NotificationListenerService$RankingMap;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;->d(Landroid/service/notification/StatusBarNotification;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;->c:Ljava/util/concurrent/Executor;

    .line 9
    .line 10
    new-instance v1, Leiv;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1, p2}, Leiv;-><init>(Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;Landroid/service/notification/StatusBarNotification;Landroid/service/notification/NotificationListenerService$RankingMap;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void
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
.end method

.method public final onNotificationRemoved(Landroid/service/notification/StatusBarNotification;Landroid/service/notification/NotificationListenerService$RankingMap;I)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;->d(Landroid/service/notification/StatusBarNotification;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;->c:Ljava/util/concurrent/Executor;

    .line 9
    .line 10
    new-instance v1, Leiu;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1, p3, p2}, Leiu;-><init>(Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;Landroid/service/notification/StatusBarNotification;ILandroid/service/notification/NotificationListenerService$RankingMap;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void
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

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "onStartCommand"

    .line 8
    .line 9
    const/16 v2, 0x40

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService"

    .line 12
    .line 13
    const-string v4, "AiAiNotificationListenerService.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "Notification listener started."

    .line 22
    .line 23
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-super {p0, p1, p2, p3}, Leix;->onStartCommand(Landroid/content/Intent;II)I

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0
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
