.class final Lcyf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Supplier;


# instance fields
.field final synthetic a:Lcyh;


# direct methods
.method public constructor <init>(Lcyh;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcyf;->a:Lcyh;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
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
.method public final bridge synthetic get()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object p0, p0, Lcyf;->a:Lcyh;

    .line 2
    .line 3
    iget-object p0, p0, Lcyh;->h:Lcul;

    .line 4
    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    sget-object p0, Lcyh;->a:Llph;

    .line 8
    .line 9
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Llpe;

    .line 14
    .line 15
    const-string v0, "get"

    .line 16
    .line 17
    const/16 v1, 0x1e9

    .line 18
    .line 19
    const-string v2, "com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl$CallSessionUserEventListenerSupplier"

    .line 20
    .line 21
    const-string v3, "SessionManagerImpl.java"

    .line 22
    .line 23
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Llpe;

    .line 28
    .line 29
    const-string v0, "SessionManagerImpl::CallSessionUserEventListenerSupplier: captionsSession is null - cannot provide a UserEventListener. "

    .line 30
    .line 31
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-interface {p0}, Lcul;->m()Lj$/util/Optional;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    :goto_0
    return-object p0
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
