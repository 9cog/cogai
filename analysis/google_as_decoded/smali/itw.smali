.class public abstract Litw;
.super Landroid/app/Service;
.source "PG"


# static fields
.field private static final ka:J


# instance fields
.field private b:Landroid/os/PowerManager$WakeLock;

.field private c:Z

.field private final d:Landroid/content/BroadcastReceiver;

.field public e:Z

.field private final f:Landroid/os/Handler;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    const-wide/16 v1, 0x3

    .line 4
    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    sput-wide v0, Litw;->ka:J

    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Litw;->c:Z

    .line 6
    .line 7
    new-instance v0, Litu;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Litu;-><init>(Litw;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Litw;->d:Landroid/content/BroadcastReceiver;

    .line 13
    .line 14
    new-instance v0, Landroid/os/Handler;

    .line 15
    .line 16
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    new-instance v2, Litv;

    .line 21
    .line 22
    invoke-direct {v2, p0}, Litv;-><init>(Litw;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {v0, v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Litw;->f:Landroid/os/Handler;

    .line 29
    .line 30
    return-void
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
.method protected abstract a()Landroid/app/Notification;
.end method

.method protected final h()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Litw;->stopSelf()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Litw;->b:Landroid/os/PowerManager$WakeLock;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p0}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catch_0
    move-exception v6

    .line 13
    sget-object p0, Lilj;->a:Llph;

    .line 14
    .line 15
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v3, "finishJob"

    .line 20
    .line 21
    const/16 v4, 0xcd

    .line 22
    .line 23
    const-string v1, "Error releasing wakelock"

    .line 24
    .line 25
    const-string v2, "com/google/android/libraries/micore/superpacks/scheduling/AbstractForegroundTaskService"

    .line 26
    .line 27
    const-string v5, "AbstractForegroundTaskService.java"

    .line 28
    .line 29
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    :cond_0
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
.end method

.method protected abstract i()V
.end method

.method public final j()V
    .locals 9

    .line 1
    sget-wide v0, Litw;->ka:J

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    add-long/2addr v2, v0

    .line 8
    sget-object v4, Lilj;->a:Llph;

    .line 9
    .line 10
    invoke-virtual {v4}, Llpf;->l()Lloq;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    const-string v5, "resetTimeout"

    .line 15
    .line 16
    const/16 v6, 0x12d

    .line 17
    .line 18
    const-string v7, "com/google/android/libraries/micore/superpacks/scheduling/AbstractForegroundTaskService"

    .line 19
    .line 20
    const-string v8, "AbstractForegroundTaskService.java"

    .line 21
    .line 22
    invoke-interface {v4, v7, v5, v6, v8}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    check-cast v4, Llpe;

    .line 27
    .line 28
    new-instance v5, Ljava/util/Date;

    .line 29
    .line 30
    invoke-direct {v5, v2, v3}, Ljava/util/Date;-><init>(J)V

    .line 31
    .line 32
    .line 33
    const-wide/16 v2, 0x3e8

    .line 34
    .line 35
    div-long v2, v0, v2

    .line 36
    .line 37
    const-string v6, "Resetting foreground job timeout, deadline: %s (%ds from now)"

    .line 38
    .line 39
    invoke-interface {v4, v6, v5, v2, v3}, Llpe;->F(Ljava/lang/String;Ljava/lang/Object;J)V

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, Litw;->f:Landroid/os/Handler;

    .line 43
    .line 44
    const/4 v3, 0x1

    .line 45
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 46
    .line 47
    .line 48
    iget-object v2, p0, Litw;->f:Landroid/os/Handler;

    .line 49
    .line 50
    invoke-virtual {v2, v3}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v2, v3, v0, v1}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 55
    .line 56
    .line 57
    iget-object p0, p0, Litw;->b:Landroid/os/PowerManager$WakeLock;

    .line 58
    .line 59
    if-eqz p0, :cond_0

    .line 60
    .line 61
    :try_start_0
    invoke-virtual {p0, v0, v1}, Landroid/os/PowerManager$WakeLock;->acquire(J)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :catch_0
    move-exception v8

    .line 66
    sget-object p0, Lilj;->a:Llph;

    .line 67
    .line 68
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const-string v5, "resetTimeout"

    .line 73
    .line 74
    const/16 v6, 0x139

    .line 75
    .line 76
    const-string v3, "Failed to acquire foreground service wakelock"

    .line 77
    .line 78
    const-string v4, "com/google/android/libraries/micore/superpacks/scheduling/AbstractForegroundTaskService"

    .line 79
    .line 80
    const-string v7, "AbstractForegroundTaskService.java"

    .line 81
    .line 82
    invoke-static/range {v2 .. v8}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    :cond_0
    return-void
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

.method public final k(I)V
    .locals 5

    .line 1
    sget-object v0, Lilj;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "stop"

    .line 8
    .line 9
    const/16 v2, 0x11f

    .line 10
    .line 11
    const-string v3, "com/google/android/libraries/micore/superpacks/scheduling/AbstractForegroundTaskService"

    .line 12
    .line 13
    const-string v4, "AbstractForegroundTaskService.java"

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
    const/4 v1, 0x1

    .line 22
    if-eq p1, v1, :cond_0

    .line 23
    .line 24
    const-string p1, "timeout"

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const-string p1, "cancellation"

    .line 28
    .line 29
    :goto_0
    const-string v1, "Stopping foreground job, reason: %s"

    .line 30
    .line 31
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-boolean p1, p0, Litw;->e:Z

    .line 35
    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Litw;->l()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Litw;->h()V

    .line 42
    .line 43
    .line 44
    :cond_1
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

.method protected abstract l()V
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public onCreate()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/IntentFilter;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "com.google.android.libraries.micore.superpacks.scheduling.fg_cancel"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "com.google.android.libraries.micore.superpacks.scheduling.fg_reset_timeout"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Ladg;->a(Landroid/content/Context;)Ladg;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, Litw;->d:Landroid/content/BroadcastReceiver;

    .line 24
    .line 25
    invoke-virtual {v1, v2, v0}, Ladg;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 26
    .line 27
    .line 28
    const-string v0, "android.permission.WAKE_LOCK"

    .line 29
    .line 30
    invoke-static {p0, v0}, Ltx;->b(Landroid/content/Context;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const-string v1, "power"

    .line 35
    .line 36
    invoke-virtual {p0, v1}, Litw;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Landroid/os/PowerManager;

    .line 41
    .line 42
    if-eqz v1, :cond_0

    .line 43
    .line 44
    if-nez v0, :cond_0

    .line 45
    .line 46
    const/4 v0, 0x1

    .line 47
    const-string v2, "superpacks:foreground_service"

    .line 48
    .line 49
    invoke-virtual {v1, v0, v2}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, Litw;->b:Landroid/os/PowerManager$WakeLock;

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-virtual {v0, v1}, Landroid/os/PowerManager$WakeLock;->setReferenceCounted(Z)V

    .line 57
    .line 58
    .line 59
    :cond_0
    invoke-virtual {p0}, Litw;->getApplicationContext()Landroid/content/Context;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-static {v0, v1}, Liuo;->e(Landroid/content/Context;Ljava/lang/Class;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    iput-boolean v0, p0, Litw;->c:Z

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
.end method

.method public final onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Ladg;->a(Landroid/content/Context;)Ladg;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Litw;->d:Landroid/content/BroadcastReceiver;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ladg;->e(Landroid/content/BroadcastReceiver;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Litw;->f:Landroid/os/Handler;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, Litw;->e:Z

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

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 2

    .line 1
    sget-object p1, Lilj;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string p2, "start"

    .line 8
    .line 9
    const/16 p3, 0x107

    .line 10
    .line 11
    const-string v0, "com/google/android/libraries/micore/superpacks/scheduling/AbstractForegroundTaskService"

    .line 12
    .line 13
    const-string v1, "AbstractForegroundTaskService.java"

    .line 14
    .line 15
    invoke-interface {p1, v0, p2, p3, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Llpe;

    .line 20
    .line 21
    iget-boolean p2, p0, Litw;->e:Z

    .line 22
    .line 23
    iget-boolean p3, p0, Litw;->c:Z

    .line 24
    .line 25
    const-string v0, "Starting foreground job, isStarted: %b (require notification: %b)"

    .line 26
    .line 27
    invoke-interface {p1, v0, p2, p3}, Llpe;->J(Ljava/lang/String;ZZ)V

    .line 28
    .line 29
    .line 30
    iget-boolean p1, p0, Litw;->e:Z

    .line 31
    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p1, 0x1

    .line 36
    iput-boolean p1, p0, Litw;->e:Z

    .line 37
    .line 38
    iget-boolean p1, p0, Litw;->c:Z

    .line 39
    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    sget p1, Lus;->a:I

    .line 43
    .line 44
    invoke-virtual {p0}, Litw;->a()Landroid/app/Notification;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    const/16 p2, 0x800

    .line 52
    .line 53
    const p3, 0x83080

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, p3, p1, p2}, Litw;->startForeground(ILandroid/app/Notification;I)V

    .line 57
    .line 58
    .line 59
    :cond_1
    invoke-virtual {p0}, Litw;->j()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Litw;->i()V

    .line 63
    .line 64
    .line 65
    :goto_0
    const/4 p0, 0x2

    .line 66
    return p0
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

.method public final onTimeout(I)V
    .locals 1

    .line 1
    invoke-static {p0}, Ladg;->a(Landroid/content/Context;)Ladg;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance p1, Landroid/content/Intent;

    .line 6
    .line 7
    const-string v0, "com.google.android.libraries.micore.superpacks.scheduling.fg_cancel"

    .line 8
    .line 9
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, Ladg;->f(Landroid/content/Intent;)Z

    .line 13
    .line 14
    .line 15
    return-void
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
