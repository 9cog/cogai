.class public final Lacj;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lacn;


# instance fields
.field public final b:Lanm;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lncu;

    .line 2
    .line 3
    invoke-direct {v0}, Lncu;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lacj;->a:Lacn;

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
.end method

.method public constructor <init>(Lack;)V
    .locals 2

    .line 4
    invoke-interface {p1}, Lack;->av()Lbdx;

    move-result-object v0

    instance-of v1, p1, Laat;

    if-eqz v1, :cond_0

    .line 5
    move-object v1, p1

    check-cast v1, Laat;

    invoke-interface {v1}, Laat;->K()Lacg;

    move-result-object v1

    goto :goto_0

    .line 6
    :cond_0
    sget-object v1, Lacq;->a:Lacq;

    .line 7
    :goto_0
    invoke-static {p1}, Lwr;->h(Lack;)Laco;

    move-result-object p1

    .line 8
    invoke-direct {p0, v0, v1, p1}, Lacj;-><init>(Lbdx;Lacg;Laco;)V

    return-void
.end method

.method public constructor <init>(Lack;Lacg;)V
    .locals 1

    const-string v0, "factory"

    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    invoke-interface {p1}, Lack;->av()Lbdx;

    move-result-object v0

    .line 10
    invoke-static {p1}, Lwr;->h(Lack;)Laco;

    move-result-object p1

    .line 11
    invoke-direct {p0, v0, p2, p1}, Lacj;-><init>(Lbdx;Lacg;Laco;)V

    return-void
.end method

.method public constructor <init>(Lbdx;Lacg;)V
    .locals 1

    const-string v0, "store"

    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lacm;->a:Lacm;

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lacj;-><init>(Lbdx;Lacg;Laco;)V

    return-void
.end method

.method public constructor <init>(Lbdx;Lacg;Laco;)V
    .locals 1

    const-string v0, "store"

    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "factory"

    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "defaultCreationExtras"

    invoke-static {p3, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Lanm;

    invoke-direct {v0, p1, p2, p3}, Lanm;-><init>(Lbdx;Lacg;Laco;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lacj;->b:Lanm;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Lace;
    .locals 2

    .line 1
    invoke-static {p1}, Logl;->A(Ljava/lang/Class;)Lohn;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Lohn;->b()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lacj;->b:Lanm;

    .line 12
    .line 13
    const-string v1, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0, p1, v0}, Lanm;->j(Lohn;Ljava/lang/String;)Lace;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 25
    .line 26
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0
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
