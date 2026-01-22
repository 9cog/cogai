.class public final Lclh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;


# direct methods
.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lclh;->a:Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;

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
.method public final a(Ljava/lang/Throwable;)V
    .locals 8

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v4, "onFailure"

    .line 8
    .line 9
    const/16 v5, 0xa7

    .line 10
    .line 11
    const-string v2, "initialize(): error checking for languages or models availability, assuming models are not available."

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer$3"

    .line 14
    .line 15
    const-string v6, "CaptionsAppInitializer.java"

    .line 16
    .line 17
    move-object v7, p1

    .line 18
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lclh;->a:Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->d()V

    .line 24
    .line 25
    .line 26
    return-void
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

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 4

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
    if-nez p1, :cond_0

    .line 8
    .line 9
    sget-object p1, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Llpe;

    .line 16
    .line 17
    const-string v0, "onSuccess"

    .line 18
    .line 19
    const/16 v1, 0x9e

    .line 20
    .line 21
    const-string v2, "com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer$3"

    .line 22
    .line 23
    const-string v3, "CaptionsAppInitializer.java"

    .line 24
    .line 25
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Llpe;

    .line 30
    .line 31
    const-string v0, "initialize(): mandatory languages models are missing."

    .line 32
    .line 33
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lclh;->a:Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->d()V

    .line 39
    .line 40
    .line 41
    :cond_0
    iget-object p0, p0, Lclh;->a:Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;

    .line 42
    .line 43
    const/4 p1, 0x0

    .line 44
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->c(Z)V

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
