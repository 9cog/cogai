.class public final synthetic Lcxt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcxv;

.field public final synthetic b:Lcxl;


# direct methods
.method public synthetic constructor <init>(Lcxv;Lcxl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcxt;->a:Lcxv;

    .line 5
    .line 6
    iput-object p2, p0, Lcxt;->b:Lcxl;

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
.method public final run()V
    .locals 5

    .line 1
    sget-object v0, Lcxv;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "resumeSession"

    .line 10
    .line 11
    const/16 v2, 0xb8

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl"

    .line 14
    .line 15
    const-string v4, "SessionServiceBinderImpl.java"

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
    iget-object v1, p0, Lcxt;->b:Lcxl;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v2, 0x0

    .line 30
    :goto_0
    const-string v3, "SessionServiceBinder::resumeSession()...Handling needed: %s"

    .line 31
    .line 32
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v0, v3, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    if-nez v1, :cond_1

    .line 40
    .line 41
    return-void

    .line 42
    :cond_1
    iget-object p0, p0, Lcxt;->a:Lcxv;

    .line 43
    .line 44
    iget v0, v1, Lcxl;->a:I

    .line 45
    .line 46
    iget-object v2, p0, Lcxv;->e:Ldhw;

    .line 47
    .line 48
    invoke-interface {v2, v0}, Ldhw;->g(I)V

    .line 49
    .line 50
    .line 51
    iget-object v0, v1, Lcxl;->b:Lchv;

    .line 52
    .line 53
    iget-object p0, p0, Lcxv;->d:Ldca;

    .line 54
    .line 55
    invoke-interface {p0, v0}, Ldca;->b(Lchv;)V

    .line 56
    .line 57
    .line 58
    return-void
    .line 59
.end method
