.class public final Ldjf;
.super Ldit;
.source "PG"

# interfaces
.implements Ldjy;
.implements Lcxc;
.implements Lcrc;
.implements Lclw;


# static fields
.field public static final B:Llph;


# instance fields
.field C:Landroid/support/v7/widget/RecyclerView;

.field public final D:Z

.field public final E:I

.field public final F:Lj$/util/Optional;

.field public G:Ldmf;

.field private I:Llg;

.field private J:Landroid/support/v7/widget/LinearLayoutManager;

.field private final K:Ljava/util/function/Supplier;

.field private final L:Ldjl;

.field private final M:Ldjp;

.field private final N:Lj$/util/Optional;

.field private final O:Ljava/util/concurrent/atomic/AtomicReference;

.field private P:Lj$/util/Optional;

.field private Q:Lj$/util/Optional;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldjf;->B:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>(Landroid/content/Context;Lcji;Ldkd;Ldkr;Ldhx;Lftc;Lnzn;Ldjq;Ldki;Ldin;Ldjl;ZLj$/util/Optional;Lj$/util/Optional;Ljava/util/function/Supplier;Lj$/util/Optional;Lmar;Lcnt;ILcpc;)V
    .locals 16

    move-object/from16 v14, p0

    move-object/from16 v15, p11

    move/from16 v13, p12

    const/4 v0, 0x1

    if-eq v0, v13, :cond_0

    const/4 v0, 0x3

    goto :goto_0

    :cond_0
    const/4 v0, 0x4

    :goto_0
    move v1, v0

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p17

    move-object/from16 v12, p18

    move-object/from16 v13, p20

    .line 1
    invoke-direct/range {v0 .. v13}, Ldit;-><init>(ILandroid/content/Context;Lcji;Ldkd;Ldkr;Lftc;Lnzn;Ldiv;Ldki;Ldin;Lmar;Lcnt;Lcpc;)V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 2
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, v14, Ldjf;->O:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v0

    iput-object v0, v14, Ldjf;->P:Lj$/util/Optional;

    .line 4
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v0

    iput-object v0, v14, Ldjf;->Q:Lj$/util/Optional;

    iput-object v15, v14, Ldjf;->L:Ldjl;

    move/from16 v0, p12

    iput-boolean v0, v14, Ldjf;->D:Z

    move-object/from16 v0, p13

    iput-object v0, v14, Ldjf;->F:Lj$/util/Optional;

    move-object/from16 v0, p15

    iput-object v0, v14, Ldjf;->K:Ljava/util/function/Supplier;

    new-instance v0, Ldjp;

    move-object/from16 v1, p1

    move-object/from16 v2, p5

    .line 5
    invoke-direct {v0, v1, v15, v2}, Ldjp;-><init>(Landroid/content/Context;Ldjl;Ldhx;)V

    iput-object v0, v14, Ldjf;->M:Ldjp;

    move-object/from16 v0, p16

    iput-object v0, v14, Ldjf;->P:Lj$/util/Optional;

    move-object/from16 v0, p14

    iput-object v0, v14, Ldjf;->N:Lj$/util/Optional;

    move/from16 v0, p19

    iput v0, v14, Ldjf;->E:I

    return-void
.end method

