.class public final Lcom/google/android/apps/miphone/aiai/actions/data/ActionInvocationDatabase_Impl;
.super Lcom/google/android/apps/miphone/aiai/actions/data/ActionInvocationDatabase;
.source "PG"


# instance fields
.field private final m:Lobx;

.field private final n:Lobx;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/actions/data/ActionInvocationDatabase;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lbli;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, p0, v1}, Lbli;-><init>(Lcom/google/android/apps/miphone/aiai/actions/data/ActionInvocationDatabase_Impl;I)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Locf;

    .line 11
    .line 12
    invoke-direct {v1, v0}, Locf;-><init>(Lofi;)V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/actions/data/ActionInvocationDatabase_Impl;->m:Lobx;

    .line 16
    .line 17
    new-instance v0, Lbli;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-direct {v0, p0, v1}, Lbli;-><init>(Lcom/google/android/apps/miphone/aiai/actions/data/ActionInvocationDatabase_Impl;I)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Locf;

    .line 24
    .line 25
    invoke-direct {v1, v0}, Locf;-><init>(Lofi;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/actions/data/ActionInvocationDatabase_Impl;->n:Lobx;

    .line 29
    .line 30
    return-void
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


# virtual methods
.method public final A()Lbll;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/actions/data/ActionInvocationDatabase_Impl;->m:Lobx;

    .line 2
    .line 3
    invoke-interface {p0}, Lobx;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lbll;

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
    const-string v3, "action_invocation_meta"

    .line 14
    .line 15
    const-string v4, "action_invocations"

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
    new-instance v0, Lblj;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lblj;-><init>(Lcom/google/android/apps/miphone/aiai/actions/data/ActionInvocationDatabase_Impl;)V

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
    const-class v1, Lbll;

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
    new-instance v0, Logj;

    .line 21
    .line 22
    const-class v1, Lblb;

    .line 23
    .line 24
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 25
    .line 26
    .line 27
    sget-object v1, Lodc;->a:Lodc;

    .line 28
    .line 29
    invoke-interface {p0, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    return-object p0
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

.method public final z()Lblb;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/actions/data/ActionInvocationDatabase_Impl;->n:Lobx;

    .line 2
    .line 3
    invoke-interface {p0}, Lobx;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lblb;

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
