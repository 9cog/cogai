.class public final synthetic Lcoh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Lcor;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcor;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcoh;->a:Lcor;

    .line 5
    .line 6
    iput-object p2, p0, Lcoh;->b:Ljava/lang/String;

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
.method public final accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcoh;->a:Lcor;

    .line 2
    .line 3
    iget-object v0, v0, Lcor;->i:Lfqf;

    .line 4
    .line 5
    iget-object p0, p0, Lcoh;->b:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v1, 0x4

    .line 8
    invoke-static {v1}, Lcor;->J(I)I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    check-cast p1, Legr;

    .line 13
    .line 14
    invoke-static {v1, v2}, Lcor;->G(II)Lmns;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {v0, p0}, Lcnw;->c(Lfqf;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    iget-object v0, v2, Lmns;->b:Lmnz;

    .line 23
    .line 24
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v2}, Lmns;->o()V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object v0, v2, Lmns;->b:Lmnz;

    .line 34
    .line 35
    check-cast v0, Lbhv;

    .line 36
    .line 37
    sget-object v3, Lbhv;->a:Lbhv;

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    iget v3, v0, Lbhv;->b:I

    .line 43
    .line 44
    or-int/2addr v1, v3

    .line 45
    iput v1, v0, Lbhv;->b:I

    .line 46
    .line 47
    iput-object p0, v0, Lbhv;->e:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Lbhv;

    .line 54
    .line 55
    invoke-interface {p1, p0}, Legr;->f(Lbhv;)V

    .line 56
    .line 57
    .line 58
    return-void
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

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
