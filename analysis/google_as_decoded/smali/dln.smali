.class final Ldln;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ldkq;


# instance fields
.field final synthetic a:Ldlo;

.field private final b:Ldiv;


# direct methods
.method public constructor <init>(Ldlo;Ldiv;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldln;->a:Ldlo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Ldln;->b:Ldiv;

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
.method public final ad(Lchu;)V
    .locals 3

    .line 1
    iget-object p1, p0, Ldln;->a:Ldlo;

    .line 2
    .line 3
    iget-object p1, p1, Ldlo;->k:Lj$/util/Optional;

    .line 4
    .line 5
    iget-object v0, p0, Ldln;->b:Ldiv;

    .line 6
    .line 7
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v0}, Lj$/util/Optional;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    sget-object p0, Ldlo;->a:Llph;

    .line 18
    .line 19
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Llpe;

    .line 24
    .line 25
    const/16 p1, 0x1e

    .line 26
    .line 27
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 28
    .line 29
    invoke-interface {p0, p1, v0}, Llpe;->g(ILjava/util/concurrent/TimeUnit;)Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Llpe;

    .line 34
    .line 35
    const-string p1, "lastCaptionUpdated"

    .line 36
    .line 37
    const/16 v0, 0x2a9

    .line 38
    .line 39
    const-string v1, "com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$VisibilityHistoryObserver"

    .line 40
    .line 41
    const-string v2, "CaptionsUserInterfaceManagerImpl.java"

    .line 42
    .line 43
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Llpe;

    .line 48
    .line 49
    const-string p1, "lastCaptionUpdated(): ignoring since active overlay changed"

    .line 50
    .line 51
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    iget-object p0, p0, Ldln;->b:Ldiv;

    .line 56
    .line 57
    const/4 p1, 0x2

    .line 58
    invoke-virtual {p0, p1}, Ldiv;->i(I)V

    .line 59
    .line 60
    .line 61
    return-void
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final ae(Lchu;)V
    .locals 3

    .line 1
    iget-object p1, p0, Ldln;->a:Ldlo;

    .line 2
    .line 3
    iget-object p1, p1, Ldlo;->k:Lj$/util/Optional;

    .line 4
    .line 5
    iget-object v0, p0, Ldln;->b:Ldiv;

    .line 6
    .line 7
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v0}, Lj$/util/Optional;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    sget-object p0, Ldlo;->a:Llph;

    .line 18
    .line 19
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Llpe;

    .line 24
    .line 25
    const/16 p1, 0x1e

    .line 26
    .line 27
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 28
    .line 29
    invoke-interface {p0, p1, v0}, Llpe;->g(ILjava/util/concurrent/TimeUnit;)Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Llpe;

    .line 34
    .line 35
    const-string p1, "newCaptionAdded"

    .line 36
    .line 37
    const/16 v0, 0x29d

    .line 38
    .line 39
    const-string v1, "com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$VisibilityHistoryObserver"

    .line 40
    .line 41
    const-string v2, "CaptionsUserInterfaceManagerImpl.java"

    .line 42
    .line 43
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Llpe;

    .line 48
    .line 49
    const-string p1, "newCaptionAdded(): ignoring since active overlay changed"

    .line 50
    .line 51
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    iget-object p0, p0, Ldln;->b:Ldiv;

    .line 56
    .line 57
    const/4 p1, 0x1

    .line 58
    invoke-virtual {p0, p1}, Ldiv;->i(I)V

    .line 59
    .line 60
    .line 61
    return-void
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
