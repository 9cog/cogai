.class public final synthetic Lcur;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ldyz;Lmzz;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcur;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcur;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcur;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/Locale;Ldzi;I)V
    .locals 0

    .line 2
    iput p3, p0, Lcur;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcur;->a:Ljava/lang/Object;

    iput-object p2, p0, Lcur;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Lcur;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ldza;

    .line 6
    .line 7
    sget-object v0, Lcux;->a:Llph;

    .line 8
    .line 9
    iget-object v0, p0, Lcur;->a:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object p0, p0, Lcur;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Ldyz;

    .line 14
    .line 15
    check-cast v0, Lmzz;

    .line 16
    .line 17
    invoke-interface {p1, p0, v0}, Ldza;->a(Ldyz;Lmzz;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    check-cast p1, Lclx;

    .line 22
    .line 23
    iget-object v0, p0, Lcur;->a:Ljava/lang/Object;

    .line 24
    .line 25
    sget-object v1, Lcux;->a:Llph;

    .line 26
    .line 27
    iget-object p0, p0, Lcur;->b:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast p0, Ldzi;

    .line 34
    .line 35
    invoke-interface {p1, v0, p0}, Lclx;->n(Lj$/util/Optional;Ldzi;)V

    .line 36
    .line 37
    .line 38
    return-void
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

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 1

    .line 1
    iget v0, p0, Lcur;->c:I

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
