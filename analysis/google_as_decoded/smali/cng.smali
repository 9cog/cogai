.class public final synthetic Lcng;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Lcnq;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcnq;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcng;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcng;->a:Lcnq;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lcng;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcky;

    .line 6
    .line 7
    iget-object p0, p0, Lcng;->a:Lcnq;

    .line 8
    .line 9
    iget-object p0, p0, Lcnq;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Llgy;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    iget-object p0, p0, Lcng;->a:Lcnq;

    .line 19
    .line 20
    check-cast p1, Lcky;

    .line 21
    .line 22
    :try_start_0
    iget-object v0, p1, Lcky;->b:Lckn;

    .line 23
    .line 24
    new-instance v1, Lcnp;

    .line 25
    .line 26
    invoke-direct {v1, p0}, Lcnp;-><init>(Lcnq;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v0, v1}, Lckn;->g(Lckq;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catch_0
    move-exception p0

    .line 34
    move-object v6, p0

    .line 35
    sget-object p0, Lcnq;->a:Llph;

    .line 36
    .line 37
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-string v3, "initialize"

    .line 42
    .line 43
    const/16 v4, 0x2ae

    .line 44
    .line 45
    const-string v1, "initialize(): Remote error while initializing remote language manager."

    .line 46
    .line 47
    const-string v2, "com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl"

    .line 48
    .line 49
    const-string v5, "RemoteLanguageManagerImpl.java"

    .line 50
    .line 51
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    return-object p1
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
