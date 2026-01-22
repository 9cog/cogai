.class public final synthetic Lcti;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field public final synthetic a:Lmbc;


# direct methods
.method public synthetic constructor <init>(Lmbc;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcti;->a:Lmbc;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    sget-object v0, Lctl;->a:Llph;

    .line 4
    .line 5
    iget-object p0, p0, Lcti;->a:Lmbc;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    sget-object v0, Lctl;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v3, "releaseSuperpacksResources"

    .line 16
    .line 17
    const/16 v4, 0xc5

    .line 18
    .line 19
    const-string v1, "releaseSuperpacksResources(): failed to release resources"

    .line 20
    .line 21
    const-string v2, "com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsSuperpacksHandler"

    .line 22
    .line 23
    const-string v5, "CaptionsSuperpacksHandler.java"

    .line 24
    .line 25
    move-object v6, p1

    .line 26
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Lcrg;->i:Lcrg;

    .line 30
    .line 31
    sget-object v1, Lcre;->a:Lcre;

    .line 32
    .line 33
    invoke-static {p0, p1, v0, v1}, Lctl;->k(Lmbc;Ljava/lang/Throwable;Lcrg;Lcre;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    const/4 p1, 0x0

    .line 37
    invoke-virtual {p0, p1}, Lmbc;->d(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    sget-object p0, Locn;->a:Locn;

    .line 41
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
