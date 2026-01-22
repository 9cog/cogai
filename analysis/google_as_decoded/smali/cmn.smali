.class public final synthetic Lcmn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcmn;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcmn;->a:Ljava/lang/Object;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lcmn;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v2, :cond_0

    .line 8
    .line 9
    check-cast p1, Ljava/util/List;

    .line 10
    .line 11
    iget-object p0, p0, Lcmn;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Lcmv;

    .line 14
    .line 15
    iget-object p0, p0, Lcmv;->a:Lcmw;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcmw;->q()V

    .line 18
    .line 19
    .line 20
    return-object v1

    .line 21
    :cond_0
    check-cast p1, Ljava/util/List;

    .line 22
    .line 23
    new-instance p1, Lcme;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-direct {p1, v0}, Lcme;-><init>(I)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lcmn;->a:Ljava/lang/Object;

    .line 30
    .line 31
    move-object v0, p0

    .line 32
    check-cast v0, Lcmw;

    .line 33
    .line 34
    iget-object v3, v0, Lcmw;->g:Lj$/util/Optional;

    .line 35
    .line 36
    invoke-virtual {v3, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 37
    .line 38
    .line 39
    new-instance p1, Lcmf;

    .line 40
    .line 41
    invoke-direct {p1, p0, v2}, Lcmf;-><init>(Ljava/lang/Object;I)V

    .line 42
    .line 43
    .line 44
    iget-object p0, v0, Lcmw;->g:Lj$/util/Optional;

    .line 45
    .line 46
    invoke-virtual {p0, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 47
    .line 48
    .line 49
    return-object v1

    .line 50
    :cond_1
    check-cast p1, Ljava/lang/Void;

    .line 51
    .line 52
    iget-object p0, p0, Lcmn;->a:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p0, Lcmw;

    .line 55
    .line 56
    invoke-virtual {p0}, Lcmw;->o()Llgy;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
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
