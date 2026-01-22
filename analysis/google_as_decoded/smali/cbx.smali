.class public final synthetic Lcbx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Function;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcbx;->a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 5
    .line 6
    return-void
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


# virtual methods
.method public final synthetic andThen(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$andThen(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
    .line 6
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

.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object p0, p0, Lcbx;->a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 2
    .line 3
    check-cast p1, Lcsx;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->J()Laaz;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, Lomf;

    .line 10
    .line 11
    invoke-direct {v0}, Lomf;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p1, Lcsx;->b:Ljava/lang/Object;

    .line 15
    .line 16
    new-instance v2, Lole;

    .line 17
    .line 18
    invoke-direct {v2, v1}, Lole;-><init>(Ljava/util/concurrent/Executor;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v2}, Logl;->M(Loel;Loeo;)Loeo;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Logy;->U(Loeo;)Lokh;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Lcpz;

    .line 30
    .line 31
    invoke-direct {v1, v0, p0}, Lcpz;-><init>(Lokh;Laaz;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v1}, Laaz;->a(Labb;)V

    .line 35
    .line 36
    .line 37
    new-instance v1, Lcqi;

    .line 38
    .line 39
    iget-object p1, p1, Lcsx;->a:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p1, Landroid/content/Context;

    .line 42
    .line 43
    invoke-direct {v1, p1, p0, v0}, Lcqi;-><init>(Landroid/content/Context;Laaz;Lokh;)V

    .line 44
    .line 45
    .line 46
    return-object v1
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

.method public final synthetic compose(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$compose(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
    .line 6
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
