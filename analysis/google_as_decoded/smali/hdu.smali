.class public final Lhdu;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Ljava/util/concurrent/Executor;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    invoke-static {}, Ljava/util/concurrent/Executors;->newCachedThreadPool()Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    .line 4
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lhdu;->a:Ljava/util/concurrent/Executor;

    .line 9
    .line 10
    invoke-static {}, Ljava/util/concurrent/Executors;->newCachedThreadPool()Ljava/util/concurrent/ExecutorService;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 14
    .line 15
    .line 16
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 17
    .line 18
    .line 19
    new-instance v0, Lnhh;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {v0, v1, v1}, Lnhh;-><init>([B[B)V

    .line 23
    .line 24
    .line 25
    const-string v2, "pcs-fl-%d"

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Lnhh;->h(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0}, Lnhh;->j(Lnhh;)Ljava/util/concurrent/ThreadFactory;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const/4 v2, 0x1

    .line 35
    invoke-static {v2, v0}, Ljava/util/concurrent/Executors;->newScheduledThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {v0}, Lmgb;->C(Ljava/util/concurrent/ScheduledExecutorService;)Lmar;

    .line 40
    .line 41
    .line 42
    invoke-static {v2}, Ljava/util/concurrent/Executors;->newScheduledThreadPool(I)Ljava/util/concurrent/ScheduledExecutorService;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, Lmgb;->C(Ljava/util/concurrent/ScheduledExecutorService;)Lmar;

    .line 47
    .line 48
    .line 49
    invoke-static {v2}, Ljava/util/concurrent/Executors;->newScheduledThreadPool(I)Ljava/util/concurrent/ScheduledExecutorService;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v0}, Lmgb;->C(Ljava/util/concurrent/ScheduledExecutorService;)Lmar;

    .line 54
    .line 55
    .line 56
    invoke-static {v2}, Ljava/util/concurrent/Executors;->newScheduledThreadPool(I)Ljava/util/concurrent/ScheduledExecutorService;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-static {v0}, Lmgb;->C(Ljava/util/concurrent/ScheduledExecutorService;)Lmar;

    .line 61
    .line 62
    .line 63
    new-instance v0, Lnhh;

    .line 64
    .line 65
    invoke-direct {v0, v1, v1}, Lnhh;-><init>([B[B)V

    .line 66
    .line 67
    .line 68
    const-string v3, "pcs-pd-%d"

    .line 69
    .line 70
    invoke-virtual {v0, v3}, Lnhh;->h(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-static {v0}, Lnhh;->j(Lnhh;)Ljava/util/concurrent/ThreadFactory;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-static {v2, v0}, Ljava/util/concurrent/Executors;->newScheduledThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-static {v0}, Lmgb;->C(Ljava/util/concurrent/ScheduledExecutorService;)Lmar;

    .line 82
    .line 83
    .line 84
    new-instance v0, Lnhh;

    .line 85
    .line 86
    invoke-direct {v0, v1, v1}, Lnhh;-><init>([B[B)V

    .line 87
    .line 88
    .line 89
    const-string v3, "pcs-aic-%d"

    .line 90
    .line 91
    invoke-virtual {v0, v3}, Lnhh;->h(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-static {v0}, Lnhh;->j(Lnhh;)Ljava/util/concurrent/ThreadFactory;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-static {v2, v0}, Ljava/util/concurrent/Executors;->newScheduledThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-static {v0}, Lmgb;->C(Ljava/util/concurrent/ScheduledExecutorService;)Lmar;

    .line 103
    .line 104
    .line 105
    new-instance v0, Lnhh;

    .line 106
    .line 107
    invoke-direct {v0, v1, v1}, Lnhh;-><init>([B[B)V

    .line 108
    .line 109
    .line 110
    const-string v1, "pcs-pcb-%d"

    .line 111
    .line 112
    invoke-virtual {v0, v1}, Lnhh;->h(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-static {v0}, Lnhh;->j(Lnhh;)Ljava/util/concurrent/ThreadFactory;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-static {v2, v0}, Ljava/util/concurrent/Executors;->newScheduledThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-static {v0}, Lmgb;->C(Ljava/util/concurrent/ScheduledExecutorService;)Lmar;

    .line 124
    .line 125
    .line 126
    return-void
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
