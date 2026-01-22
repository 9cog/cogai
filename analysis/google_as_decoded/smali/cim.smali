.class final Lcim;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field private final synthetic a:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcim;->a:I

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
    .locals 7

    .line 1
    iget p0, p0, Lcim;->a:I

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcin;->a:Llph;

    .line 6
    .line 7
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v3, "onFailure"

    .line 12
    .line 13
    const/16 v4, 0xd1

    .line 14
    .line 15
    const-string v1, "updateAndLogResult(): Unexpected error updating components"

    .line 16
    .line 17
    const-string v2, "com/google/android/apps/miphone/aiai/captions/components/impl/ComponentsManagerImpl$4"

    .line 18
    .line 19
    const-string v5, "ComponentsManagerImpl.java"

    .line 20
    .line 21
    move-object v6, p1

    .line 22
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    sget-object p0, Lcin;->a:Llph;

    .line 27
    .line 28
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v3, "onFailure"

    .line 33
    .line 34
    const/16 v4, 0x139

    .line 35
    .line 36
    const-string v1, "updateComponentsForCallsAndLogResult(): Unexpected error updating components for calls"

    .line 37
    .line 38
    const-string v2, "com/google/android/apps/miphone/aiai/captions/components/impl/ComponentsManagerImpl$6"

    .line 39
    .line 40
    const-string v5, "ComponentsManagerImpl.java"

    .line 41
    .line 42
    move-object v6, p1

    .line 43
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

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

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget p0, p0, Lcim;->a:I

    .line 2
    .line 3
    const-string v0, "onSuccess"

    .line 4
    .line 5
    const-string v1, "ComponentsManagerImpl.java"

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    check-cast p1, Ljava/lang/Void;

    .line 10
    .line 11
    sget-object p0, Lcin;->a:Llph;

    .line 12
    .line 13
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Llpe;

    .line 18
    .line 19
    const-string p1, "com/google/android/apps/miphone/aiai/captions/components/impl/ComponentsManagerImpl$4"

    .line 20
    .line 21
    const/16 v2, 0xcc

    .line 22
    .line 23
    invoke-interface {p0, p1, v0, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Llpe;

    .line 28
    .line 29
    const-string p1, "updateAndLogResult(): updated components"

    .line 30
    .line 31
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    check-cast p1, Ljava/lang/Void;

    .line 36
    .line 37
    sget-object p0, Lcin;->a:Llph;

    .line 38
    .line 39
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Llpe;

    .line 44
    .line 45
    const-string p1, "com/google/android/apps/miphone/aiai/captions/components/impl/ComponentsManagerImpl$6"

    .line 46
    .line 47
    const/16 v2, 0x133

    .line 48
    .line 49
    invoke-interface {p0, p1, v0, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Llpe;

    .line 54
    .line 55
    const-string p1, "updateComponentsForCallsAndLogResult(): updated components for calls"

    .line 56
    .line 57
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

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
