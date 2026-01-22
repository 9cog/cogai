.class public final Lejv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lejd;


# static fields
.field private static final a:Llph;


# instance fields
.field private final b:Lnco;

.field private final c:Lhdy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lilj;->d:Llph;

    .line 2
    .line 3
    sput-object v0, Lejv;->a:Llph;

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

.method public constructor <init>(Lhdy;Lnco;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lejv;->b:Lnco;

    .line 5
    .line 6
    iput-object p1, p0, Lejv;->c:Lhdy;

    .line 7
    .line 8
    return-void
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
.method public final a(Llwl;)V
    .locals 14

    .line 1
    iget-object v0, p0, Lejv;->c:Lhdy;

    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgnm;

    iget-boolean v0, v0, Lgnm;->H:Z

    const-string v1, "log"

    const-string v2, "com/google/android/apps/miphone/aiai/common/pir/logging/impl/WestworldPirEventLogger"

    const-string v3, "WestworldPirEventLogger.java"

    if-eqz v0, :cond_7d

    iget v0, p1, Llwl;->b:I

    const/4 v4, 0x1

    if-ne v0, v4, :cond_7c

    iget-object p1, p1, Llwl;->c:Ljava/lang/Object;

    .line 2
    check-cast p1, Llwk;

    iget v0, p1, Llwk;->c:I

    invoke-static {v0}, Llre;->t(I)I

    move-result v5

    const/4 v6, 0x0

    if-eqz v5, :cond_7b

    add-int/lit8 v5, v5, -0x1

    const/16 v7, 0x8

    const/4 v8, 0x4

    const/4 v9, 0x2

    if-eqz v5, :cond_72

    const/4 v10, 0x3

    const/4 v11, 0x0

    if-eq v5, v4, :cond_5f

    if-eq v5, v9, :cond_56

    if-eq v5, v10, :cond_4f

    if-eq v5, v8, :cond_1

    const/4 p0, 0x5

    if-eq v5, p0, :cond_0

    goto/16 :goto_32

    .line 3
    :cond_0
    sget-object p0, Lejv;->a:Llph;

    invoke-virtual {p0}, Llns;->h()Lloq;

    move-result-object p0

    .line 4
    check-cast p0, Llpe;

    const/16 p1, 0x10b

    invoke-interface {p0, v2, v1, p1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object p0

    check-cast p0, Llpe;

    const-string p1, "PirDownloadTaskEvent.Kind case not set. Dropping PirEvent without converting to Westworld Atom."

    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    return-void

    :cond_1
    const/16 v5, 0xa

    if-ne v0, v5, :cond_2

    .line 5
    iget-object v0, p1, Llwk;->d:Ljava/lang/Object;

    .line 6
    check-cast v0, Llvv;

    goto :goto_0

    .line 7
    :cond_2
    sget-object v0, Llvv;->a:Llvv;

    .line 8
    :goto_0
    iget v0, v0, Llvv;->b:I

    invoke-static {v0}, Llre;->w(I)I

    move-result v0

    add-int/lit8 v12, v0, -0x1

    if-eqz v0, :cond_4e

    if-eqz v12, :cond_2a

    if-eq v12, v4, :cond_5

    if-eq v12, v9, :cond_4

    if-eq v12, v10, :cond_3

    goto/16 :goto_32

    .line 9
    :cond_3
    sget-object p0, Lejv;->a:Llph;

    invoke-virtual {p0}, Llns;->h()Lloq;

    move-result-object p0

    .line 10
    check-cast p0, Llpe;

    const/16 p1, 0x103

    invoke-interface {p0, v2, v1, p1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object p0

    check-cast p0, Llpe;

    const-string p1, "PirDownloadTaskEvent.Communication.Kind case not set. Dropping PirEvent without converting to Westworld Atom."

    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    return-void

    :cond_4
    iget-object p0, p0, Lejv;->b:Lnco;

    .line 11
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Legr;

    .line 12
    invoke-static {p1}, Lejj;->b(Llwk;)Lbhi;

    move-result-object p1

    .line 13
    invoke-interface {p0, p1}, Legr;->I(Lbhi;)V

    return-void

    .line 14
    :cond_5
    iget v0, p1, Llwk;->c:I

    if-ne v0, v5, :cond_6

    iget-object v0, p1, Llwk;->d:Ljava/lang/Object;

    .line 15
    check-cast v0, Llvv;

    goto :goto_1

    .line 16
    :cond_6
    sget-object v0, Llvv;->a:Llvv;

    .line 17
    :goto_1
    iget v12, v0, Llvv;->b:I

    if-ne v12, v9, :cond_7

    iget-object v0, v0, Llvv;->c:Ljava/lang/Object;

    .line 18
    check-cast v0, Llvn;

    goto :goto_2

    .line 19
    :cond_7
    sget-object v0, Llvn;->a:Llvn;

    .line 20
    :goto_2
    iget v0, v0, Llvn;->c:I

    invoke-static {v0}, La;->F(I)I

    move-result v0

    add-int/lit8 v12, v0, -0x1

    if-eqz v0, :cond_29

    if-eqz v12, :cond_28

    if-eq v12, v4, :cond_27

    if-eq v12, v9, :cond_a

    if-eq v12, v10, :cond_9

    if-eq v12, v8, :cond_8

    goto/16 :goto_32

    .line 21
    :cond_8
    sget-object p0, Lejv;->a:Llph;

    invoke-virtual {p0}, Llns;->h()Lloq;

    move-result-object p0

    .line 22
    check-cast p0, Llpe;

    const/16 p1, 0xf4

    invoke-interface {p0, v2, v1, p1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object p0

    check-cast p0, Llpe;

    const-string p1, "PirDownloadTaskEvent.Communication.MessageReceived.Kind case not set. Dropping PirEvent without converting to Westworld Atom."

    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    return-void

    .line 23
    :cond_9
    iget-object p0, p0, Lejv;->b:Lnco;

    .line 24
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Legr;

    .line 25
    invoke-static {p1}, Leje;->b(Llwk;)Lbhb;

    move-result-object p1

    .line 26
    invoke-interface {p0, p1}, Legr;->B(Lbhb;)V

    return-void

    .line 27
    :cond_a
    iget v0, p1, Llwk;->c:I

    if-ne v0, v5, :cond_b

    move v0, v4

    goto :goto_3

    :cond_b
    move v0, v11

    .line 28
    :goto_3
    invoke-static {v0}, Lhgz;->aa(Z)V

    iget v0, p1, Llwk;->c:I

    if-ne v0, v5, :cond_c

    iget-object v0, p1, Llwk;->d:Ljava/lang/Object;

    .line 29
    check-cast v0, Llvv;

    goto :goto_4

    .line 30
    :cond_c
    sget-object v0, Llvv;->a:Llvv;

    .line 31
    :goto_4
    iget v0, v0, Llvv;->b:I

    if-ne v0, v9, :cond_d

    move v0, v4

    goto :goto_5

    :cond_d
    move v0, v11

    .line 32
    :goto_5
    invoke-static {v0}, Lhgz;->aa(Z)V

    iget v0, p1, Llwk;->c:I

    if-ne v0, v5, :cond_e

    iget-object v0, p1, Llwk;->d:Ljava/lang/Object;

    .line 33
    check-cast v0, Llvv;

    goto :goto_6

    .line 34
    :cond_e
    sget-object v0, Llvv;->a:Llvv;

    .line 35
    :goto_6
    iget v1, v0, Llvv;->b:I

    if-ne v1, v9, :cond_f

    iget-object v0, v0, Llvv;->c:Ljava/lang/Object;

    .line 36
    check-cast v0, Llvn;

    goto :goto_7

    .line 37
    :cond_f
    sget-object v0, Llvn;->a:Llvn;

    .line 38
    :goto_7
    iget v0, v0, Llvn;->c:I

    if-ne v0, v8, :cond_10

    move v0, v4

    goto :goto_8

    :cond_10
    move v0, v11

    .line 39
    :goto_8
    invoke-static {v0}, Lhgz;->aa(Z)V

    new-instance v0, Llgl;

    .line 40
    invoke-direct {v0}, Llgl;-><init>()V

    move v1, v11

    :goto_9
    iget v2, p1, Llwk;->c:I

    if-ne v2, v5, :cond_11

    iget-object v2, p1, Llwk;->d:Ljava/lang/Object;

    .line 41
    check-cast v2, Llvv;

    goto :goto_a

    .line 42
    :cond_11
    sget-object v2, Llvv;->a:Llvv;

    .line 43
    :goto_a
    iget v3, v2, Llvv;->b:I

    if-ne v3, v9, :cond_12

    iget-object v2, v2, Llvv;->c:Ljava/lang/Object;

    .line 44
    check-cast v2, Llvn;

    goto :goto_b

    .line 45
    :cond_12
    sget-object v2, Llvn;->a:Llvn;

    .line 46
    :goto_b
    iget v3, v2, Llvn;->c:I

    if-ne v3, v8, :cond_13

    iget-object v2, v2, Llvn;->d:Ljava/lang/Object;

    .line 47
    check-cast v2, Llvk;

    goto :goto_c

    .line 48
    :cond_13
    sget-object v2, Llvk;->a:Llvk;

    .line 49
    :goto_c
    iget-object v2, v2, Llvk;->b:Lmoo;

    .line 50
    invoke-interface {v2}, Lmoo;->size()I

    move-result v2

    if-ge v1, v2, :cond_26

    .line 51
    sget-object v2, Lbhd;->a:Lbhd;

    .line 52
    invoke-virtual {v2}, Lmnz;->createBuilder()Lmns;

    move-result-object v2

    iget-object v3, p1, Llwk;->e:Ljava/lang/String;

    iget-object v6, v2, Lmns;->b:Lmnz;

    .line 53
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    move-result v6

    if-nez v6, :cond_14

    .line 54
    invoke-virtual {v2}, Lmns;->o()V

    :cond_14
    iget-object v6, v2, Lmns;->b:Lmnz;

    .line 55
    move-object v10, v6

    check-cast v10, Lbhd;

    .line 56
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v12, v10, Lbhd;->b:I

    or-int/2addr v12, v4

    iput v12, v10, Lbhd;->b:I

    iput-object v3, v10, Lbhd;->c:Ljava/lang/String;

    iget-object v3, p1, Llwk;->f:Ljava/lang/String;

    .line 57
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    move-result v6

    if-nez v6, :cond_15

    .line 58
    invoke-virtual {v2}, Lmns;->o()V

    :cond_15
    iget-object v6, v2, Lmns;->b:Lmnz;

    .line 59
    move-object v10, v6

    check-cast v10, Lbhd;

    .line 60
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v12, v10, Lbhd;->b:I

    or-int/2addr v12, v9

    iput v12, v10, Lbhd;->b:I

    iput-object v3, v10, Lbhd;->d:Ljava/lang/String;

    iget-wide v12, p1, Llwk;->g:J

    .line 61
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_16

    .line 62
    invoke-virtual {v2}, Lmns;->o()V

    :cond_16
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 63
    move-object v6, v3

    check-cast v6, Lbhd;

    iget v10, v6, Lbhd;->b:I

    or-int/2addr v10, v8

    iput v10, v6, Lbhd;->b:I

    iput-wide v12, v6, Lbhd;->e:J

    iget-wide v12, p1, Llwk;->h:J

    .line 64
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_17

    .line 65
    invoke-virtual {v2}, Lmns;->o()V

    :cond_17
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 66
    move-object v6, v3

    check-cast v6, Lbhd;

    iget v10, v6, Lbhd;->b:I

    or-int/2addr v10, v7

    iput v10, v6, Lbhd;->b:I

    iput-wide v12, v6, Lbhd;->f:J

    iget-wide v12, p1, Llwk;->i:J

    .line 67
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_18

    .line 68
    invoke-virtual {v2}, Lmns;->o()V

    :cond_18
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 69
    move-object v6, v3

    check-cast v6, Lbhd;

    iget v10, v6, Lbhd;->b:I

    or-int/lit8 v10, v10, 0x10

    iput v10, v6, Lbhd;->b:I

    iput-wide v12, v6, Lbhd;->g:J

    if-nez v1, :cond_1b

    iget v1, p1, Llwk;->c:I

    if-ne v1, v5, :cond_19

    iget-object v1, p1, Llwk;->d:Ljava/lang/Object;

    .line 70
    check-cast v1, Llvv;

    goto :goto_d

    .line 71
    :cond_19
    sget-object v1, Llvv;->a:Llvv;

    .line 72
    :goto_d
    iget v6, v1, Llvv;->b:I

    if-ne v6, v9, :cond_1a

    iget-object v1, v1, Llvv;->c:Ljava/lang/Object;

    .line 73
    check-cast v1, Llvn;

    goto :goto_e

    .line 74
    :cond_1a
    sget-object v1, Llvn;->a:Llvn;

    .line 75
    :goto_e
    iget-wide v12, v1, Llvn;->e:J

    long-to-int v1, v12

    move v6, v11

    goto :goto_f

    :cond_1b
    move v6, v1

    move v1, v11

    .line 76
    :goto_f
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_1c

    .line 77
    invoke-virtual {v2}, Lmns;->o()V

    :cond_1c
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 78
    move-object v10, v3

    check-cast v10, Lbhd;

    iget v12, v10, Lbhd;->b:I

    or-int/lit8 v12, v12, 0x20

    iput v12, v10, Lbhd;->b:I

    iput v1, v10, Lbhd;->h:I

    .line 79
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v1

    if-nez v1, :cond_1d

    .line 80
    invoke-virtual {v2}, Lmns;->o()V

    :cond_1d
    iget-object v1, v2, Lmns;->b:Lmnz;

    .line 81
    check-cast v1, Lbhd;

    iget v3, v1, Lbhd;->b:I

    or-int/lit8 v3, v3, 0x40

    iput v3, v1, Lbhd;->b:I

    iput v6, v1, Lbhd;->i:I

    iget v1, p1, Llwk;->c:I

    if-ne v1, v5, :cond_1e

    iget-object v1, p1, Llwk;->d:Ljava/lang/Object;

    .line 82
    check-cast v1, Llvv;

    goto :goto_10

    .line 83
    :cond_1e
    sget-object v1, Llvv;->a:Llvv;

    .line 84
    :goto_10
    iget v3, v1, Llvv;->b:I

    if-ne v3, v9, :cond_1f

    iget-object v1, v1, Llvv;->c:Ljava/lang/Object;

    .line 85
    check-cast v1, Llvn;

    goto :goto_11

    .line 86
    :cond_1f
    sget-object v1, Llvn;->a:Llvn;

    .line 87
    :goto_11
    iget v3, v1, Llvn;->c:I

    if-ne v3, v8, :cond_20

    iget-object v1, v1, Llvn;->d:Ljava/lang/Object;

    .line 88
    check-cast v1, Llvk;

    goto :goto_12

    .line 89
    :cond_20
    sget-object v1, Llvk;->a:Llvk;

    .line 90
    :goto_12
    iget-object v1, v1, Llvk;->b:Lmoo;

    .line 91
    invoke-interface {v1, v6}, Lmoo;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llvj;

    iget v1, v1, Llvj;->c:I

    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 92
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_21

    .line 93
    invoke-virtual {v2}, Lmns;->o()V

    :cond_21
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 94
    check-cast v3, Lbhd;

    iget v10, v3, Lbhd;->b:I

    or-int/lit16 v10, v10, 0x80

    iput v10, v3, Lbhd;->b:I

    iput v1, v3, Lbhd;->j:I

    iget v1, p1, Llwk;->c:I

    if-ne v1, v5, :cond_22

    iget-object v1, p1, Llwk;->d:Ljava/lang/Object;

    .line 95
    check-cast v1, Llvv;

    goto :goto_13

    .line 96
    :cond_22
    sget-object v1, Llvv;->a:Llvv;

    .line 97
    :goto_13
    iget v3, v1, Llvv;->b:I

    if-ne v3, v9, :cond_23

    iget-object v1, v1, Llvv;->c:Ljava/lang/Object;

    .line 98
    check-cast v1, Llvn;

    goto :goto_14

    .line 99
    :cond_23
    sget-object v1, Llvn;->a:Llvn;

    .line 100
    :goto_14
    iget v3, v1, Llvn;->c:I

    if-ne v3, v8, :cond_24

    iget-object v1, v1, Llvn;->d:Ljava/lang/Object;

    .line 101
    check-cast v1, Llvk;

    goto :goto_15

    .line 102
    :cond_24
    sget-object v1, Llvk;->a:Llvk;

    .line 103
    :goto_15
    iget-object v1, v1, Llvk;->b:Lmoo;

    .line 104
    invoke-interface {v1, v6}, Lmoo;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llvj;

    iget v1, v1, Llvj;->d:I

    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 105
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_25

    .line 106
    invoke-virtual {v2}, Lmns;->o()V

    :cond_25
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 107
    check-cast v3, Lbhd;

    iget v10, v3, Lbhd;->b:I

    or-int/lit16 v10, v10, 0x100

    iput v10, v3, Lbhd;->b:I

    iput v1, v3, Lbhd;->k:I

    .line 108
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    move-result-object v1

    check-cast v1, Lbhd;

    .line 109
    invoke-virtual {v0, v1}, Llgl;->h(Ljava/lang/Object;)V

    add-int/lit8 v1, v6, 0x1

    goto/16 :goto_9

    .line 110
    :cond_26
    invoke-virtual {v0}, Llgl;->g()Llgq;

    move-result-object p1

    move-object v0, p1

    check-cast v0, Llmc;

    iget v0, v0, Llmc;->c:I

    :goto_16
    if-ge v11, v0, :cond_7c

    invoke-interface {p1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 111
    check-cast v1, Lbhd;

    iget-object v2, p0, Lejv;->b:Lnco;

    .line 112
    invoke-interface {v2}, Lnco;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Legr;

    .line 113
    invoke-interface {v2, v1}, Legr;->D(Lbhd;)V

    add-int/lit8 v11, v11, 0x1

    goto :goto_16

    .line 114
    :cond_27
    iget-object p0, p0, Lejv;->b:Lnco;

    .line 115
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Legr;

    .line 116
    invoke-static {p1}, Leji;->b(Llwk;)Lbhh;

    move-result-object p1

    .line 117
    invoke-interface {p0, p1}, Legr;->H(Lbhh;)V

    return-void

    .line 118
    :cond_28
    iget-object p0, p0, Lejv;->b:Lnco;

    .line 119
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Legr;

    .line 120
    invoke-static {p1}, Lejg;->b(Llwk;)Lbhf;

    move-result-object p1

    .line 121
    invoke-interface {p0, p1}, Legr;->F(Lbhf;)V

    return-void

    .line 122
    :cond_29
    throw v6

    .line 123
    :cond_2a
    iget v0, p1, Llwk;->c:I

    if-ne v0, v5, :cond_2b

    iget-object v0, p1, Llwk;->d:Ljava/lang/Object;

    .line 124
    check-cast v0, Llvv;

    goto :goto_17

    .line 125
    :cond_2b
    sget-object v0, Llvv;->a:Llvv;

    .line 126
    :goto_17
    iget v12, v0, Llvv;->b:I

    if-ne v12, v4, :cond_2c

    iget-object v0, v0, Llvv;->c:Ljava/lang/Object;

    .line 127
    check-cast v0, Llvs;

    goto :goto_18

    .line 128
    :cond_2c
    sget-object v0, Llvs;->a:Llvs;

    .line 129
    :goto_18
    iget v0, v0, Llvs;->c:I

    invoke-static {v0}, Llre;->v(I)I

    move-result v0

    add-int/lit8 v12, v0, -0x1

    if-eqz v0, :cond_4d

    if-eqz v12, :cond_4c

    if-eq v12, v4, :cond_4b

    if-eq v12, v9, :cond_2e

    if-eq v12, v10, :cond_2d

    goto/16 :goto_32

    .line 130
    :cond_2d
    sget-object p0, Lejv;->a:Llph;

    invoke-virtual {p0}, Llns;->h()Lloq;

    move-result-object p0

    .line 131
    check-cast p0, Llpe;

    const/16 p1, 0xce

    invoke-interface {p0, v2, v1, p1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object p0

    check-cast p0, Llpe;

    const-string p1, "PirDownloadTaskEvent.Communication.MessageSent.Kind case not set. Dropping PirEvent without converting to Westworld Atom."

    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    return-void

    .line 132
    :cond_2e
    iget v0, p1, Llwk;->c:I

    if-ne v0, v5, :cond_2f

    move v0, v4

    goto :goto_19

    :cond_2f
    move v0, v11

    .line 133
    :goto_19
    invoke-static {v0}, Lhgz;->aa(Z)V

    iget v0, p1, Llwk;->c:I

    if-ne v0, v5, :cond_30

    iget-object v0, p1, Llwk;->d:Ljava/lang/Object;

    .line 134
    check-cast v0, Llvv;

    goto :goto_1a

    .line 135
    :cond_30
    sget-object v0, Llvv;->a:Llvv;

    .line 136
    :goto_1a
    iget v0, v0, Llvv;->b:I

    if-ne v0, v4, :cond_31

    move v0, v4

    goto :goto_1b

    :cond_31
    move v0, v11

    .line 137
    :goto_1b
    invoke-static {v0}, Lhgz;->aa(Z)V

    iget v0, p1, Llwk;->c:I

    if-ne v0, v5, :cond_32

    iget-object v0, p1, Llwk;->d:Ljava/lang/Object;

    .line 138
    check-cast v0, Llvv;

    goto :goto_1c

    .line 139
    :cond_32
    sget-object v0, Llvv;->a:Llvv;

    .line 140
    :goto_1c
    iget v1, v0, Llvv;->b:I

    if-ne v1, v4, :cond_33

    iget-object v0, v0, Llvv;->c:Ljava/lang/Object;

    .line 141
    check-cast v0, Llvs;

    goto :goto_1d

    .line 142
    :cond_33
    sget-object v0, Llvs;->a:Llvs;

    .line 143
    :goto_1d
    iget v0, v0, Llvs;->c:I

    if-ne v0, v8, :cond_34

    move v0, v4

    goto :goto_1e

    :cond_34
    move v0, v11

    .line 144
    :goto_1e
    invoke-static {v0}, Lhgz;->aa(Z)V

    new-instance v0, Llgl;

    .line 145
    invoke-direct {v0}, Llgl;-><init>()V

    move v1, v11

    :goto_1f
    iget v2, p1, Llwk;->c:I

    if-ne v2, v5, :cond_35

    iget-object v2, p1, Llwk;->d:Ljava/lang/Object;

    .line 146
    check-cast v2, Llvv;

    goto :goto_20

    .line 147
    :cond_35
    sget-object v2, Llvv;->a:Llvv;

    .line 148
    :goto_20
    iget v3, v2, Llvv;->b:I

    if-ne v3, v4, :cond_36

    iget-object v2, v2, Llvv;->c:Ljava/lang/Object;

    .line 149
    check-cast v2, Llvs;

    goto :goto_21

    .line 150
    :cond_36
    sget-object v2, Llvs;->a:Llvs;

    .line 151
    :goto_21
    iget v3, v2, Llvs;->c:I

    if-ne v3, v8, :cond_37

    iget-object v2, v2, Llvs;->d:Ljava/lang/Object;

    .line 152
    check-cast v2, Llvp;

    goto :goto_22

    .line 153
    :cond_37
    sget-object v2, Llvp;->a:Llvp;

    .line 154
    :goto_22
    iget-object v2, v2, Llvp;->b:Lmoo;

    .line 155
    invoke-interface {v2}, Lmoo;->size()I

    move-result v2

    if-ge v1, v2, :cond_4a

    .line 156
    sget-object v2, Lbhc;->a:Lbhc;

    .line 157
    invoke-virtual {v2}, Lmnz;->createBuilder()Lmns;

    move-result-object v2

    iget-object v3, p1, Llwk;->e:Ljava/lang/String;

    iget-object v6, v2, Lmns;->b:Lmnz;

    .line 158
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    move-result v6

    if-nez v6, :cond_38

    .line 159
    invoke-virtual {v2}, Lmns;->o()V

    :cond_38
    iget-object v6, v2, Lmns;->b:Lmnz;

    .line 160
    move-object v10, v6

    check-cast v10, Lbhc;

    .line 161
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v12, v10, Lbhc;->b:I

    or-int/2addr v12, v4

    iput v12, v10, Lbhc;->b:I

    iput-object v3, v10, Lbhc;->c:Ljava/lang/String;

    iget-object v3, p1, Llwk;->f:Ljava/lang/String;

    .line 162
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    move-result v6

    if-nez v6, :cond_39

    .line 163
    invoke-virtual {v2}, Lmns;->o()V

    :cond_39
    iget-object v6, v2, Lmns;->b:Lmnz;

    .line 164
    move-object v10, v6

    check-cast v10, Lbhc;

    .line 165
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v12, v10, Lbhc;->b:I

    or-int/2addr v12, v9

    iput v12, v10, Lbhc;->b:I

    iput-object v3, v10, Lbhc;->d:Ljava/lang/String;

    iget-wide v12, p1, Llwk;->g:J

    .line 166
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_3a

    .line 167
    invoke-virtual {v2}, Lmns;->o()V

    :cond_3a
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 168
    move-object v6, v3

    check-cast v6, Lbhc;

    iget v10, v6, Lbhc;->b:I

    or-int/2addr v10, v8

    iput v10, v6, Lbhc;->b:I

    iput-wide v12, v6, Lbhc;->e:J

    iget-wide v12, p1, Llwk;->h:J

    .line 169
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_3b

    .line 170
    invoke-virtual {v2}, Lmns;->o()V

    :cond_3b
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 171
    move-object v6, v3

    check-cast v6, Lbhc;

    iget v10, v6, Lbhc;->b:I

    or-int/2addr v10, v7

    iput v10, v6, Lbhc;->b:I

    iput-wide v12, v6, Lbhc;->f:J

    iget-wide v12, p1, Llwk;->i:J

    .line 172
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_3c

    .line 173
    invoke-virtual {v2}, Lmns;->o()V

    :cond_3c
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 174
    move-object v6, v3

    check-cast v6, Lbhc;

    iget v10, v6, Lbhc;->b:I

    or-int/lit8 v10, v10, 0x10

    iput v10, v6, Lbhc;->b:I

    iput-wide v12, v6, Lbhc;->g:J

    if-nez v1, :cond_3f

    iget v1, p1, Llwk;->c:I

    if-ne v1, v5, :cond_3d

    iget-object v1, p1, Llwk;->d:Ljava/lang/Object;

    .line 175
    check-cast v1, Llvv;

    goto :goto_23

    .line 176
    :cond_3d
    sget-object v1, Llvv;->a:Llvv;

    .line 177
    :goto_23
    iget v6, v1, Llvv;->b:I

    if-ne v6, v4, :cond_3e

    iget-object v1, v1, Llvv;->c:Ljava/lang/Object;

    .line 178
    check-cast v1, Llvs;

    goto :goto_24

    .line 179
    :cond_3e
    sget-object v1, Llvs;->a:Llvs;

    .line 180
    :goto_24
    iget-wide v12, v1, Llvs;->e:J

    long-to-int v1, v12

    move v6, v1

    move v1, v11

    goto :goto_25

    :cond_3f
    move v6, v11

    .line 181
    :goto_25
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_40

    .line 182
    invoke-virtual {v2}, Lmns;->o()V

    :cond_40
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 183
    move-object v10, v3

    check-cast v10, Lbhc;

    iget v12, v10, Lbhc;->b:I

    or-int/lit8 v12, v12, 0x20

    iput v12, v10, Lbhc;->b:I

    iput v6, v10, Lbhc;->h:I

    int-to-long v12, v1

    .line 184
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_41

    .line 185
    invoke-virtual {v2}, Lmns;->o()V

    :cond_41
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 186
    check-cast v3, Lbhc;

    iget v6, v3, Lbhc;->b:I

    or-int/lit8 v6, v6, 0x40

    iput v6, v3, Lbhc;->b:I

    iput-wide v12, v3, Lbhc;->i:J

    iget v3, p1, Llwk;->c:I

    if-ne v3, v5, :cond_42

    iget-object v3, p1, Llwk;->d:Ljava/lang/Object;

    .line 187
    check-cast v3, Llvv;

    goto :goto_26

    .line 188
    :cond_42
    sget-object v3, Llvv;->a:Llvv;

    .line 189
    :goto_26
    iget v6, v3, Llvv;->b:I

    if-ne v6, v4, :cond_43

    iget-object v3, v3, Llvv;->c:Ljava/lang/Object;

    .line 190
    check-cast v3, Llvs;

    goto :goto_27

    .line 191
    :cond_43
    sget-object v3, Llvs;->a:Llvs;

    .line 192
    :goto_27
    iget v6, v3, Llvs;->c:I

    if-ne v6, v8, :cond_44

    iget-object v3, v3, Llvs;->d:Ljava/lang/Object;

    .line 193
    check-cast v3, Llvp;

    goto :goto_28

    .line 194
    :cond_44
    sget-object v3, Llvp;->a:Llvp;

    .line 195
    :goto_28
    iget-object v3, v3, Llvp;->b:Lmoo;

    .line 196
    invoke-interface {v3, v1}, Lmoo;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Llvo;

    iget v3, v3, Llvo;->c:I

    int-to-long v12, v3

    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 197
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_45

    .line 198
    invoke-virtual {v2}, Lmns;->o()V

    :cond_45
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 199
    check-cast v3, Lbhc;

    iget v6, v3, Lbhc;->b:I

    or-int/lit16 v6, v6, 0x80

    iput v6, v3, Lbhc;->b:I

    iput-wide v12, v3, Lbhc;->j:J

    iget v3, p1, Llwk;->c:I

    if-ne v3, v5, :cond_46

    iget-object v3, p1, Llwk;->d:Ljava/lang/Object;

    .line 200
    check-cast v3, Llvv;

    goto :goto_29

    .line 201
    :cond_46
    sget-object v3, Llvv;->a:Llvv;

    .line 202
    :goto_29
    iget v6, v3, Llvv;->b:I

    if-ne v6, v4, :cond_47

    iget-object v3, v3, Llvv;->c:Ljava/lang/Object;

    .line 203
    check-cast v3, Llvs;

    goto :goto_2a

    .line 204
    :cond_47
    sget-object v3, Llvs;->a:Llvs;

    .line 205
    :goto_2a
    iget v6, v3, Llvs;->c:I

    if-ne v6, v8, :cond_48

    iget-object v3, v3, Llvs;->d:Ljava/lang/Object;

    .line 206
    check-cast v3, Llvp;

    goto :goto_2b

    .line 207
    :cond_48
    sget-object v3, Llvp;->a:Llvp;

    .line 208
    :goto_2b
    iget-object v3, v3, Llvp;->b:Lmoo;

    .line 209
    invoke-interface {v3, v1}, Lmoo;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Llvo;

    iget v3, v3, Llvo;->d:I

    iget-object v6, v2, Lmns;->b:Lmnz;

    .line 210
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    move-result v6

    if-nez v6, :cond_49

    .line 211
    invoke-virtual {v2}, Lmns;->o()V

    :cond_49
    iget-object v6, v2, Lmns;->b:Lmnz;

    .line 212
    check-cast v6, Lbhc;

    iget v10, v6, Lbhc;->b:I

    or-int/lit16 v10, v10, 0x100

    iput v10, v6, Lbhc;->b:I

    iput v3, v6, Lbhc;->k:I

    .line 213
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    move-result-object v2

    check-cast v2, Lbhc;

    .line 214
    invoke-virtual {v0, v2}, Llgl;->h(Ljava/lang/Object;)V

    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_1f

    .line 215
    :cond_4a
    invoke-virtual {v0}, Llgl;->g()Llgq;

    move-result-object p1

    move-object v0, p1

    check-cast v0, Llmc;

    iget v0, v0, Llmc;->c:I

    :goto_2c
    if-ge v11, v0, :cond_7c

    invoke-interface {p1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 216
    check-cast v1, Lbhc;

    iget-object v2, p0, Lejv;->b:Lnco;

    .line 217
    invoke-interface {v2}, Lnco;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Legr;

    .line 218
    invoke-interface {v2, v1}, Legr;->C(Lbhc;)V

    add-int/lit8 v11, v11, 0x1

    goto :goto_2c

    .line 219
    :cond_4b
    iget-object p0, p0, Lejv;->b:Lnco;

    .line 220
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Legr;

    .line 221
    invoke-static {p1}, Lejh;->b(Llwk;)Lbhg;

    move-result-object p1

    .line 222
    invoke-interface {p0, p1}, Legr;->G(Lbhg;)V

    return-void

    .line 223
    :cond_4c
    iget-object p0, p0, Lejv;->b:Lnco;

    .line 224
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Legr;

    .line 225
    invoke-static {p1}, Lejf;->b(Llwk;)Lbhe;

    move-result-object p1

    .line 226
    invoke-interface {p0, p1}, Legr;->E(Lbhe;)V

    return-void

    .line 227
    :cond_4d
    throw v6

    .line 228
    :cond_4e
    throw v6

    :cond_4f
    const/16 v5, 0x9

    if-ne v0, v5, :cond_50

    .line 229
    iget-object v0, p1, Llwk;->d:Ljava/lang/Object;

    .line 230
    check-cast v0, Llvz;

    goto :goto_2d

    .line 231
    :cond_50
    sget-object v0, Llvz;->a:Llvz;

    .line 232
    :goto_2d
    iget v0, v0, Llvz;->c:I

    invoke-static {v0}, Llre;->u(I)I

    move-result v0

    add-int/lit8 v5, v0, -0x1

    if-eqz v0, :cond_55

    if-eqz v5, :cond_54

    if-eq v5, v4, :cond_53

    if-eq v5, v9, :cond_52

    if-eq v5, v10, :cond_51

    goto/16 :goto_32

    :cond_51
    sget-object p0, Lejv;->a:Llph;

    invoke-virtual {p0}, Llns;->h()Lloq;

    move-result-object p0

    .line 233
    check-cast p0, Llpe;

    const/16 p1, 0xa9

    invoke-interface {p0, v2, v1, p1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object p0

    check-cast p0, Llpe;

    const-string p1, "PirDownloadTaskEvent.CryptoOperation.Operation case not set. Dropping PirEvent without converting to Westworld Atom."

    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    return-void

    .line 234
    :cond_52
    iget-object p0, p0, Lejv;->b:Lnco;

    .line 235
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Legr;

    .line 236
    invoke-static {p1}, Lejm;->b(Llwk;)Lbhm;

    move-result-object p1

    .line 237
    invoke-interface {p0, p1}, Legr;->M(Lbhm;)V

    return-void

    :cond_53
    iget-object p0, p0, Lejv;->b:Lnco;

    .line 238
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Legr;

    .line 239
    invoke-static {p1}, Lejl;->b(Llwk;)Lbhl;

    move-result-object p1

    .line 240
    invoke-interface {p0, p1}, Legr;->L(Lbhl;)V

    return-void

    .line 241
    :cond_54
    iget-object p0, p0, Lejv;->b:Lnco;

    .line 242
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Legr;

    .line 243
    invoke-static {p1}, Lejk;->b(Llwk;)Lbhk;

    move-result-object p1

    .line 244
    invoke-interface {p0, p1}, Legr;->K(Lbhk;)V

    return-void

    .line 245
    :cond_55
    throw v6

    :cond_56
    if-ne v0, v7, :cond_57

    .line 246
    iget-object v0, p1, Llwk;->d:Ljava/lang/Object;

    .line 247
    check-cast v0, Llwe;

    goto :goto_2e

    .line 248
    :cond_57
    sget-object v0, Llwe;->a:Llwe;

    .line 249
    :goto_2e
    iget v0, v0, Llwe;->b:I

    if-eqz v0, :cond_5a

    if-eq v0, v4, :cond_59

    if-eq v0, v9, :cond_58

    move v10, v11

    goto :goto_2f

    :cond_58
    move v10, v9

    goto :goto_2f

    :cond_59
    move v10, v4

    :cond_5a
    :goto_2f
    add-int/lit8 v0, v10, -0x1

    if-eqz v10, :cond_5e

    if-eqz v0, :cond_5d

    if-eq v0, v4, :cond_5c

    if-eq v0, v9, :cond_5b

    goto/16 :goto_32

    :cond_5b
    sget-object p0, Lejv;->a:Llph;

    invoke-virtual {p0}, Llns;->h()Lloq;

    move-result-object p0

    .line 250
    check-cast p0, Llpe;

    const/16 p1, 0x8c

    invoke-interface {p0, v2, v1, p1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object p0

    check-cast p0, Llpe;

    const-string p1, "PirDownloadTaskEvent.StateTransition.Kind case not set. Dropping PirEvent without converting to Westworld Atom."

    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    return-void

    .line 251
    :cond_5c
    iget-object p0, p0, Lejv;->b:Lnco;

    .line 252
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Legr;

    .line 253
    invoke-static {p1}, Lejp;->b(Llwk;)Lbhp;

    move-result-object p1

    .line 254
    invoke-interface {p0, p1}, Legr;->P(Lbhp;)V

    return-void

    .line 255
    :cond_5d
    iget-object p0, p0, Lejv;->b:Lnco;

    .line 256
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Legr;

    .line 257
    invoke-static {p1}, Lejo;->b(Llwk;)Lbho;

    move-result-object p1

    .line 258
    invoke-interface {p0, p1}, Legr;->O(Lbho;)V

    return-void

    .line 259
    :cond_5e
    throw v6

    :cond_5f
    const/4 v5, 0x7

    if-ne v0, v5, :cond_60

    .line 260
    iget-object v0, p1, Llwk;->d:Ljava/lang/Object;

    .line 261
    check-cast v0, Llwi;

    goto :goto_30

    .line 262
    :cond_60
    sget-object v0, Llwi;->a:Llwi;

    .line 263
    :goto_30
    iget v0, v0, Llwi;->b:I

    if-eqz v0, :cond_63

    if-eq v0, v4, :cond_62

    if-eq v0, v9, :cond_61

    move v10, v11

    goto :goto_31

    :cond_61
    move v10, v9

    goto :goto_31

    :cond_62
    move v10, v4

    :cond_63
    :goto_31
    add-int/lit8 v0, v10, -0x1

    if-eqz v10, :cond_71

    if-eqz v0, :cond_66

    if-eq v0, v4, :cond_65

    if-eq v0, v9, :cond_64

    goto/16 :goto_32

    :cond_64
    sget-object p0, Lejv;->a:Llph;

    invoke-virtual {p0}, Llns;->h()Lloq;

    move-result-object p0

    .line 264
    check-cast p0, Llpe;

    const/16 p1, 0x75

    invoke-interface {p0, v2, v1, p1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object p0

    check-cast p0, Llpe;

    const-string p1, "PirDownloadTaskEvent.TaskCompleted.Outcome case not set. Dropping PirEvent without converting to Westworld Atom."

    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    return-void

    .line 265
    :cond_65
    iget-object p0, p0, Lejv;->b:Lnco;

    .line 266
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Legr;

    .line 267
    invoke-static {p1}, Lejn;->b(Llwk;)Lbhn;

    move-result-object p1

    .line 268
    invoke-interface {p0, p1}, Legr;->N(Lbhn;)V

    return-void

    .line 269
    :cond_66
    iget-object p0, p0, Lejv;->b:Lnco;

    .line 270
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Legr;

    .line 271
    sget-object v0, Lbhq;->a:Lbhq;

    .line 272
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    move-result-object v0

    iget v1, p1, Llwk;->b:I

    and-int/2addr v1, v4

    if-eqz v1, :cond_68

    iget-object v1, p1, Llwk;->e:Ljava/lang/String;

    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 273
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    move-result v2

    if-nez v2, :cond_67

    .line 274
    invoke-virtual {v0}, Lmns;->o()V

    :cond_67
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 275
    check-cast v2, Lbhq;

    .line 276
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, v2, Lbhq;->b:I

    or-int/2addr v3, v4

    iput v3, v2, Lbhq;->b:I

    iput-object v1, v2, Lbhq;->c:Ljava/lang/String;

    :cond_68
    iget v1, p1, Llwk;->b:I

    and-int/2addr v1, v9

    if-eqz v1, :cond_6a

    iget-object v1, p1, Llwk;->f:Ljava/lang/String;

    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 277
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    move-result v2

    if-nez v2, :cond_69

    .line 278
    invoke-virtual {v0}, Lmns;->o()V

    :cond_69
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 279
    check-cast v2, Lbhq;

    .line 280
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, v2, Lbhq;->b:I

    or-int/2addr v3, v9

    iput v3, v2, Lbhq;->b:I

    iput-object v1, v2, Lbhq;->d:Ljava/lang/String;

    :cond_6a
    iget v1, p1, Llwk;->b:I

    and-int/2addr v1, v8

    if-eqz v1, :cond_6c

    iget-wide v1, p1, Llwk;->g:J

    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 281
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_6b

    .line 282
    invoke-virtual {v0}, Lmns;->o()V

    :cond_6b
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 283
    check-cast v3, Lbhq;

    iget v4, v3, Lbhq;->b:I

    or-int/2addr v4, v8

    iput v4, v3, Lbhq;->b:I

    iput-wide v1, v3, Lbhq;->e:J

    :cond_6c
    iget v1, p1, Llwk;->b:I

    and-int/2addr v1, v7

    if-eqz v1, :cond_6e

    iget-wide v1, p1, Llwk;->h:J

    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 284
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_6d

    .line 285
    invoke-virtual {v0}, Lmns;->o()V

    :cond_6d
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 286
    check-cast v3, Lbhq;

    iget v4, v3, Lbhq;->b:I

    or-int/2addr v4, v7

    iput v4, v3, Lbhq;->b:I

    iput-wide v1, v3, Lbhq;->f:J

    :cond_6e
    iget v1, p1, Llwk;->b:I

    and-int/lit8 v1, v1, 0x10

    if-eqz v1, :cond_70

    iget-wide v1, p1, Llwk;->i:J

    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 287
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    move-result p1

    if-nez p1, :cond_6f

    .line 288
    invoke-virtual {v0}, Lmns;->o()V

    :cond_6f
    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 289
    check-cast p1, Lbhq;

    iget v3, p1, Lbhq;->b:I

    or-int/lit8 v3, v3, 0x10

    iput v3, p1, Lbhq;->b:I

    iput-wide v1, p1, Lbhq;->g:J

    .line 290
    :cond_70
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    move-result-object p1

    check-cast p1, Lbhq;

    .line 291
    invoke-interface {p0, p1}, Legr;->Q(Lbhq;)V

    return-void

    .line 292
    :cond_71
    throw v6

    .line 293
    :cond_72
    iget-object p0, p0, Lejv;->b:Lnco;

    .line 294
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Legr;

    .line 295
    sget-object v0, Lbhj;->a:Lbhj;

    .line 296
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    move-result-object v0

    iget v1, p1, Llwk;->b:I

    and-int/2addr v1, v4

    if-eqz v1, :cond_74

    iget-object v1, p1, Llwk;->e:Ljava/lang/String;

    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 297
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    move-result v2

    if-nez v2, :cond_73

    .line 298
    invoke-virtual {v0}, Lmns;->o()V

    :cond_73
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 299
    check-cast v2, Lbhj;

    .line 300
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, v2, Lbhj;->b:I

    or-int/2addr v3, v4

    iput v3, v2, Lbhj;->b:I

    iput-object v1, v2, Lbhj;->c:Ljava/lang/String;

    :cond_74
    iget v1, p1, Llwk;->b:I

    and-int/2addr v1, v9

    if-eqz v1, :cond_76

    iget-object v1, p1, Llwk;->f:Ljava/lang/String;

    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 301
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    move-result v2

    if-nez v2, :cond_75

    .line 302
    invoke-virtual {v0}, Lmns;->o()V

    :cond_75
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 303
    check-cast v2, Lbhj;

    .line 304
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, v2, Lbhj;->b:I

    or-int/2addr v3, v9

    iput v3, v2, Lbhj;->b:I

    iput-object v1, v2, Lbhj;->d:Ljava/lang/String;

    :cond_76
    iget v1, p1, Llwk;->b:I

    and-int/2addr v1, v8

    if-eqz v1, :cond_78

    iget-wide v1, p1, Llwk;->g:J

    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 305
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_77

    .line 306
    invoke-virtual {v0}, Lmns;->o()V

    :cond_77
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 307
    check-cast v3, Lbhj;

    iget v4, v3, Lbhj;->b:I

    or-int/2addr v4, v8

    iput v4, v3, Lbhj;->b:I

    iput-wide v1, v3, Lbhj;->e:J

    :cond_78
    iget v1, p1, Llwk;->b:I

    and-int/2addr v1, v7

    if-eqz v1, :cond_7a

    iget-wide v1, p1, Llwk;->h:J

    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 308
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    move-result p1

    if-nez p1, :cond_79

    .line 309
    invoke-virtual {v0}, Lmns;->o()V

    :cond_79
    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 310
    check-cast p1, Lbhj;

    iget v3, p1, Lbhj;->b:I

    or-int/2addr v3, v7

    iput v3, p1, Lbhj;->b:I

    iput-wide v1, p1, Lbhj;->f:J

    .line 311
    :cond_7a
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    move-result-object p1

    check-cast p1, Lbhj;

    .line 312
    invoke-interface {p0, p1}, Legr;->J(Lbhj;)V

    return-void

    .line 313
    :cond_7b
    throw v6

    :cond_7c
    :goto_32
    return-void

    .line 314
    :cond_7d
    sget-object p0, Lejv;->a:Llph;

    invoke-virtual {p0}, Llns;->d()Lloq;

    move-result-object p0

    .line 315
    check-cast p0, Llpe;

    const/16 p1, 0x57

    invoke-interface {p0, v2, v1, p1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object p0

    check-cast p0, Llpe;

    const-string p1, "Westworld logging is disabled, skipping."

    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    return-void
.end method
