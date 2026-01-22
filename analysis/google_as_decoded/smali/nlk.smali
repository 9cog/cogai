.class public final synthetic Lnlk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lnlp;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lnlp;I)V
    .locals 0

    .line 1
    iput p2, p0, Lnlk;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lnlk;->a:Lnlp;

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


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lnlk;->b:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lnlk;->a:Lnlp;

    .line 9
    .line 10
    check-cast p0, Lnln;

    .line 11
    .line 12
    invoke-virtual {p0}, Lnln;->l()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Lnlk;->a:Lnlp;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    const/4 p0, 0x4

    .line 20
    :try_start_0
    invoke-virtual {v0, p0}, Lnlp;->A(I)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    iget-object p0, v0, Lnlp;->l:Lnkf;

    .line 27
    .line 28
    invoke-virtual {v0, p0, v1}, Lnlp;->u(Lnkf;Z)V

    .line 29
    .line 30
    .line 31
    :cond_1
    monitor-exit v0

    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw p0

    .line 36
    :cond_2
    iget-object p0, p0, Lnlk;->a:Lnlp;

    .line 37
    .line 38
    monitor-enter p0

    .line 39
    :try_start_1
    invoke-virtual {p0, v1}, Lnlp;->A(I)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    const/4 v0, 0x2

    .line 46
    invoke-virtual {p0, v0}, Lnlp;->z(I)V

    .line 47
    .line 48
    .line 49
    move-object v1, p0

    .line 50
    check-cast v1, Lnln;

    .line 51
    .line 52
    iget-object v1, v1, Lnln;->b:Lnlc;

    .line 53
    .line 54
    invoke-interface {v1}, Lnlc;->a()V

    .line 55
    .line 56
    .line 57
    iget-object v1, p0, Lnlp;->i:Ljava/util/concurrent/ScheduledExecutorService;

    .line 58
    .line 59
    new-instance v2, Lnlk;

    .line 60
    .line 61
    invoke-direct {v2, p0, v0}, Lnlk;-><init>(Lnlp;I)V

    .line 62
    .line 63
    .line 64
    move-object v0, p0

    .line 65
    check-cast v0, Lnln;

    .line 66
    .line 67
    iget-wide v3, v0, Lnln;->c:J

    .line 68
    .line 69
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 70
    .line 71
    invoke-interface {v1, v2, v3, v4, v0}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    move-object v1, p0

    .line 76
    check-cast v1, Lnln;

    .line 77
    .line 78
    iput-object v0, v1, Lnln;->d:Ljava/util/concurrent/ScheduledFuture;

    .line 79
    .line 80
    :cond_3
    monitor-exit p0

    .line 81
    return-void

    .line 82
    :catchall_1
    move-exception v0

    .line 83
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 84
    throw v0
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
