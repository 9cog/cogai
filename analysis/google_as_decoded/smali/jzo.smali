.class public final synthetic Ljzo;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzb;


# instance fields
.field public final synthetic a:Ljzx;

.field public final synthetic b:Lcom/google/android/libraries/storage/protostore/MappedCounterCacheVersion;


# direct methods
.method public synthetic constructor <init>(Ljzx;Lcom/google/android/libraries/storage/protostore/MappedCounterCacheVersion;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljzo;->a:Ljzx;

    .line 5
    .line 6
    iput-object p2, p0, Ljzo;->b:Lcom/google/android/libraries/storage/protostore/MappedCounterCacheVersion;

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
.method public final a()Lman;
    .locals 6

    .line 1
    iget-object v0, p0, Ljzo;->a:Ljzx;

    .line 2
    .line 3
    iget-object v1, v0, Ljzx;->a:Lman;

    .line 4
    .line 5
    invoke-static {v1}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Landroid/net/Uri;

    .line 10
    .line 11
    iget-object p0, p0, Ljzo;->b:Lcom/google/android/libraries/storage/protostore/MappedCounterCacheVersion;

    .line 12
    .line 13
    :try_start_0
    invoke-virtual {v0, v1, p0}, Ljzx;->d(Landroid/net/Uri;Lcom/google/android/libraries/storage/protostore/MappedCounterCacheVersion;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-static {v2}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 18
    .line 19
    .line 20
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception v2

    .line 23
    iget-object v3, v0, Ljzx;->c:Lkzi;

    .line 24
    .line 25
    invoke-virtual {v3}, Lkzi;->e()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-nez v3, :cond_0

    .line 30
    .line 31
    invoke-static {v2}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-static {v2}, Ljzx;->g(Ljava/io/IOException;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    invoke-static {v2}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    iget-object v2, v0, Ljzx;->c:Lkzi;

    .line 48
    .line 49
    iget-object v3, v0, Ljzx;->d:Llzt;

    .line 50
    .line 51
    invoke-virtual {v2}, Lkzi;->b()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    new-instance v4, Ljzr;

    .line 56
    .line 57
    check-cast v2, Lbdy;

    .line 58
    .line 59
    const/4 v5, 0x0

    .line 60
    invoke-direct {v4, v0, v1, v2, v5}, Ljzr;-><init>(Ljzx;Landroid/net/Uri;Lbdy;I)V

    .line 61
    .line 62
    .line 63
    invoke-static {v4}, Lkwy;->b(Llzb;)Llzb;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iget-object v4, v0, Ljzx;->b:Ljava/util/concurrent/Executor;

    .line 68
    .line 69
    invoke-virtual {v3, v2, v4}, Llzt;->a(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    new-instance v3, Ljzn;

    .line 74
    .line 75
    invoke-direct {v3, v0, v1, p0}, Ljzn;-><init>(Ljzx;Landroid/net/Uri;Lcom/google/android/libraries/storage/protostore/MappedCounterCacheVersion;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v3}, Lkwy;->c(Llzc;)Llzc;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    iget-object v0, v0, Ljzx;->b:Ljava/util/concurrent/Executor;

    .line 83
    .line 84
    invoke-static {v2, p0, v0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    :goto_0
    return-object p0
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
