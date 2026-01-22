.class final Ldfo;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcuh;


# instance fields
.field final synthetic a:Ldfr;


# direct methods
.method public constructor <init>(Ldfr;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldfo;->a:Ldfr;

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
.method public final a(Lchu;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ldfo;->a:Ldfr;

    .line 2
    .line 3
    iget-boolean v0, v0, Ldfr;->w:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Ldfo;->a:Ldfr;

    .line 8
    .line 9
    iget-object p0, p0, Ldfr;->o:Ldft;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Ldft;->b(Lchu;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    sget-object p0, Ldfr;->a:Llph;

    .line 16
    .line 17
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llpe;

    .line 22
    .line 23
    const-string v0, "onCaptionUpdate"

    .line 24
    .line 25
    const/16 v1, 0x175

    .line 26
    .line 27
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$CallSessionCaptionsListener"

    .line 28
    .line 29
    const-string v3, "CallSessionImpl.java"

    .line 30
    .line 31
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Llpe;

    .line 36
    .line 37
    invoke-virtual {p1}, Lchu;->j()Lchq;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const-string v0, "CallSessionImpl::onCaptionUpdate(): Waiting for stream to start before handling. Caption: %s"

    .line 42
    .line 43
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-void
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

.method public final b(Lcug;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ldfo;->a:Ldfr;

    .line 2
    .line 3
    iget-boolean v0, v0, Ldfr;->w:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Ldfo;->a:Ldfr;

    .line 8
    .line 9
    iget-object p0, p0, Ldfr;->o:Ldft;

    .line 10
    .line 11
    iget-object p0, p0, Ldft;->a:Lcuh;

    .line 12
    .line 13
    invoke-interface {p0, p1}, Lcuh;->b(Lcug;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    sget-object v0, Ldfr;->a:Llph;

    .line 18
    .line 19
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Llpe;

    .line 24
    .line 25
    invoke-interface {v0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Llpe;

    .line 30
    .line 31
    const-string v0, "onError"

    .line 32
    .line 33
    const/16 v1, 0x181

    .line 34
    .line 35
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$CallSessionCaptionsListener"

    .line 36
    .line 37
    const-string v3, "CallSessionImpl.java"

    .line 38
    .line 39
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Llpe;

    .line 44
    .line 45
    iget-object p0, p0, Ldfo;->a:Ldfr;

    .line 46
    .line 47
    invoke-virtual {p0}, Ldfr;->B()Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    const-string v0, "CallSessionImpl::onError(): Error during stream start detection process. Closed: %s"

    .line 56
    .line 57
    invoke-interface {p1, v0, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    return-void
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

.method public final c(Lcui;)V
    .locals 5

    .line 1
    sget-object v0, Ldfr;->a:Llph;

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
    const/16 v1, 0x189

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$CallSessionCaptionsListener"

    .line 12
    .line 13
    const-string v3, "onSessionEvent"

    .line 14
    .line 15
    const-string v4, "CallSessionImpl.java"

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
    const-string v1, "CallSessionImpl::onSessionEvent(): Session event of type %s is reported."

    .line 24
    .line 25
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    sget-object v0, Lcui;->a:Lcui;

    .line 29
    .line 30
    if-ne p1, v0, :cond_0

    .line 31
    .line 32
    iget-object p1, p0, Ldfo;->a:Ldfr;

    .line 33
    .line 34
    iget-boolean p1, p1, Ldfr;->w:Z

    .line 35
    .line 36
    if-nez p1, :cond_0

    .line 37
    .line 38
    sget-object p1, Ldfr;->a:Llph;

    .line 39
    .line 40
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Llpe;

    .line 45
    .line 46
    const/16 v0, 0x18e

    .line 47
    .line 48
    invoke-interface {p1, v2, v3, v0, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Llpe;

    .line 53
    .line 54
    const-string v0, "CallSessionImpl::onSessionEvent(): CALL_ANSWERED is detected. Starting call session."

    .line 55
    .line 56
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Ldfo;->a:Ldfr;

    .line 60
    .line 61
    const/4 v0, 0x1

    .line 62
    iput-boolean v0, p1, Ldfr;->w:Z

    .line 63
    .line 64
    iget-object p0, p0, Ldfo;->a:Ldfr;

    .line 65
    .line 66
    invoke-virtual {p0}, Ldfr;->G()V

    .line 67
    .line 68
    .line 69
    :cond_0
    return-void
.end method
