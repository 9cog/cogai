.class public final Lbnd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbme;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Lcom/google/android/apps/miphone/aiai/actions/data/federated/ActionDatabase;

.field private final c:Lmaq;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lfmf;->a:Llph;

    .line 2
    .line 3
    const-string v1, "textClassifier(...)"

    .line 4
    .line 5
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lbnd;->a:Llph;

    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/actions/data/federated/ActionDatabase;Lmaq;)V
    .locals 1

    .line 1
    const-string v0, "actionDb"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lbnd;->b:Lcom/google/android/apps/miphone/aiai/actions/data/federated/ActionDatabase;

    .line 10
    .line 11
    iput-object p2, p0, Lbnd;->c:Lmaq;

    .line 12
    .line 13
    return-void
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
.method public final a()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lbnd;->b:Lcom/google/android/apps/miphone/aiai/actions/data/federated/ActionDatabase;

    .line 2
    .line 3
    iget-object v0, p0, Lagp;->k:Labo;

    .line 4
    .line 5
    iget-object p0, p0, Lagp;->j:Ljbg;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const-string p0, "connectionManager"

    .line 10
    .line 11
    invoke-static {p0}, Logo;->h(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    :cond_0
    invoke-virtual {p0}, Ljbg;->b()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final d(I)Lman;
    .locals 1

    .line 1
    new-instance v0, Lbnc;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lbnc;-><init>(Lbnd;I)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lbnd;->c:Lmaq;

    .line 7
    .line 8
    invoke-interface {p0, v0}, Lmaq;->b(Ljava/util/concurrent/Callable;)Lman;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string p1, "submit(...)"

    .line 13
    .line 14
    invoke-static {p0, p1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-object p0
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final e(IJJ)Lman;
    .locals 8

    .line 1
    new-instance v7, Lbnb;

    .line 2
    .line 3
    move-object v0, v7

    .line 4
    move-object v1, p0

    .line 5
    move v2, p1

    .line 6
    move-wide v3, p2

    .line 7
    move-wide v5, p4

    .line 8
    invoke-direct/range {v0 .. v6}, Lbnb;-><init>(Lbnd;IJJ)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lbnd;->c:Lmaq;

    .line 12
    .line 13
    invoke-interface {p0, v7}, Lmaq;->b(Ljava/util/concurrent/Callable;)Lman;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string p1, "submit(...)"

    .line 18
    .line 19
    invoke-static {p0, p1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-object p0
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public final synthetic f()Lj$/util/Optional;
    .locals 0

    .line 1
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final i(I)Z
    .locals 0

    .line 1
    invoke-static {p1}, La;->j(I)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
