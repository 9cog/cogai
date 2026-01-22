.class public final synthetic Lgdn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lgdt;

.field public final synthetic b:Lgca;

.field public final synthetic c:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Lgdt;Lgca;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgdn;->a:Lgdt;

    .line 5
    .line 6
    iput-object p2, p0, Lgdn;->b:Lgca;

    .line 7
    .line 8
    iput-object p3, p0, Lgdn;->c:Ljava/util/List;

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


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 8

    .line 1
    new-instance v0, Lgbz;

    .line 2
    .line 3
    iget-object v1, p0, Lgdn;->b:Lgca;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lgbz;-><init>(Lgca;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lgdn;->c:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_4

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lmaf;

    .line 25
    .line 26
    invoke-static {v2}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lgca;

    .line 31
    .line 32
    const-string v3, "tryGetAllInputSources"

    .line 33
    .line 34
    const-string v4, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl"

    .line 35
    .line 36
    const-string v5, "ScreenProcessorManagerImpl.java"

    .line 37
    .line 38
    if-nez v2, :cond_0

    .line 39
    .line 40
    sget-object p0, Lgdt;->a:Llph;

    .line 41
    .line 42
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Llpe;

    .line 47
    .line 48
    const/16 v0, 0x257

    .line 49
    .line 50
    invoke-interface {p0, v4, v3, v0, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Llpe;

    .line 55
    .line 56
    const-string v0, "Can\'t run parseContents because there are InputSources that are missing."

    .line 57
    .line 58
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const/4 p0, 0x0

    .line 62
    goto :goto_1

    .line 63
    :cond_0
    iget-object v6, v2, Lgca;->b:Leka;

    .line 64
    .line 65
    if-eqz v6, :cond_1

    .line 66
    .line 67
    iput-object v6, v0, Lgbz;->b:Leka;

    .line 68
    .line 69
    sget-object v6, Lgdt;->a:Llph;

    .line 70
    .line 71
    invoke-virtual {v6}, Llpf;->l()Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    const/16 v7, 0x25e

    .line 76
    .line 77
    invoke-interface {v6, v4, v3, v7, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    check-cast v6, Llpe;

    .line 82
    .line 83
    const-string v7, "Adding screen content"

    .line 84
    .line 85
    invoke-interface {v6, v7}, Llpe;->s(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    :cond_1
    iget-object v6, v2, Lgca;->a:Landroid/graphics/Bitmap;

    .line 89
    .line 90
    if-eqz v6, :cond_2

    .line 91
    .line 92
    iput-object v6, v0, Lgbz;->a:Landroid/graphics/Bitmap;

    .line 93
    .line 94
    :cond_2
    iget-object v2, v2, Lgca;->f:Landroid/net/Uri;

    .line 95
    .line 96
    if-eqz v2, :cond_3

    .line 97
    .line 98
    iput-object v2, v0, Lgbz;->f:Landroid/net/Uri;

    .line 99
    .line 100
    :cond_3
    iget-object v2, p0, Lgdn;->a:Lgdt;

    .line 101
    .line 102
    sget-object v6, Lgdt;->a:Llph;

    .line 103
    .line 104
    invoke-virtual {v6}, Llpf;->l()Lloq;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    const/16 v7, 0x266

    .line 109
    .line 110
    invoke-interface {v6, v4, v3, v7, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    check-cast v3, Llpe;

    .line 115
    .line 116
    invoke-static {}, Lhnd;->K()Lj$/time/Instant;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    invoke-virtual {v4}, Lj$/time/Instant;->toEpochMilli()J

    .line 121
    .line 122
    .line 123
    move-result-wide v4

    .line 124
    iget-wide v6, v2, Lgdt;->i:J

    .line 125
    .line 126
    sub-long/2addr v4, v6

    .line 127
    const-string v2, "Fetching input sources took %d ms"

    .line 128
    .line 129
    invoke-interface {v3, v2, v4, v5}, Llpe;->u(Ljava/lang/String;J)V

    .line 130
    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_4
    invoke-virtual {v0}, Lgbz;->a()Lgca;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    :goto_1
    return-object p0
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
