.class public final Ljuz;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field private static final b:Llob;


# instance fields
.field public final a:Lmar;

.field private volatile c:J

.field private volatile d:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "com/google/android/libraries/speech/transcription/recognition/service/CallbackThrottler"

    .line 2
    .line 3
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ljuz;->b:Llob;

    .line 8
    .line 9
    return-void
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

.method public constructor <init>(Lmar;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljuz;->a:Lmar;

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
.method public final declared-synchronized a(Ljava/lang/Runnable;)V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    iget-wide v2, p0, Ljuz;->c:J

    .line 7
    .line 8
    sub-long v2, v0, v2

    .line 9
    .line 10
    iget-wide v4, p0, Ljuz;->d:J

    .line 11
    .line 12
    cmp-long v4, v2, v4

    .line 13
    .line 14
    if-ltz v4, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 17
    .line 18
    .line 19
    iput-wide v0, p0, Ljuz;->c:J

    .line 20
    .line 21
    const-wide/16 v0, 0x1388

    .line 22
    .line 23
    cmp-long p1, v2, v0

    .line 24
    .line 25
    if-ltz p1, :cond_0

    .line 26
    .line 27
    const-wide/16 v0, 0x0

    .line 28
    .line 29
    iput-wide v0, p0, Ljuz;->d:J

    .line 30
    .line 31
    :cond_0
    iget-wide v0, p0, Ljuz;->d:J

    .line 32
    .line 33
    const-wide/16 v2, 0x32

    .line 34
    .line 35
    add-long/2addr v0, v2

    .line 36
    add-long/2addr v0, v0

    .line 37
    const-wide/16 v2, 0xbb8

    .line 38
    .line 39
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    iput-wide v0, p0, Ljuz;->d:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    monitor-exit p0

    .line 46
    return-void

    .line 47
    :cond_1
    :try_start_1
    iget-wide v0, p0, Ljuz;->d:J

    .line 48
    .line 49
    sub-long/2addr v0, v2

    .line 50
    sget-object v2, Ljuz;->b:Llob;

    .line 51
    .line 52
    invoke-virtual {v2}, Llns;->c()Lloq;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Llnz;

    .line 57
    .line 58
    const-string v3, "CallbackThrottler.java"

    .line 59
    .line 60
    const-string v4, "com/google/android/libraries/speech/transcription/recognition/service/CallbackThrottler"

    .line 61
    .line 62
    const-string v5, "throttleSynchronized"

    .line 63
    .line 64
    const/16 v6, 0x5c

    .line 65
    .line 66
    invoke-interface {v2, v4, v5, v6, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    check-cast v2, Llnz;

    .line 71
    .line 72
    const-string v3, "scheduling callback in %dms"

    .line 73
    .line 74
    invoke-interface {v2, v3, v0, v1}, Llnz;->u(Ljava/lang/String;J)V

    .line 75
    .line 76
    .line 77
    iget-object v2, p0, Ljuz;->a:Lmar;

    .line 78
    .line 79
    new-instance v3, Ljuy;

    .line 80
    .line 81
    const/4 v4, 0x0

    .line 82
    invoke-direct {v3, p0, p1, v4}, Ljuy;-><init>(Ljuz;Ljava/lang/Runnable;I)V

    .line 83
    .line 84
    .line 85
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 86
    .line 87
    invoke-interface {v2, v3, v0, v1, p1}, Lmar;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lmap;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 88
    .line 89
    .line 90
    monitor-exit p0

    .line 91
    return-void

    .line 92
    :catchall_0
    move-exception p1

    .line 93
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 94
    throw p1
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
