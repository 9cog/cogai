.class public final synthetic Ljzs;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzb;


# instance fields
.field public final synthetic a:Ljzx;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljzx;I)V
    .locals 0

    .line 1
    iput p2, p0, Ljzs;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljzs;->a:Ljzx;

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
    .locals 4

    .line 1
    iget v0, p0, Ljzs;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljzt;

    .line 6
    .line 7
    iget-object p0, p0, Ljzs;->a:Ljzx;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, p0, v1}, Ljzt;-><init>(Ljzx;I)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Ljzx;->a:Lman;

    .line 14
    .line 15
    sget-object v1, Llzj;->a:Llzj;

    .line 16
    .line 17
    invoke-static {p0, v0, v1}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {p0}, Lhfc;->z(Lman;)Lman;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    iget-object p0, p0, Ljzs;->a:Ljzx;

    .line 27
    .line 28
    iget-object v0, p0, Ljzx;->a:Lman;

    .line 29
    .line 30
    invoke-static {v0}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Landroid/net/Uri;

    .line 35
    .line 36
    const-string v1, ".version"

    .line 37
    .line 38
    invoke-static {v0, v1}, Lhfc;->y(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v1, ""

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->fragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    new-instance v1, Ljzu;

    .line 57
    .line 58
    const/4 v2, 0x1

    .line 59
    invoke-direct {v1, v2}, Ljzu;-><init>(I)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v1}, Llab;->a()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    new-instance v1, Ljyq;

    .line 66
    .line 67
    invoke-direct {v1}, Ljyq;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, Ljyq;->b()V

    .line 71
    .line 72
    .line 73
    iget-object p0, p0, Ljzx;->i:Lnzn;

    .line 74
    .line 75
    invoke-virtual {p0, v0, v1}, Lnzn;->j(Landroid/net/Uri;Ljxh;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    check-cast p0, Ljava/io/File;

    .line 80
    .line 81
    invoke-static {p0}, Llre;->i(Ljava/io/File;)V

    .line 82
    .line 83
    .line 84
    const/high16 v0, 0x38000000

    .line 85
    .line 86
    invoke-static {p0, v0}, Landroid/os/ParcelFileDescriptor;->open(Ljava/io/File;I)Landroid/os/ParcelFileDescriptor;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    :try_start_0
    invoke-virtual {p0}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    invoke-static {v0}, Lcom/google/android/libraries/storage/protostore/MappedCounterCacheVersion;->nativeFileTruncate(I)I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-nez v1, :cond_3

    .line 99
    .line 100
    invoke-static {v0, v2}, Lcom/google/android/libraries/storage/protostore/MappedCounterCacheVersion;->nativeMmap(IZ)J

    .line 101
    .line 102
    .line 103
    move-result-wide v0

    .line 104
    const-wide/16 v2, 0x0

    .line 105
    .line 106
    cmp-long v2, v0, v2

    .line 107
    .line 108
    if-ltz v2, :cond_2

    .line 109
    .line 110
    new-instance v2, Lcom/google/android/libraries/storage/protostore/MappedCounterCacheVersion;

    .line 111
    .line 112
    invoke-direct {v2, v0, v1}, Lcom/google/android/libraries/storage/protostore/MappedCounterCacheVersion;-><init>(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 113
    .line 114
    .line 115
    if-eqz p0, :cond_1

    .line 116
    .line 117
    invoke-virtual {p0}, Landroid/os/ParcelFileDescriptor;->close()V

    .line 118
    .line 119
    .line 120
    :cond_1
    invoke-static {v2}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    return-object p0

    .line 125
    :cond_2
    :try_start_1
    new-instance v0, Ljava/io/IOException;

    .line 126
    .line 127
    const-string v1, "Failed to mmap counter file"

    .line 128
    .line 129
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw v0

    .line 133
    :cond_3
    new-instance v0, Ljava/io/IOException;

    .line 134
    .line 135
    const-string v1, "Failed to truncate counter file"

    .line 136
    .line 137
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 141
    :catchall_0
    move-exception v0

    .line 142
    if-eqz p0, :cond_4

    .line 143
    .line 144
    :try_start_2
    invoke-virtual {p0}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :catchall_1
    move-exception p0

    .line 149
    invoke-virtual {v0, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 150
    .line 151
    .line 152
    :cond_4
    :goto_0
    throw v0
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
