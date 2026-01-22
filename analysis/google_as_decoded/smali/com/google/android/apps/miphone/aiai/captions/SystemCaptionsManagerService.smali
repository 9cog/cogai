.class public Lcom/google/android/apps/miphone/aiai/captions/SystemCaptionsManagerService;
.super Lccs;
.source "PG"


# static fields
.field private static final a:Llph;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/captions/SystemCaptionsManagerService;->a:Llph;

    .line 4
    .line 5
    return-void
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
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lccs;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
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
.end method


# virtual methods
.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 3

    .line 1
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/SystemCaptionsManagerService;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Llpe;

    .line 8
    .line 9
    const-string p1, "onBind"

    .line 10
    .line 11
    const/16 v0, 0x5c

    .line 12
    .line 13
    const-string v1, "com/google/android/apps/miphone/aiai/captions/SystemCaptionsManagerService"

    .line 14
    .line 15
    const-string v2, "SystemCaptionsManagerService.java"

    .line 16
    .line 17
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llpe;

    .line 22
    .line 23
    const-string p1, "SystemCaptionsManagerService::onBind()"

    .line 24
    .line 25
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x0

    .line 29
    return-object p0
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
.end method

.method public final onCreate()V
    .locals 4

    .line 1
    invoke-super {p0}, Lccs;->onCreate()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/SystemCaptionsManagerService;->a:Llph;

    .line 5
    .line 6
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Llpe;

    .line 11
    .line 12
    const-string v0, "onCreate"

    .line 13
    .line 14
    const/16 v1, 0x51

    .line 15
    .line 16
    const-string v2, "com/google/android/apps/miphone/aiai/captions/SystemCaptionsManagerService"

    .line 17
    .line 18
    const-string v3, "SystemCaptionsManagerService.java"

    .line 19
    .line 20
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Llpe;

    .line 25
    .line 26
    const-string v0, "SystemCaptionsManagerService::onCreate()"

    .line 27
    .line 28
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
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

.method public final onDestroy()V
    .locals 4

    .line 1
    invoke-super {p0}, Lccs;->onDestroy()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/SystemCaptionsManagerService;->a:Llph;

    .line 5
    .line 6
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Llpe;

    .line 11
    .line 12
    const-string v0, "onDestroy"

    .line 13
    .line 14
    const/16 v1, 0x57

    .line 15
    .line 16
    const-string v2, "com/google/android/apps/miphone/aiai/captions/SystemCaptionsManagerService"

    .line 17
    .line 18
    const-string v3, "SystemCaptionsManagerService.java"

    .line 19
    .line 20
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Llpe;

    .line 25
    .line 26
    const-string v0, "SystemCaptionsManagerService::onDestroy()"

    .line 27
    .line 28
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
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
