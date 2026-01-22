.class public final Lgmm;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lj$/time/Duration;


# instance fields
.field public final b:Legr;

.field public final c:Lmar;

.field private final d:Lnsa;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x1

    .line 2
    .line 3
    invoke-static {v0, v1}, Lj$/time/Duration;->ofSeconds(J)Lj$/time/Duration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lgmm;->a:Lj$/time/Duration;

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

.method public constructor <init>(Legr;Lmar;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgmm;->b:Legr;

    .line 5
    .line 6
    iput-object p2, p0, Lgmm;->c:Lmar;

    .line 7
    .line 8
    new-instance p1, Lpar;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-direct {p1, v0, v0}, Lpar;-><init>([B[B)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Lnsa;

    .line 15
    .line 16
    invoke-direct {v0, p1, p2}, Lnsa;-><init>(Lpar;Ljava/util/concurrent/Executor;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lgmm;->d:Lnsa;

    .line 20
    .line 21
    return-void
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
.method public final a(Ljava/util/function/Consumer;)V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, Lgmm;->d:Lnsa;

    .line 2
    .line 3
    new-instance v1, Lgml;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lgml;-><init>(Lgmm;Ljava/util/function/Consumer;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "Permit size (%s) cannot be larger than max permits (%s)"

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    invoke-static {p1, p0, p1, p1}, Lhgz;->ah(ZLjava/lang/String;II)V

    .line 12
    .line 13
    .line 14
    const-string p0, "Permit size must be > 0: %s"

    .line 15
    .line 16
    invoke-static {p1, p0, p1}, Lhgz;->ad(ZLjava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    iget-object p0, v0, Lnsa;->b:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v0, v0, Lnsa;->a:Ljava/lang/Object;

    .line 22
    .line 23
    move-object v2, v0

    .line 24
    check-cast v2, Lpar;

    .line 25
    .line 26
    iget-object v2, v2, Lpar;->b:Ljava/lang/Object;

    .line 27
    .line 28
    monitor-enter v2
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    :try_start_1
    move-object v3, v0

    .line 30
    check-cast v3, Lpar;

    .line 31
    .line 32
    iget-object v3, v3, Lpar;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v3, Ljava/util/ArrayDeque;

    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->size()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 41
    if-nez v3, :cond_0

    .line 42
    .line 43
    :try_start_2
    move-object v2, v0

    .line 44
    check-cast v2, Lpar;

    .line 45
    .line 46
    invoke-virtual {v2, p1}, Lpar;->o(I)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_0

    .line 51
    .line 52
    new-instance p1, Lkxl;

    .line 53
    .line 54
    check-cast v0, Lpar;

    .line 55
    .line 56
    invoke-direct {p1, v0}, Lkxl;-><init>(Lpar;)V
    :try_end_2
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_2 .. :try_end_2} :catch_0

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    :try_start_3
    new-instance p1, Lkxn;

    .line 61
    .line 62
    move-object v2, v0

    .line 63
    check-cast v2, Lpar;

    .line 64
    .line 65
    invoke-direct {p1, v2}, Lkxn;-><init>(Lpar;)V

    .line 66
    .line 67
    .line 68
    move-object v2, v0

    .line 69
    check-cast v2, Lpar;

    .line 70
    .line 71
    iget-object v2, v2, Lpar;->b:Ljava/lang/Object;

    .line 72
    .line 73
    monitor-enter v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 74
    :try_start_4
    move-object v3, v0

    .line 75
    check-cast v3, Lpar;

    .line 76
    .line 77
    iget-object v3, v3, Lpar;->b:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v3, Ljava/util/ArrayDeque;

    .line 80
    .line 81
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->size()I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    const/16 v4, 0x3e7

    .line 86
    .line 87
    if-ge v3, v4, :cond_1

    .line 88
    .line 89
    move-object v3, v0

    .line 90
    check-cast v3, Lpar;

    .line 91
    .line 92
    iget-object v3, v3, Lpar;->b:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v3, Ljava/util/ArrayDeque;

    .line 95
    .line 96
    invoke-virtual {v3, p1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 100
    :try_start_5
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    check-cast v0, Lpar;

    .line 105
    .line 106
    invoke-virtual {v0, v2}, Lpar;->m(Ljava/lang/Thread;)V

    .line 107
    .line 108
    .line 109
    :goto_0
    invoke-virtual {p1}, Lkxo;->a()Lman;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    new-instance v2, Lkxk;

    .line 114
    .line 115
    invoke-direct {v2, v1}, Lkxk;-><init>(Llzb;)V

    .line 116
    .line 117
    .line 118
    invoke-static {v0, v2, p0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    sget-object v0, Llzj;->a:Llzj;

    .line 123
    .line 124
    invoke-interface {p0, p1, v0}, Lman;->c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    :try_end_5
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_5 .. :try_end_5} :catch_0

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :cond_1
    :try_start_6
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 129
    :try_start_7
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    check-cast v0, Lpar;

    .line 134
    .line 135
    invoke-virtual {v0, p0}, Lpar;->m(Ljava/lang/Thread;)V

    .line 136
    .line 137
    .line 138
    new-instance p0, Ljava/util/concurrent/RejectedExecutionException;

    .line 139
    .line 140
    invoke-direct {p0}, Ljava/util/concurrent/RejectedExecutionException;-><init>()V

    .line 141
    .line 142
    .line 143
    throw p0
    :try_end_7
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_7 .. :try_end_7} :catch_0

    .line 144
    :catchall_0
    move-exception p0

    .line 145
    :try_start_8
    monitor-exit v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 146
    :try_start_9
    throw p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 147
    :catchall_1
    move-exception p0

    .line 148
    :try_start_a
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    check-cast v0, Lpar;

    .line 153
    .line 154
    invoke-virtual {v0, p1}, Lpar;->m(Ljava/lang/Thread;)V

    .line 155
    .line 156
    .line 157
    throw p0
    :try_end_a
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_a .. :try_end_a} :catch_0

    .line 158
    :catchall_2
    move-exception p0

    .line 159
    :try_start_b
    monitor-exit v2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 160
    :try_start_c
    throw p0
    :try_end_c
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_c .. :try_end_c} :catch_0

    .line 161
    :catch_0
    return-void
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
