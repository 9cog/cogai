.class public final Lcom/google/android/libraries/pcc/chronicle/storage/blobstore/db/BlobDatabase_Impl;
.super Lcom/google/android/libraries/pcc/chronicle/storage/blobstore/db/BlobDatabase;
.source "PG"


# instance fields
.field private final m:Lobx;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/pcc/chronicle/storage/blobstore/db/BlobDatabase;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljey;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Ljey;-><init>(Lcom/google/android/libraries/pcc/chronicle/storage/blobstore/db/BlobDatabase_Impl;)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Locf;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Locf;-><init>(Lofi;)V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lcom/google/android/libraries/pcc/chronicle/storage/blobstore/db/BlobDatabase_Impl;->m:Lobx;

    .line 15
    .line 16
    return-void
    .line 17
    .line 18
.end method


# virtual methods
.method protected final a()Lagc;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Lagc;

    .line 12
    .line 13
    const-string v3, "packages"

    .line 14
    .line 15
    const-string v4, "blobs"

    .line 16
    .line 17
    filled-new-array {v4, v3}, [Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-direct {v2, p0, v0, v1, v3}, Lagc;-><init>(Lagp;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-object v2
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
.end method

.method public final synthetic c()Lagu;
    .locals 1

    .line 1
    new-instance v0, Ljez;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljez;-><init>(Lcom/google/android/libraries/pcc/chronicle/storage/blobstore/db/BlobDatabase_Impl;)V

    .line 4
    .line 5
    .line 6
    return-object v0
    .line 7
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
.end method

.method public final g(Ljava/util/Map;)Ljava/util/List;
    .locals 0

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
    .line 7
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
.end method

.method protected final h()Ljava/util/Map;
    .locals 2

    .line 1
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sget v0, Logx;->a:I

    .line 7
    .line 8
    new-instance v0, Logj;

    .line 9
    .line 10
    const-class v1, Ljeu;

    .line 11
    .line 12
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 13
    .line 14
    .line 15
    sget-object v1, Lodc;->a:Lodc;

    .line 16
    .line 17
    invoke-interface {p0, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    return-object p0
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
.end method

.method public final j()Ljava/util/Set;
    .locals 0

    .line 1
    new-instance p0, Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
    .line 7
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
.end method

.method public final z()Ljeu;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/pcc/chronicle/storage/blobstore/db/BlobDatabase_Impl;->m:Lobx;

    .line 2
    .line 3
    invoke-interface {p0}, Lobx;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljeu;

    .line 8
    .line 9
    return-object p0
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
