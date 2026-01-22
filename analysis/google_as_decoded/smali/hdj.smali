.class final Lhdj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lnzn;


# direct methods
.method public constructor <init>(Lnzn;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lhdj;->a:Lnzn;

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
    sget-object p0, Lhdk;->a:Llph;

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
    const/16 v0, 0x3e

    .line 16
    .line 17
    const-string v1, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/VisualTaskMetricsFactoryModule$1"

    .line 18
    .line 19
    const-string v2, "VisualTaskMetricsFactoryModule.java"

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
    const-string p1, "Registering or unregistering population failed."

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
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    const-string p0, "onSuccess"

    .line 4
    .line 5
    const-string v0, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/VisualTaskMetricsFactoryModule$1"

    .line 6
    .line 7
    const-string v1, "VisualTaskMetricsFactoryModule.java"

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-lez p1, :cond_0

    .line 16
    .line 17
    sget-object p1, Lhdk;->a:Llph;

    .line 18
    .line 19
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const/16 v2, 0x31

    .line 24
    .line 25
    invoke-interface {p1, v0, p0, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Llpe;

    .line 30
    .line 31
    const-string p1, "Registering ContentCapture SimplStorage population during init"

    .line 32
    .line 33
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lheq;->jC:Lheq;

    .line 37
    .line 38
    invoke-static {p0}, Lnzn;->N(Lheq;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    sget-object p1, Lhdk;->a:Llph;

    .line 43
    .line 44
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const/16 v2, 0x36

    .line 49
    .line 50
    invoke-interface {p1, v0, p0, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Llpe;

    .line 55
    .line 56
    const-string p1, "Unregistering ContentCapture SimplStorage population during init"

    .line 57
    .line 58
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sget-object p0, Lheq;->jC:Lheq;

    .line 62
    .line 63
    invoke-static {p0}, Lnzn;->M(Lheq;)V

    .line 64
    .line 65
    .line 66
    return-void
    .line 67
    .line 68
    .line 69
.end method
