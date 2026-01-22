.class public final synthetic Ljzq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ljzx;Landroid/net/Uri;I)V
    .locals 0

    .line 1
    iput p3, p0, Ljzq;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ljzq;->b:Ljava/lang/Object;

    iput-object p2, p0, Ljzq;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljzx;Lman;I)V
    .locals 0

    .line 2
    iput p3, p0, Ljzq;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ljzq;->a:Ljava/lang/Object;

    iput-object p2, p0, Ljzq;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 9

    .line 1
    iget v0, p0, Ljzq;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Void;

    .line 6
    .line 7
    iget-object p1, p0, Ljzq;->a:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object p0, p0, Ljzq;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Ljzx;

    .line 12
    .line 13
    check-cast p1, Landroid/net/Uri;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Ljzx;->c(Landroid/net/Uri;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    iget-object v0, p0, Ljzq;->b:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-static {v0}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-static {p1}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    iget-object p0, p0, Ljzq;->a:Ljava/lang/Object;

    .line 42
    .line 43
    move-object v1, p0

    .line 44
    check-cast v1, Ljzx;

    .line 45
    .line 46
    iget-object v2, v1, Ljzx;->e:Lkvd;

    .line 47
    .line 48
    invoke-virtual {v2}, Lkvd;->c()Lman;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v2}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Lcom/google/android/libraries/storage/protostore/MappedCounterCacheVersion;

    .line 57
    .line 58
    iget-object v3, v1, Ljzx;->a:Lman;

    .line 59
    .line 60
    invoke-static {v3}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    check-cast v3, Landroid/net/Uri;

    .line 65
    .line 66
    iget-object v4, v1, Ljzx;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 67
    .line 68
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    check-cast v4, Landroid/util/Pair;

    .line 73
    .line 74
    invoke-virtual {v2}, Lcom/google/android/libraries/storage/protostore/MappedCounterCacheVersion;->a()J

    .line 75
    .line 76
    .line 77
    move-result-wide v5

    .line 78
    if-eqz v4, :cond_2

    .line 79
    .line 80
    iget-object v7, v4, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v7, Ljava/lang/Long;

    .line 83
    .line 84
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 85
    .line 86
    .line 87
    move-result-wide v7

    .line 88
    cmp-long v5, v5, v7

    .line 89
    .line 90
    if-nez v5, :cond_2

    .line 91
    .line 92
    iget-object v4, v4, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 93
    .line 94
    invoke-virtual {v0, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    const-string v4, "Cache is inconsistent when it shouldn\'t be"

    .line 99
    .line 100
    invoke-static {v0, v4}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    iget-object v0, v1, Ljzx;->f:Ljava/lang/String;

    .line 104
    .line 105
    const-string v1, "Write "

    .line 106
    .line 107
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    sget-object v1, Lkxa;->a:Lkxa;

    .line 116
    .line 117
    invoke-static {v0, v1}, Lkjt;->p(Ljava/lang/String;Lkxa;)Lkwc;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    :try_start_0
    check-cast p0, Ljzx;

    .line 122
    .line 123
    invoke-virtual {p0, v3, p1, v2}, Ljzx;->f(Landroid/net/Uri;Ljava/lang/Object;Lcom/google/android/libraries/storage/protostore/MappedCounterCacheVersion;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0}, Lkwc;->close()V

    .line 127
    .line 128
    .line 129
    invoke-static {p1}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    :goto_0
    return-object p0

    .line 134
    :catchall_0
    move-exception p0

    .line 135
    :try_start_1
    invoke-virtual {v0}, Lkwc;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :catchall_1
    move-exception p1

    .line 140
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 141
    .line 142
    .line 143
    :goto_1
    throw p0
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
