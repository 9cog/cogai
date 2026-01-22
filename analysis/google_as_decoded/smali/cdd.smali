.class final Lcdd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Z

.field final synthetic b:Lcde;


# direct methods
.method public constructor <init>(Lcde;Z)V
    .locals 0

    .line 1
    iput-boolean p2, p0, Lcdd;->a:Z

    .line 2
    .line 3
    iput-object p1, p0, Lcdd;->b:Lcde;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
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
.method public final a(Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    sget-object p0, Lcdi;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v3, "onFailure"

    .line 8
    .line 9
    const/16 v4, 0x8a

    .line 10
    .line 11
    const-string v1, "onEnabledChanged(): resource manager init failed"

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl$1$1"

    .line 14
    .line 15
    const-string v5, "ActivationManagerImpl.java"

    .line 16
    .line 17
    move-object v6, p1

    .line 18
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-boolean p1, p0, Lcdd;->a:Z

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcdd;->b:Lcde;

    .line 14
    .line 15
    iget-object p1, p1, Lcde;->a:Lcdi;

    .line 16
    .line 17
    iget-object p1, p1, Lcdi;->d:Lcji;

    .line 18
    .line 19
    invoke-interface {p1}, Lcji;->F()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, Lcdd;->b:Lcde;

    .line 26
    .line 27
    iget-object p1, p1, Lcde;->a:Lcdi;

    .line 28
    .line 29
    iget-object p1, p1, Lcdi;->b:Landroid/view/accessibility/CaptioningManager;

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/view/accessibility/CaptioningManager;->isSystemAudioCaptioningEnabled()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_0

    .line 36
    .line 37
    iget-object p0, p0, Lcdd;->b:Lcde;

    .line 38
    .line 39
    new-instance p1, Lcda;

    .line 40
    .line 41
    iget-object p0, p0, Lcde;->a:Lcdi;

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-direct {p1, p0, v0}, Lcda;-><init>(Lcdi;I)V

    .line 45
    .line 46
    .line 47
    invoke-static {p1}, Ldor;->a(Ljava/lang/Runnable;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    return-void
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
