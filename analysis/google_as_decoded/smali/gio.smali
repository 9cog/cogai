.class public final synthetic Lgio;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Ljut;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljut;I)V
    .locals 0

    .line 1
    iput p3, p0, Lgio;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgio;->b:Ljava/lang/Object;

    iput-object p2, p0, Lgio;->a:Ljut;

    return-void
.end method

.method public synthetic constructor <init>(Ljut;Lj$/util/Optional;I)V
    .locals 0

    .line 2
    iput p3, p0, Lgio;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgio;->a:Ljut;

    iput-object p2, p0, Lgio;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Lgio;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljpp;

    .line 6
    .line 7
    sget v0, Lgir;->a:I

    .line 8
    .line 9
    iget-object v0, p0, Lgio;->a:Ljut;

    .line 10
    .line 11
    iget-object p0, p0, Lgio;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Ljava/lang/String;

    .line 14
    .line 15
    iget-object v1, v0, Ljut;->d:Lmxu;

    .line 16
    .line 17
    iget-object v0, v0, Ljut;->b:Ljava/lang/String;

    .line 18
    .line 19
    invoke-interface {p1, p0, v1, v0}, Ljpp;->e(Ljava/lang/String;Lmxu;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    check-cast p1, Ljrf;

    .line 24
    .line 25
    sget v0, Lgir;->a:I

    .line 26
    .line 27
    iget-object v0, p0, Lgio;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lj$/util/Optional;

    .line 30
    .line 31
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lgio;->a:Ljut;

    .line 35
    .line 36
    iget-object p0, p0, Ljut;->b:Ljava/lang/String;

    .line 37
    .line 38
    invoke-interface {p1, p0}, Ljrf;->k(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-void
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

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 1

    .line 1
    iget v0, p0, Lgio;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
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
