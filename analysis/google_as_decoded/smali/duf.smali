.class public final Lduf;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:I

.field final synthetic b:Lcom/google/android/apps/miphone/aiai/chronicle/integration/BlobStoreMaintenanceWorker;


# direct methods
.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/chronicle/integration/BlobStoreMaintenanceWorker;Loei;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lduf;->b:Lcom/google/android/apps/miphone/aiai/chronicle/integration/BlobStoreMaintenanceWorker;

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
    check-cast p0, Lduf;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lduf;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    .locals 3

    .line 1
    sget-object v0, Loeq;->a:Loeq;

    .line 2
    .line 3
    iget v1, p0, Lduf;->a:I

    .line 4
    .line 5
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    sget-object p1, Lcom/google/android/apps/miphone/aiai/chronicle/integration/BlobStoreMaintenanceWorker;->f:Llph;

    .line 12
    .line 13
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v1, "[%s]: Starting BlobStore maintenance job."

    .line 18
    .line 19
    sget-object v2, Lcom/google/android/apps/miphone/aiai/chronicle/integration/BlobStoreMaintenanceWorker;->g:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {p1, v1, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lduf;->b:Lcom/google/android/apps/miphone/aiai/chronicle/integration/BlobStoreMaintenanceWorker;

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    iput v1, p0, Lduf;->a:I

    .line 28
    .line 29
    iget-object p1, p1, Lcom/google/android/apps/miphone/aiai/chronicle/integration/BlobStoreMaintenanceWorker;->h:Ljes;

    .line 30
    .line 31
    invoke-virtual {p1, p0}, Ljes;->c(Loei;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-ne p0, v0, :cond_1

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_1
    :goto_0
    sget-object p0, Lcom/google/android/apps/miphone/aiai/chronicle/integration/BlobStoreMaintenanceWorker;->f:Llph;

    .line 39
    .line 40
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    const-string p1, "[%s]: Finished BlobStore maintenance job"

    .line 45
    .line 46
    sget-object v0, Lcom/google/android/apps/miphone/aiai/chronicle/integration/BlobStoreMaintenanceWorker;->g:Ljava/lang/String;

    .line 47
    .line 48
    invoke-interface {p0, p1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p0, Lapr;

    .line 52
    .line 53
    invoke-direct {p0}, Lapr;-><init>()V

    .line 54
    .line 55
    .line 56
    return-object p0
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
    new-instance p1, Lduf;

    .line 2
    .line 3
    iget-object p0, p0, Lduf;->b:Lcom/google/android/apps/miphone/aiai/chronicle/integration/BlobStoreMaintenanceWorker;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lduf;-><init>(Lcom/google/android/apps/miphone/aiai/chronicle/integration/BlobStoreMaintenanceWorker;Loei;)V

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
