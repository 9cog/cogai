.class public final Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageScheduler;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbnt;


# static fields
.field private static final a:Llph;

.field private static final b:Ljava/lang/String;


# instance fields
.field private final c:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lfld;->a:Llph;

    .line 2
    .line 3
    const-string v1, "chronicle(...)"

    .line 4
    .line 5
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageScheduler;->a:Llph;

    .line 9
    .line 10
    const-string v0, "UpdateDataCacheStorageScheduler"

    .line 11
    .line 12
    sput-object v0, Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageScheduler;->b:Ljava/lang/String;

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageScheduler;->c:Landroid/content/Context;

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final k()V
    .locals 6

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageScheduler;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-object v2, Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageScheduler;->b:Ljava/lang/String;

    .line 8
    .line 9
    const-string v3, "[%s] : initializing."

    .line 10
    .line 11
    invoke-interface {v1, v3, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "[%s] : queuing update data cache storage work request."

    .line 19
    .line 20
    invoke-interface {v0, v1, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Laxv;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-direct {v0, v1}, Laxv;-><init>([B)V

    .line 27
    .line 28
    .line 29
    sget-object v1, Lapu;->a:Lapu;

    .line 30
    .line 31
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 32
    .line 33
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 34
    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    invoke-static {v3, v0, v1, v3, v2}, Lxm;->g(ZLaxv;Lapu;ZLjava/util/Set;)Laow;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v1, Laqe;

    .line 42
    .line 43
    sget-object v2, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 44
    .line 45
    const-class v3, Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageWorker;

    .line 46
    .line 47
    const-wide/16 v4, 0x1

    .line 48
    .line 49
    invoke-direct {v1, v3, v4, v5, v2}, Laqe;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v0}, Laqj;->c(Laow;)V

    .line 53
    .line 54
    .line 55
    const-string v0, "UpdateDataCacheStorageWorker"

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Laqj;->b(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Laqj;->d()Lnzn;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageScheduler;->c:Landroid/content/Context;

    .line 65
    .line 66
    invoke-static {p0}, Laaw;->c(Landroid/content/Context;)Laqi;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    const/4 v2, 0x1

    .line 71
    invoke-virtual {p0, v0, v2, v1}, Laqi;->b(Ljava/lang/String;ILnzn;)Lapz;

    .line 72
    .line 73
    .line 74
    return-void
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
