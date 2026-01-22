.class final Lgrs;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
.method public final a(Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    sget-object p0, Lgrt;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v3, "onFailure"

    .line 8
    .line 9
    const/16 v4, 0x13a

    .line 10
    .line 11
    const-string v1, "Logging to Simple Storage failed."

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/translate/logging/impl/FALoggerImpl$1"

    .line 14
    .line 15
    const-string v5, "FALoggerImpl.java"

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
    .locals 4

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    sget-object p0, Lgrt;->a:Llph;

    .line 4
    .line 5
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "onSuccess"

    .line 10
    .line 11
    const/16 v1, 0x12b

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/translate/logging/impl/FALoggerImpl$1"

    .line 14
    .line 15
    const-string v3, "FALoggerImpl.java"

    .line 16
    .line 17
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llpe;

    .line 22
    .line 23
    const-string v0, "      Logging to Simple Storage succeeded. Data written: %b."

    .line 24
    .line 25
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    sget-object p0, Lheq;->jQ:Lheq;

    .line 35
    .line 36
    invoke-static {p0}, Lnzn;->L(Lheq;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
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
