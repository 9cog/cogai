.class public final synthetic Lcca;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcca;->a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 5
    .line 6
    iput-object p2, p0, Lcca;->b:Ljava/lang/String;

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
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcca;->a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 2
    .line 3
    iget-object p0, p0, Lcca;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->n:Lmar;

    .line 6
    .line 7
    new-instance v2, Lccf;

    .line 8
    .line 9
    invoke-direct {v2, v0, p0, p1}, Lccf;-><init>(Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v1, v2}, Lmar;->execute(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->a:Llph;

    .line 16
    .line 17
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llpe;

    .line 22
    .line 23
    const-string p1, "internalGetBooleanFutureAndUpdateCaptionsProcessPrefs"

    .line 24
    .line 25
    const/16 v0, 0x1f0

    .line 26
    .line 27
    const-string v1, "com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService"

    .line 28
    .line 29
    const-string v2, "CaptionsForegroundService.java"

    .line 30
    .line 31
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Llpe;

    .line 36
    .line 37
    const-string p1, "Get Boolean future and update the captions process prefs to success."

    .line 38
    .line 39
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-void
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

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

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
