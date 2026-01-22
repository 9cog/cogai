.class public final Liyo;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Liyo;

.field public static final b:Liyo;


# instance fields
.field private final synthetic c:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Liyo;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Liyo;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Liyo;->b:Liyo;

    .line 8
    .line 9
    new-instance v0, Liyo;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1}, Liyo;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Liyo;->a:Liyo;

    .line 16
    .line 17
    return-void
    .line 18
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Liyo;->c:I

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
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
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget p0, p0, Liyo;->c:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const-string v1, "it"

    .line 5
    .line 6
    if-eqz p0, :cond_1

    .line 7
    .line 8
    check-cast p1, Ljaz;

    .line 9
    .line 10
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p1, Ljaz;->b:Ljava/util/Set;

    .line 14
    .line 15
    invoke-static {p0}, Lhjl;->w(Ljava/util/Set;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    const/4 v1, 0x0

    .line 20
    if-nez p0, :cond_0

    .line 21
    .line 22
    iget-object p0, p1, Ljaz;->b:Ljava/util/Set;

    .line 23
    .line 24
    sget-object p1, Ljbd;->d:Ljbd;

    .line 25
    .line 26
    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-nez p0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v0, v1

    .line 34
    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_1
    check-cast p1, Ljaz;

    .line 40
    .line 41
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object p0, p1, Ljaz;->b:Ljava/util/Set;

    .line 45
    .line 46
    invoke-static {p0}, Lhjl;->w(Ljava/util/Set;)Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    xor-int/2addr p0, v0

    .line 51
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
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
