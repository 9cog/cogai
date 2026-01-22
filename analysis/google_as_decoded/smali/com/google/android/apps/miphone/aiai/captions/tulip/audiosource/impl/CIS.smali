.class public Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;
.super Lddo;
.source "PG"


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Lddl;

.field public c:Ljava/lang/String;

.field public final d:Ljava/util/Set;

.field public final e:Ljava/util/Set;

.field public f:Landroid/content/Context;

.field public g:Lddp;

.field public h:Leqg;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->a:Llph;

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
    .locals 1

    .line 1
    invoke-direct {p0}, Lddo;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lddl;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lddl;-><init>(Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->b:Lddl;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashSet;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->d:Ljava/util/Set;

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashSet;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->e:Ljava/util/Set;

    .line 24
    .line 25
    sget-object p0, Lddm;->a:Llph;

    .line 26
    .line 27
    return-void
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


# virtual methods
.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onBind"

    .line 10
    .line 11
    const/16 v2, 0x7a

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS"

    .line 14
    .line 15
    const-string v4, "CIS.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "CaptionsInCallService.onBind()"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-super {p0, p1}, Lddo;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;

    .line 29
    .line 30
    .line 31
    move-result-object p0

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

.method public final onCallAdded(Landroid/telecom/Call;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->h:Leqg;

    .line 2
    .line 3
    const-string v1, "CIS"

    .line 4
    .line 5
    const-string v2, "onCallAdded"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lddj;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, p1, v2}, Lddj;-><init>(Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;Landroid/telecom/Call;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final onCallRemoved(Landroid/telecom/Call;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->h:Leqg;

    .line 2
    .line 3
    const-string v1, "CIS"

    .line 4
    .line 5
    const-string v2, "onCallRemoved"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lddj;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-direct {v1, p0, p1, v2}, Lddj;-><init>(Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;Landroid/telecom/Call;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final onCreate()V
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const/16 v1, 0x6e

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS"

    .line 12
    .line 13
    const-string v3, "onCreate"

    .line 14
    .line 15
    const-string v4, "CIS.java"

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "CaptionsInCallService.onCreate()"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-super {p0}, Lddo;->onCreate()V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->h:Leqg;

    .line 32
    .line 33
    const-string v1, "CIS"

    .line 34
    .line 35
    invoke-interface {v0, v1, v3}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    new-instance v1, Lddk;

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-direct {v1, p0, v2}, Lddk;-><init>(Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;I)V

    .line 42
    .line 43
    .line 44
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 45
    .line 46
    .line 47
    return-void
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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->h:Leqg;

    .line 2
    .line 3
    const-string v1, "CIS"

    .line 4
    .line 5
    const-string v2, "onDestroy"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lddk;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-direct {v1, p0, v2}, Lddk;-><init>(Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    invoke-super {p0}, Lddo;->onDestroy()V

    .line 20
    .line 21
    .line 22
    return-void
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
