.class final Lhdm;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lhdo;


# direct methods
.method public constructor <init>(Lhdo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lhdm;->a:Lhdo;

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
    .locals 3

    .line 1
    sget-object p0, Lhdo;->b:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Llpe;

    .line 12
    .line 13
    const-string p1, "onFailure"

    .line 14
    .line 15
    const/16 v0, 0x1ad

    .line 16
    .line 17
    const-string v1, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/VisualTaskMetricsImpl$1"

    .line 18
    .line 19
    const-string v2, "VisualTaskMetricsImpl.java"

    .line 20
    .line 21
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Llpe;

    .line 26
    .line 27
    const-string p1, "Logging to Simple Storage failed."

    .line 28
    .line 29
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void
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
    sget-object p0, Lhdo;->b:Llph;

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
    const/16 v1, 0x1a3

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/VisualTaskMetricsImpl$1"

    .line 14
    .line 15
    const-string v3, "VisualTaskMetricsImpl.java"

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
    const-string v0, "Logging to Simple Storage succeeded. Data written: %b."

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
    sget-object p0, Lheq;->jC:Lheq;

    .line 35
    .line 36
    invoke-static {p0}, Lnzn;->N(Lheq;)V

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
