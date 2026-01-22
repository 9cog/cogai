.class public final synthetic Lgdq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Lgdt;

.field public final synthetic b:Lgca;


# direct methods
.method public synthetic constructor <init>(Lgdt;Lgca;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgdq;->a:Lgdt;

    .line 5
    .line 6
    iput-object p2, p0, Lgdq;->b:Lgca;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    iget-object p1, p0, Lgdq;->a:Lgdt;

    .line 4
    .line 5
    iget-object p0, p0, Lgdq;->b:Lgca;

    .line 6
    .line 7
    monitor-enter p1

    .line 8
    :try_start_0
    iget-object v0, p1, Lgdt;->f:Lgdf;

    .line 9
    .line 10
    iget-object v1, p0, Lgca;->e:Ljava/lang/Long;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 13
    .line 14
    .line 15
    move-result-wide v1

    .line 16
    iget v3, p0, Lgca;->k:I

    .line 17
    .line 18
    invoke-virtual {v0, v1, v2, v3}, Lgdf;->f(JI)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    sget-object p0, Lgdt;->a:Llph;

    .line 26
    .line 27
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Llpe;

    .line 32
    .line 33
    const-string v0, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl"

    .line 34
    .line 35
    const-string v2, "getBitmapFuture"

    .line 36
    .line 37
    const-string v3, "ScreenProcessorManagerImpl.java"

    .line 38
    .line 39
    const/16 v4, 0x324

    .line 40
    .line 41
    invoke-interface {p0, v0, v2, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Llpe;

    .line 46
    .line 47
    const-string v0, "Bitmap not received"

    .line 48
    .line 49
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    monitor-exit p1

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    iget-object v0, p1, Lgdt;->f:Lgdf;

    .line 55
    .line 56
    invoke-virtual {v0}, Lgdf;->a()Landroid/graphics/Bitmap;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iget-object v2, p1, Lgdt;->f:Lgdf;

    .line 61
    .line 62
    iget-object v2, v2, Lgdf;->d:Landroid/net/Uri;

    .line 63
    .line 64
    if-nez v0, :cond_1

    .line 65
    .line 66
    sget-object v0, Lgdt;->a:Llph;

    .line 67
    .line 68
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Llpe;

    .line 73
    .line 74
    const-string v2, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl"

    .line 75
    .line 76
    const-string v3, "getBitmapFuture"

    .line 77
    .line 78
    const-string v4, "ScreenProcessorManagerImpl.java"

    .line 79
    .line 80
    const/16 v5, 0x32a

    .line 81
    .line 82
    invoke-interface {v0, v2, v3, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, Llpe;

    .line 87
    .line 88
    const-string v2, "No bitmap found for taskId = %d"

    .line 89
    .line 90
    iget p0, p0, Lgca;->k:I

    .line 91
    .line 92
    invoke-interface {v0, v2, p0}, Llpe;->t(Ljava/lang/String;I)V

    .line 93
    .line 94
    .line 95
    monitor-exit p1

    .line 96
    goto :goto_0

    .line 97
    :cond_1
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 102
    .line 103
    if-eq v1, v3, :cond_2

    .line 104
    .line 105
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 106
    .line 107
    const/4 v3, 0x0

    .line 108
    invoke-virtual {v0, v1, v3}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iget-object v1, p1, Lgdt;->f:Lgdf;

    .line 113
    .line 114
    invoke-virtual {v1, v0}, Lgdf;->e(Landroid/graphics/Bitmap;)V

    .line 115
    .line 116
    .line 117
    :cond_2
    new-instance v1, Lgbz;

    .line 118
    .line 119
    invoke-direct {v1, p0}, Lgbz;-><init>(Lgca;)V

    .line 120
    .line 121
    .line 122
    iput-object v0, v1, Lgbz;->a:Landroid/graphics/Bitmap;

    .line 123
    .line 124
    iput-object v2, v1, Lgbz;->f:Landroid/net/Uri;

    .line 125
    .line 126
    invoke-virtual {v1}, Lgbz;->a()Lgca;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    monitor-exit p1

    .line 131
    :goto_0
    return-object v1

    .line 132
    :catchall_0
    move-exception p0

    .line 133
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 134
    throw p0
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
