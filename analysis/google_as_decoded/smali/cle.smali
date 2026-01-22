.class public final synthetic Lcle;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcle;->a:Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 5

    .line 1
    check-cast p1, Ljava/util/Set;

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->a:Llph;

    .line 4
    .line 5
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Llpe;

    .line 10
    .line 11
    const-string v1, "initialize"

    .line 12
    .line 13
    const/16 v2, 0x91

    .line 14
    .line 15
    const-string v3, "com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer"

    .line 16
    .line 17
    const-string v4, "CaptionsAppInitializer.java"

    .line 18
    .line 19
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Llpe;

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/Set;->toArray()[Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const-string v2, "initialize(): check availability of mandatory languages models: %s."

    .line 30
    .line 31
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcle;->a:Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;

    .line 35
    .line 36
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->c:Lcrf;

    .line 37
    .line 38
    invoke-interface {p0, p1}, Lcrf;->a(Ljava/util/Set;)Lman;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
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
