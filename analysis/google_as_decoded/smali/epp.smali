.class final Lepp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Loc;


# instance fields
.field final synthetic a:Lepq;


# direct methods
.method public constructor <init>(Lepq;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lepp;->a:Lepq;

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
.method public final a()V
    .locals 4

    .line 1
    iget-object p0, p0, Lepp;->a:Lepq;

    .line 2
    .line 3
    iget-boolean v0, p0, Lepq;->p:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lepq;->p:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lepq;->bh()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast p0, Lcom/google/android/apps/miphone/aiai/common/survey/impl/SurveyActivity;

    .line 15
    .line 16
    new-instance v1, Leqe;

    .line 17
    .line 18
    invoke-direct {v1}, Leqe;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/common/survey/impl/SurveyActivity;->q:Lept;

    .line 22
    .line 23
    check-cast v0, Lbjx;

    .line 24
    .line 25
    iget-object v0, v0, Lbjx;->d:Lbkc;

    .line 26
    .line 27
    iget-object v1, v0, Lbkc;->Y:Lneh;

    .line 28
    .line 29
    invoke-interface {v1}, Lneh;->a()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lnfx;

    .line 34
    .line 35
    new-instance v2, Lggp;

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    invoke-direct {v2, v1, v3}, Lggp;-><init>(Ljava/lang/Object;[B)V

    .line 39
    .line 40
    .line 41
    iget-object v0, v0, Lbkc;->a:Lneh;

    .line 42
    .line 43
    invoke-interface {v0}, Lneh;->a()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/content/Context;

    .line 48
    .line 49
    new-instance v1, Leqb;

    .line 50
    .line 51
    invoke-direct {v1, v2, v0}, Leqb;-><init>(Lggp;Landroid/content/Context;)V

    .line 52
    .line 53
    .line 54
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/common/survey/impl/SurveyActivity;->r:Lepu;

    .line 55
    .line 56
    :cond_0
    return-void
    .line 57
    .line 58
    .line 59
.end method
