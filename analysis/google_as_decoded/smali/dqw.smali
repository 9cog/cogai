.class public final Ldqw;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field final synthetic a:Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageWorker;


# direct methods
.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageWorker;Loei;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldqw;->a:Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageWorker;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lofb;-><init>(ILoei;)V

    .line 5
    .line 6
    .line 7
    return-void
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
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lokh;

    .line 2
    .line 3
    check-cast p2, Loei;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Locn;->a:Locn;

    .line 10
    .line 11
    check-cast p0, Ldqw;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ldqw;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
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

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageWorker;->f:Llph;

    .line 5
    .line 6
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "[%s]: Starting data cache expired entities purging job."

    .line 11
    .line 12
    sget-object v1, Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageWorker;->g:Ljava/lang/String;

    .line 13
    .line 14
    invoke-interface {p1, v0, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Ldqw;->a:Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageWorker;

    .line 18
    .line 19
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageWorker;->h:Ljfj;

    .line 20
    .line 21
    invoke-interface {p0}, Ljfj;->b()V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageWorker;->f:Llph;

    .line 25
    .line 26
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const-string p1, "[%s]: Finished data cache expired entities purging job"

    .line 31
    .line 32
    sget-object v0, Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageWorker;->g:Ljava/lang/String;

    .line 33
    .line 34
    invoke-interface {p0, p1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    new-instance p0, Lapr;

    .line 38
    .line 39
    invoke-direct {p0}, Lapr;-><init>()V

    .line 40
    .line 41
    .line 42
    return-object p0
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
.end method

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 0

    .line 1
    new-instance p1, Ldqw;

    .line 2
    .line 3
    iget-object p0, p0, Ldqw;->a:Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageWorker;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Ldqw;-><init>(Lcom/google/android/apps/miphone/aiai/chronicle/data/storage/datacache/workmanager/UpdateDataCacheStorageWorker;Loei;)V

    .line 6
    .line 7
    .line 8
    return-object p1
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