.method private final an(Ljava/util/List;)V
    .locals 3

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Llmc;

    .line 3
    .line 4
    iget v0, v0, Llmc;->c:I

    .line 5
    .line 6
    if-gtz v0, :cond_0

    .line 7
    .line 8
    sget-object p0, Ldjf;->B:Llph;

    .line 9
    .line 10
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Llpe;

    .line 15
    .line 16
    const-string p1, "maybeGeneratePredictions"

    .line 17
    .line 18
    const/16 v0, 0x25c

    .line 19
    .line 20
    const-string v1, "com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner"

    .line 21
    .line 22
    const-string v2, "CallCaptionOverlayLifecycleOwner.java"

    .line 23
    .line 24
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Llpe;

    .line 29
    .line 30
    const-string p1, "CallCaptionOverlayLifecycleOwner::maybeGeneratePredictions(): needs at least one caption to based predictions upon."

    .line 31
    .line 32
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    iget-object v0, p0, Ldjf;->Q:Lj$/util/Optional;

    .line 37
    .line 38
    new-instance v1, Ldjc;

    .line 39
    .line 40
    invoke-direct {v1, p0, p1}, Ldjc;-><init>(Ldjf;Ljava/util/List;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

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

.method private final ao(Ljava/util/Locale;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ldjf;->O:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p1}, Ldjf;->ap(Ljava/util/Locale;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object p0, p0, Ldjf;->F:Lj$/util/Optional;

    .line 17
    .line 18
    new-instance v0, Ldiy;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-direct {v0, p1, v1}, Ldiy;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 25
    .line 26
    .line 27
    return-void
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

.method private final ap(Ljava/util/Locale;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ldjf;->P:Lj$/util/Optional;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ldjf;->Q:Lj$/util/Optional;

    .line 10
    .line 11
    new-instance v1, Ldix;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-direct {v1, v2}, Ldix;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Ldjf;->P:Lj$/util/Optional;

    .line 21
    .line 22
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lnzn;

    .line 27
    .line 28
    iget-object v1, v0, Lnzn;->b:Ljava/lang/Object;

    .line 29
    .line 30
    iget-object v2, v0, Lnzn;->a:Ljava/lang/Object;

    .line 31
    .line 32
    iget-object v0, v0, Lnzn;->c:Ljava/lang/Object;

    .line 33
    .line 34
    new-instance v3, Ldfc;

    .line 35
    .line 36
    check-cast v0, Landroid/content/Context;

    .line 37
    .line 38
    invoke-direct {v3, v0, v2, v1, p1}, Ldfc;-><init>(Landroid/content/Context;Lmaq;Lcrk;Ljava/util/Locale;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v3}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, Ldjf;->Q:Lj$/util/Optional;

    .line 46
    .line 47
    new-instance p0, Ldix;

    .line 48
    .line 49
    const/4 v0, 0x2

    .line 50
    invoke-direct {p0, v0}, Ldix;-><init>(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_0
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iput-object p1, p0, Ldjf;->Q:Lj$/util/Optional;

    .line 62
    .line 63
    return-void
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method


# virtual methods
.method protected final A()Lj$/util/Optional;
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

.method protected final B()Lj$/util/Optional;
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

.method protected final C()Lj$/util/Optional;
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

.method protected final D()Lj$/util/Optional;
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

.method public final G()V
    .locals 3

    .line 1
    iget-object v0, p0, Ldjf;->L:Ldjl;

    .line 2
    .line 3
    invoke-virtual {v0}, Ldjl;->b()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    if-gez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, p0, Ldjf;->H:Landroid/content/Context;

    .line 13
    .line 14
    new-instance v2, Ldje;

    .line 15
    .line 16
    invoke-direct {v2, v1}, Ldje;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    iput-object v2, p0, Ldjf;->I:Llg;

    .line 20
    .line 21
    iput v0, v2, Llg;->a:I

    .line 22
    .line 23
    iget-object p0, p0, Ldjf;->J:Landroid/support/v7/widget/LinearLayoutManager;

    .line 24
    .line 25
    invoke-virtual {p0, v2}, Lkw;->aV(Llg;)V

    .line 26
    .line 27
    .line 28
    return-void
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

.method public final H()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ldjf;->D:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Ldjf;->F:Lj$/util/Optional;

    .line 6
    .line 7
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-super {p0}, Ldit;->H()V

    .line 15
    .line 16
    .line 17
    return-void
    .line 18
.end method

.method protected final K()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ldjf;->D:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Ldjf;->F:Lj$/util/Optional;

    .line 6
    .line 7
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p0, v0}, Ldjf;->al(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
    .line 18
.end method

.method public final L()V
    .locals 5

    .line 1
    invoke-super {p0}, Ldit;->L()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ldjf;->B:Llph;

    .line 5
    .line 6
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Llpe;

    .line 11
    .line 12
    const-string v1, "onCreate"

    .line 13
    .line 14
    const/16 v2, 0x8a

    .line 15
    .line 16
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner"

    .line 17
    .line 18
    const-string v4, "CallCaptionOverlayLifecycleOwner.java"

    .line 19
    .line 20
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Llpe;

    .line 25
    .line 26
    const-string v1, "CallCaptionOverlayLifecycleOwner::onCreate()"

    .line 27
    .line 28
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 32
    .line 33
    const v1, 0x7f0a00a6

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Landroid/support/v7/widget/RecyclerView;

    .line 41
    .line 42
    iput-object v0, p0, Ldjf;->C:Landroid/support/v7/widget/RecyclerView;

    .line 43
    .line 44
    iget-object v1, p0, Ldjf;->L:Ldjl;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/support/v7/widget/RecyclerView;->U(Lkp;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Ldjf;->C:Landroid/support/v7/widget/RecyclerView;

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    iput-boolean v1, v0, Landroid/support/v7/widget/RecyclerView;->t:Z

    .line 53
    .line 54
    invoke-virtual {v0}, Landroid/support/v7/widget/RecyclerView;->am()V

    .line 55
    .line 56
    .line 57
    new-instance v0, Landroid/support/v7/widget/LinearLayoutManager;

    .line 58
    .line 59
    invoke-direct {v0}, Landroid/support/v7/widget/LinearLayoutManager;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, Ldjf;->J:Landroid/support/v7/widget/LinearLayoutManager;

    .line 63
    .line 64
    iget-boolean v1, p0, Ldjf;->D:Z

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroid/support/v7/widget/LinearLayoutManager;->r(Z)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Ldjf;->C:Landroid/support/v7/widget/RecyclerView;

    .line 70
    .line 71
    iget-object v1, p0, Ldjf;->J:Landroid/support/v7/widget/LinearLayoutManager;

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/support/v7/widget/RecyclerView;->V(Lkw;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Ldjf;->C:Landroid/support/v7/widget/RecyclerView;

    .line 77
    .line 78
    new-instance v1, Ldjd;

    .line 79
    .line 80
    invoke-direct {v1, p0}, Ldjd;-><init>(Ldjf;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Landroid/support/v7/widget/RecyclerView;->q(Lky;)V

    .line 84
    .line 85
    .line 86
    new-instance v0, Ldmf;

    .line 87
    .line 88
    iget-object v1, p0, Ldit;->l:Landroid/view/WindowManager;

    .line 89
    .line 90
    iget-object v2, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 91
    .line 92
    invoke-direct {v0, v1, v2}, Ldmf;-><init>(Landroid/view/WindowManager;Landroid/view/View;)V

    .line 93
    .line 94
    .line 95
    iput-object v0, p0, Ldjf;->G:Ldmf;

    .line 96
    .line 97
    new-instance v0, Ldix;

    .line 98
    .line 99
    const/4 v1, 0x3

    .line 100
    invoke-direct {v0, v1}, Ldix;-><init>(I)V

    .line 101
    .line 102
    .line 103
    iget-object v1, p0, Ldjf;->F:Lj$/util/Optional;

    .line 104
    .line 105
    invoke-virtual {v1, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 106
    .line 107
    .line 108
    iget-boolean v0, p0, Ldjf;->D:Z

    .line 109
    .line 110
    if-eqz v0, :cond_0

    .line 111
    .line 112
    iget-object v0, p0, Ldjf;->F:Lj$/util/Optional;

    .line 113
    .line 114
    new-instance v1, Ldiy;

    .line 115
    .line 116
    const/4 v2, 0x0

    .line 117
    invoke-direct {v1, p0, v2}, Ldiy;-><init>(Ljava/lang/Object;I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 121
    .line 122
    .line 123
    iget-object v0, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 124
    .line 125
    new-instance v1, Ldiz;

    .line 126
    .line 127
    invoke-direct {v1, p0}, Ldiz;-><init>(Ldjf;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 131
    .line 132
    .line 133
    iget-object v0, p0, Ldjf;->N:Lj$/util/Optional;

    .line 134
    .line 135
    new-instance v1, Ldiy;

    .line 136
    .line 137
    const/4 v2, 0x2

    .line 138
    invoke-direct {v1, p0, v2}, Ldiy;-><init>(Ljava/lang/Object;I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 142
    .line 143
    .line 144
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 145
    .line 146
    invoke-direct {p0, v0}, Ldjf;->ap(Ljava/util/Locale;)V

    .line 147
    .line 148
    .line 149
    :cond_0
    return-void
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method protected final V()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ldjf;->F:Lj$/util/Optional;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj$/util/Optional;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Ldit;->g:Ldki;

    .line 10
    .line 11
    invoke-interface {p0}, Ldki;->u()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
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

.method public final W(I)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Ldit;->W(I)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Ldjf;->B:Llph;

    .line 5
    .line 6
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Llpe;

    .line 11
    .line 12
    const-string v0, "onDestroy"

    .line 13
    .line 14
    const/16 v1, 0xd5

    .line 15
    .line 16
    const-string v2, "com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner"

    .line 17
    .line 18
    const-string v3, "CallCaptionOverlayLifecycleOwner.java"

    .line 19
    .line 20
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Llpe;

    .line 25
    .line 26
    const-string v0, "CallCaptionOverlayLifecycleOwner::onDestroy()"

    .line 27
    .line 28
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance p1, Ldix;

    .line 32
    .line 33
    const/16 v0, 0x8

    .line 34
    .line 35
    invoke-direct {p1, v0}, Ldix;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Ldjf;->F:Lj$/util/Optional;

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 41
    .line 42
    .line 43
    return-void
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

.method protected final X()V
    .locals 0

    .line 1
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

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

.method public final Z(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Ldjf;->C:Landroid/support/v7/widget/RecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/support/v7/widget/RecyclerView;->setBackgroundColor(I)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ldja;

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    invoke-direct {v0, p1, v1}, Ldja;-><init>(II)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Ldjf;->F:Lj$/util/Optional;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 15
    .line 16
    .line 17
    return-void
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final synthetic a()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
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

.method public final synthetic aY(Llgy;)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final aa(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Ldjf;->L:Ldjl;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iput p1, v0, Ldjl;->g:I

    .line 6
    .line 7
    invoke-virtual {v0}, Lkp;->o()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object p0, p0, Ldjf;->F:Lj$/util/Optional;

    .line 11
    .line 12
    new-instance v0, Ldja;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, p1, v1}, Ldja;-><init>(II)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final ab(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Ldjf;->L:Ldjl;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iput p1, v0, Ldjl;->h:F

    .line 6
    .line 7
    invoke-virtual {v0}, Lkp;->o()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Ldit;->o:Landroid/widget/TextView;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1, p1}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Ldjf;->F:Lj$/util/Optional;

    .line 17
    .line 18
    new-instance v0, Ldiw;

    .line 19
    .line 20
    invoke-direct {v0, p1}, Ldiw;-><init>(F)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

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

.method public final ac(Landroid/graphics/Typeface;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ldjf;->L:Ldjl;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iput-object p1, v0, Ldjl;->f:Landroid/graphics/Typeface;

    .line 6
    .line 7
    invoke-virtual {v0}, Lkp;->o()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object p0, p0, Ldjf;->F:Lj$/util/Optional;

    .line 11
    .line 12
    new-instance v0, Ldiy;

    .line 13
    .line 14
    const/4 v1, 0x3

    .line 15
    invoke-direct {v0, p1, v1}, Ldiy;-><init>(Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final ad(Lchu;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lchu;->j()Lchq;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lchq;->a()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Lhgz;->aa(Z)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Ldjf;->M:Ldjp;

    .line 13
    .line 14
    invoke-virtual {p1}, Lchu;->j()Lchq;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    sget-object v2, Lchq;->a:Lchq;

    .line 19
    .line 20
    if-ne v1, v2, :cond_0

    .line 21
    .line 22
    move-object v1, p1

    .line 23
    check-cast v1, Lchp;

    .line 24
    .line 25
    iget-object v2, v0, Ldjp;->c:Ljava/util/ArrayDeque;

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->removeLast()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Ldjo;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Ldjp;->b(Lchu;)Lchu;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    iget v2, v2, Ldjo;->b:I

    .line 38
    .line 39
    invoke-virtual {v0, v1, v2}, Ldjp;->h(Lchp;I)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move-object v3, p1

    .line 44
    :goto_0
    const/4 v1, 0x0

    .line 45
    invoke-virtual {v0, v3, v1}, Ldjp;->c(Lchu;Z)Ldjh;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    iget-object v0, v0, Ldjp;->b:Ldjl;

    .line 50
    .line 51
    invoke-virtual {v0}, Ldjl;->b()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    add-int/lit8 v2, v2, -0x1

    .line 56
    .line 57
    invoke-virtual {v0, v2, v1}, Ldjl;->v(ILdjh;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Ldjf;->G()V

    .line 61
    .line 62
    .line 63
    invoke-static {p1}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-direct {p0, p1}, Ldjf;->an(Ljava/util/List;)V

    .line 68
    .line 69
    .line 70
    return-void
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public final ae(Lchu;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ldjf;->M:Ldjp;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ldjp;->g(Lchu;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ldjf;->G()V

    .line 7
    .line 8
    .line 9
    invoke-static {p1}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {p0, p1}, Ldjf;->an(Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    return-void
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

.method public final af()V
    .locals 4

    .line 1
    invoke-super {p0}, Ldit;->af()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Ldjf;->B:Llph;

    .line 5
    .line 6
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Llpe;

    .line 11
    .line 12
    const-string v0, "onPause"

    .line 13
    .line 14
    const/16 v1, 0xfd

    .line 15
    .line 16
    const-string v2, "com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner"

    .line 17
    .line 18
    const-string v3, "CallCaptionOverlayLifecycleOwner.java"

    .line 19
    .line 20
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Llpe;

    .line 25
    .line 26
    const-string v0, "CallCaptionOverlayLifecycleOwner::onPause()"

    .line 27
    .line 28
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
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

.method public final ag()V
    .locals 5

    .line 1
    invoke-super {p0}, Ldit;->ag()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ldjf;->B:Llph;

    .line 5
    .line 6
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Llpe;

    .line 11
    .line 12
    const-string v1, "onResume"

    .line 13
    .line 14
    const/16 v2, 0xe2

    .line 15
    .line 16
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner"

    .line 17
    .line 18
    const-string v4, "CallCaptionOverlayLifecycleOwner.java"

    .line 19
    .line 20
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Llpe;

    .line 25
    .line 26
    const-string v1, "CallCaptionOverlayLifecycleOwner::onResume()"

    .line 27
    .line 28
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Ldjf;->M:Ldjp;

    .line 32
    .line 33
    iget-object v1, v0, Ldjp;->b:Ldjl;

    .line 34
    .line 35
    invoke-virtual {v1}, Ldjl;->b()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_0

    .line 40
    .line 41
    iget-object v3, v1, Ldjl;->d:Ljava/util/List;

    .line 42
    .line 43
    invoke-interface {v3}, Ljava/util/List;->clear()V

    .line 44
    .line 45
    .line 46
    iget-object v3, v1, Ldjl;->e:Ljava/util/Map;

    .line 47
    .line 48
    invoke-interface {v3}, Ljava/util/Map;->clear()V

    .line 49
    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    invoke-virtual {v1, v3, v2}, Lkp;->r(II)V

    .line 53
    .line 54
    .line 55
    :cond_0
    const/4 v1, 0x1

    .line 56
    iput v1, v0, Ldjp;->f:I

    .line 57
    .line 58
    iput-boolean v1, v0, Ldjp;->d:Z

    .line 59
    .line 60
    iget-object v0, p0, Ldjf;->M:Ldjp;

    .line 61
    .line 62
    iget-boolean v2, p0, Ldjf;->D:Z

    .line 63
    .line 64
    if-eq v1, v2, :cond_1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    const/4 v1, 0x2

    .line 68
    :goto_0
    iput v1, v0, Ldjp;->e:I

    .line 69
    .line 70
    iget-object v0, p0, Ldit;->g:Ldki;

    .line 71
    .line 72
    invoke-interface {v0}, Ldki;->x()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_2

    .line 77
    .line 78
    iget-object v0, p0, Ldjf;->M:Ldjp;

    .line 79
    .line 80
    invoke-static {}, Ldjh;->a()Ldjg;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    iget-object v2, v0, Ldjp;->a:Landroid/content/Context;

    .line 85
    .line 86
    const v3, 0x7f1300a1

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v0, v2}, Ldjp;->a(Ljava/lang/String;)Landroid/text/SpannableStringBuilder;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    iput-object v2, v1, Ldjg;->a:Ljava/lang/CharSequence;

    .line 98
    .line 99
    const/16 v2, 0x11

    .line 100
    .line 101
    invoke-virtual {v1, v2}, Ldjg;->d(I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1}, Ldjg;->a()Ldjh;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    iget-object v0, v0, Ldjp;->b:Ldjl;

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ldjl;->f(Ldjh;)I

    .line 111
    .line 112
    .line 113
    :cond_2
    iget-object v0, p0, Ldjf;->M:Ldjp;

    .line 114
    .line 115
    iget-object p0, p0, Ldit;->f:Ldkr;

    .line 116
    .line 117
    invoke-interface {p0}, Ldkr;->a()Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    new-instance v1, Ldjn;

    .line 122
    .line 123
    invoke-direct {v1, v0}, Ldjn;-><init>(Ldjp;)V

    .line 124
    .line 125
    .line 126
    invoke-static {p0, v1}, Lj$/util/Collection$-EL;->forEach(Ljava/util/Collection;Ljava/util/function/Consumer;)V

    .line 127
    .line 128
    .line 129
    return-void
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method public final ah()V
    .locals 4

    .line 1
    invoke-super {p0}, Ldit;->ah()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Ldjf;->B:Llph;

    .line 5
    .line 6
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Llpe;

    .line 11
    .line 12
    const-string v0, "onStart"

    .line 13
    .line 14
    const/16 v1, 0xdc

    .line 15
    .line 16
    const-string v2, "com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner"

    .line 17
    .line 18
    const-string v3, "CallCaptionOverlayLifecycleOwner.java"

    .line 19
    .line 20
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Llpe;

    .line 25
    .line 26
    const-string v0, "CallCaptionOverlayLifecycleOwner::onStart()"

    .line 27
    .line 28
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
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

.method public final ai()V
    .locals 4

    .line 1
    invoke-super {p0}, Ldit;->ai()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Ldjf;->B:Llph;

    .line 5
    .line 6
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Llpe;

    .line 11
    .line 12
    const-string v0, "onStop"

    .line 13
    .line 14
    const/16 v1, 0x103

    .line 15
    .line 16
    const-string v2, "com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner"

    .line 17
    .line 18
    const-string v3, "CallCaptionOverlayLifecycleOwner.java"

    .line 19
    .line 20
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Llpe;

    .line 25
    .line 26
    const-string v0, "CallCaptionOverlayLifecycleOwner::onStop()"

    .line 27
    .line 28
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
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

.method public final aj()V
    .locals 2

    .line 1
    new-instance v0, Ldix;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, Ldix;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Ldjf;->F:Lj$/util/Optional;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 10
    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final ak(Ljava/util/List;)V
    .locals 1

    .line 1
    new-instance v0, Ldjb;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Ldjb;-><init>(Ldjf;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Ldor;->a(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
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

.method public final al(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Ldjf;->G:Ldmf;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ldmf;->a(I)V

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

.method public final synthetic c(Z)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final d(Ljava/util/Locale;)V
    .locals 4

    .line 1
    sget-object p0, Ldjf;->B:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Llpe;

    .line 8
    .line 9
    const-string v0, "onDestinationLanguageChanged"

    .line 10
    .line 11
    const/16 v1, 0x22f

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner"

    .line 14
    .line 15
    const-string v3, "CallCaptionOverlayLifecycleOwner.java"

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
    const-string v0, "onDestinationLanguageChanged(): destinationLanguage %s"

    .line 24
    .line 25
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void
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

.method public final e()V
    .locals 2

    .line 1
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ldkd;->c(Z)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, Ldit;->Q(Ldkp;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Ldit;->K()V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Ldjf;->K:Ljava/util/function/Supplier;

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Lj$/util/Optional;

    .line 21
    .line 22
    new-instance v0, Ldix;

    .line 23
    .line 24
    const/4 v1, 0x6

    .line 25
    invoke-direct {v0, v1}, Ldix;-><init>(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 29
    .line 30
    .line 31
    return-void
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

.method public final f()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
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

.method public final g()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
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

.method public final h()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Ldit;->E()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ldit;->P()V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Ldjf;->K:Ljava/util/function/Supplier;

    .line 8
    .line 9
    invoke-interface {p0}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lj$/util/Optional;

    .line 14
    .line 15
    new-instance v0, Ldix;

    .line 16
    .line 17
    const/4 v1, 0x7

    .line 18
    invoke-direct {v0, v1}, Ldix;-><init>(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 22
    .line 23
    .line 24
    return-void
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

.method public final synthetic i()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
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

.method public final j(Ljava/util/Locale;)V
    .locals 5

    .line 1
    sget-object v0, Ldjf;->B:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onUserSelectedAudioLanguageChanged"

    .line 10
    .line 11
    const/16 v2, 0x216

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner"

    .line 14
    .line 15
    const-string v4, "CallCaptionOverlayLifecycleOwner.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "onUserSelectedAudioLanguageChanged(): activeAudioLanguage %s"

    .line 24
    .line 25
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0, p1}, Ldjf;->ao(Ljava/util/Locale;)V

    .line 29
    .line 30
    .line 31
    return-void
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

.method public final k(Lj$/util/Optional;Ldzi;)V
    .locals 5

    .line 1
    sget-object v0, Ldjf;->B:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onDetectedAudioLanguageChanged"

    .line 10
    .line 11
    const/16 v2, 0x221

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner"

    .line 14
    .line 15
    const-string v4, "CallCaptionOverlayLifecycleOwner.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "OverlayLifecycleOwner::onDetectedAudioLanguageChanged(): Detected: %s, switch %s"

    .line 24
    .line 25
    invoke-interface {v0, v1, p1, p2}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Lj$/util/Optional;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    sget-object v0, Ldzi;->b:Ldzi;

    .line 36
    .line 37
    if-eq p2, v0, :cond_2

    .line 38
    .line 39
    sget-object v0, Ldzi;->f:Ldzi;

    .line 40
    .line 41
    if-ne p2, v0, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    :goto_0
    return-void

    .line 45
    :cond_2
    :goto_1
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Ljava/util/Locale;

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ldjf;->ao(Ljava/util/Locale;)V

    .line 52
    .line 53
    .line 54
    return-void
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
.end method

.method public final l(Lchq;Lj$/time/Instant;I)V
    .locals 4

    .line 1
    iget-object v0, p0, Ldjf;->L:Ldjl;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Ldjl;->l(Lchq;Lj$/time/Instant;I)V

    .line 4
    .line 5
    .line 6
    sget-object p2, Lchq;->d:Lchq;

    .line 7
    .line 8
    if-ne p1, p2, :cond_4

    .line 9
    .line 10
    iget-object p1, p0, Ldjf;->F:Lj$/util/Optional;

    .line 11
    .line 12
    new-instance p2, Ldja;

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-direct {p2, p3, v0}, Ldja;-><init>(II)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 19
    .line 20
    .line 21
    const/16 p1, 0x64

    .line 22
    .line 23
    if-ne p3, p1, :cond_2

    .line 24
    .line 25
    iget-object p2, p0, Ldjf;->Q:Lj$/util/Optional;

    .line 26
    .line 27
    invoke-virtual {p2}, Lj$/util/Optional;->isPresent()Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    iget-object p2, p0, Ldjf;->Q:Lj$/util/Optional;

    .line 34
    .line 35
    invoke-virtual {p2}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    check-cast p2, Ldfc;

    .line 40
    .line 41
    invoke-virtual {p2}, Ldfc;->e()Z

    .line 42
    .line 43
    .line 44
    move-result p3

    .line 45
    if-nez p3, :cond_0

    .line 46
    .line 47
    sget-object p2, Ldfc;->a:Llph;

    .line 48
    .line 49
    invoke-virtual {p2}, Llns;->g()Lloq;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    check-cast p2, Llpe;

    .line 54
    .line 55
    const-string p3, "getSmartReplySuggestionsAfterSystemMessage"

    .line 56
    .line 57
    const/16 v1, 0xcf

    .line 58
    .line 59
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/predictions/tclibimpl/PredictionsManagerImpl"

    .line 60
    .line 61
    const-string v3, "PredictionsManagerImpl.java"

    .line 62
    .line 63
    invoke-interface {p2, v2, p3, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    check-cast p2, Llpe;

    .line 68
    .line 69
    const-string p3, "PredictionsManagerImpl failed to initialize."

    .line 70
    .line 71
    invoke-interface {p2, p3}, Llpe;->s(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    sget p2, Llgq;->d:I

    .line 75
    .line 76
    sget-object p2, Llmc;->a:Llgq;

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    iget-object p3, p2, Ldfc;->c:Landroid/content/Context;

    .line 80
    .line 81
    iget-object p2, p2, Ldfc;->f:Ljava/util/Locale;

    .line 82
    .line 83
    invoke-static {p3, p2}, Lws;->s(Landroid/content/Context;Ljava/util/Locale;)Landroid/content/res/Resources;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    const p3, 0x7f030002

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-static {p2}, Llgq;->l([Ljava/lang/Object;)Llgq;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    :goto_0
    invoke-virtual {p0, p2}, Ldjf;->ak(Ljava/util/List;)V

    .line 99
    .line 100
    .line 101
    :cond_1
    move p3, p1

    .line 102
    :cond_2
    iget-object p2, p0, Ldit;->g:Ldki;

    .line 103
    .line 104
    iget-object p0, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 105
    .line 106
    if-ne p3, p1, :cond_3

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_3
    const/4 v0, 0x0

    .line 110
    :goto_1
    invoke-interface {p2, p0, v0}, Ldki;->t(Landroid/view/ViewGroup;Z)V

    .line 111
    .line 112
    .line 113
    :cond_4
    return-void
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
.end method

.method public final m()V
    .locals 2

    .line 1
    iget-object p0, p0, Ldjf;->K:Ljava/util/function/Supplier;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lj$/util/Optional;

    .line 8
    .line 9
    new-instance v0, Ldix;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Ldix;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final n(Lchu;)V
    .locals 2

    .line 1
    iget-object p0, p0, Ldjf;->K:Ljava/util/function/Supplier;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lj$/util/Optional;

    .line 8
    .line 9
    new-instance v0, Ldiy;

    .line 10
    .line 11
    const/4 v1, 0x6

    .line 12
    invoke-direct {v0, p1, v1}, Ldiy;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 16
    .line 17
    .line 18
    return-void
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final o(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Ldjf;->K:Ljava/util/function/Supplier;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lj$/util/Optional;

    .line 8
    .line 9
    new-instance v0, Ldja;

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    invoke-direct {v0, p1, v1}, Ldja;-><init>(II)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 16
    .line 17
    .line 18
    return-void
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method protected final p(Ldkb;)I
    .locals 2

    .line 1
    invoke-super {p0, p1}, Ldit;->p(Ldkb;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    int-to-float p1, p1

    .line 6
    iget-boolean v0, p0, Ldjf;->D:Z

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Ldjf;->F:Lj$/util/Optional;

    .line 11
    .line 12
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Ldjf;->F:Lj$/util/Optional;

    .line 19
    .line 20
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0}, Ldme;->k()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-interface {v0}, Ldme;->a()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    int-to-float p1, p0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object p0, p0, Ldjf;->H:Landroid/content/Context;

    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    const v0, 0x7f070071

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    add-float/2addr p1, p0

    .line 50
    :cond_1
    :goto_0
    float-to-int p0, p1

    .line 51
    return p0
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

.method protected final q()I
    .locals 0

    .line 1
    iget-object p0, p0, Ldit;->g:Ldki;

    .line 2
    .line 3
    invoke-interface {p0}, Ldki;->A()V

    .line 4
    .line 5
    .line 6
    const p0, 0x7f0a00b0

    .line 7
    .line 8
    .line 9
    return p0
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

.method public final r()I
    .locals 5

    .line 1
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 2
    .line 3
    iget-object v0, v0, Ldkd;->f:Labl;

    .line 4
    .line 5
    invoke-virtual {v0}, Labk;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ldkb;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    sget-object v1, Ldkb;->a:Ldkb;

    .line 14
    .line 15
    invoke-static {v0, v1}, La;->m(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0, v0}, Ldit;->p(Ldkb;)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0

    .line 27
    :cond_1
    :goto_0
    sget-object v0, Ldjf;->B:Llph;

    .line 28
    .line 29
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Llpe;

    .line 34
    .line 35
    const-string v1, "getDefaultCaptionsBoxHeightForCurrentState"

    .line 36
    .line 37
    const/16 v2, 0x1f6

    .line 38
    .line 39
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner"

    .line 40
    .line 41
    const-string v4, "CallCaptionOverlayLifecycleOwner.java"

    .line 42
    .line 43
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Llpe;

    .line 48
    .line 49
    const-string v1, "getDefaultCaptionsBoxHeightForCurrentState(): Size is null or init, using normal"

    .line 50
    .line 51
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Ldjf;->A:Lnzn;

    .line 55
    .line 56
    invoke-virtual {v0}, Lnzn;->O()Ldkb;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p0, v0}, Ldit;->p(Ldkb;)I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    return p0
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method protected final s()I
    .locals 0

    .line 1
    iget-object p0, p0, Ldit;->z:Ljzm;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljzm;->g()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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

.method protected final u()I
    .locals 1

    .line 1
    sget v0, Ldmf;->a:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iget-boolean p0, p0, Ldjf;->D:Z

    .line 5
    .line 6
    if-eq v0, p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/high16 p0, 0x40000

    .line 11
    .line 12
    :goto_0
    const v0, 0x80028

    .line 13
    .line 14
    .line 15
    or-int/2addr p0, v0

    .line 16
    return p0
    .line 17
    .line 18
.end method

.method protected final v()Landroid/view/ViewGroup;
    .locals 1

    .line 1
    iget-object v0, p0, Ldit;->g:Ldki;

    .line 2
    .line 3
    iget-object p0, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 4
    .line 5
    invoke-interface {v0}, Ldki;->b()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Landroid/view/ViewGroup;

    .line 14
    .line 15
    return-object p0
    .line 16
    .line 17
    .line 18
.end method

.method protected final w()Landroid/view/ViewGroup;
    .locals 2

    .line 1
    iget-object v0, p0, Ldjf;->H:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Ldit;->g:Ldki;

    .line 8
    .line 9
    invoke-interface {p0}, Ldki;->a()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, p0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Landroid/view/ViewGroup;

    .line 19
    .line 20
    return-object p0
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

.method protected final x()Landroid/widget/TextView;
    .locals 2

    .line 1
    iget-object p0, p0, Ldjf;->H:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const v0, 0x7f0d0031

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p0, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Landroid/widget/LinearLayout;

    .line 16
    .line 17
    const v0, 0x7f0a00bc

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Landroid/widget/TextView;

    .line 25
    .line 26
    return-object p0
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

.method protected final y()Ldjy;
    .locals 0

    .line 1
    return-object p0
    .line 2
    .line 3
    .line 4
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
