.class public final Lcbp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcaj;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Lnzn;

.field private final c:Ljava/util/concurrent/Executor;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflb;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcbp;->a:Llph;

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

.method public constructor <init>(Lnzn;Ljava/util/concurrent/Executor;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcbp;->b:Lnzn;

    .line 5
    .line 6
    iput-object p2, p0, Lcbp;->c:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    const-class v0, Ldrb;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lnzn;->K(Ljava/lang/Class;)Ldsm;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ldrb;

    .line 15
    .line 16
    invoke-interface {p1}, Ldrb;->a()Lman;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Lcbo;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-direct {v0, p0, v1}, Lcbo;-><init>(Lcbp;I)V

    .line 24
    .line 25
    .line 26
    invoke-static {p1, v0, p2}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 27
    .line 28
    .line 29
    return-void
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
.method public final a(Lcax;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcbp;->b:Lnzn;

    .line 2
    .line 3
    const-class v1, Ldrb;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lnzn;->K(Ljava/lang/Class;)Ldsm;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ldrb;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ldrb;->b(Lcax;)Lman;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    new-instance v0, Lcbo;

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-direct {v0, p0, v1}, Lcbo;-><init>(Lcbp;I)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcbp;->c:Ljava/util/concurrent/Executor;

    .line 22
    .line 23
    invoke-static {p1, v0, p0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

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

.method public final b()V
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
