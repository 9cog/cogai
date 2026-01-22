.class final Leyz;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Leyz;

.field public static final b:Leyz;

.field public static final c:Leyz;

.field public static final d:Leyz;


# instance fields
.field private final synthetic e:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Leyz;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Leyz;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Leyz;->d:Leyz;

    .line 8
    .line 9
    new-instance v0, Leyz;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-direct {v0, v1}, Leyz;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Leyz;->c:Leyz;

    .line 16
    .line 17
    new-instance v0, Leyz;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-direct {v0, v1}, Leyz;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Leyz;->b:Leyz;

    .line 24
    .line 25
    new-instance v0, Leyz;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, v1}, Leyz;-><init>(I)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Leyz;->a:Leyz;

    .line 32
    .line 33
    return-void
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

.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Leyz;->e:I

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
    iget p0, p0, Leyz;->e:I

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    if-eqz p0, :cond_2

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq p0, v1, :cond_1

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq p0, v1, :cond_0

    .line 12
    .line 13
    check-cast p1, Leyt;

    .line 14
    .line 15
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1}, Leyt;->p()V

    .line 19
    .line 20
    .line 21
    sget-object p0, Locn;->a:Locn;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    check-cast p1, Leyt;

    .line 25
    .line 26
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p1}, Leyt;->n()V

    .line 30
    .line 31
    .line 32
    sget-object p0, Locn;->a:Locn;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_1
    check-cast p1, Leyt;

    .line 36
    .line 37
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p1}, Leyt;->q()V

    .line 41
    .line 42
    .line 43
    sget-object p0, Locn;->a:Locn;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_2
    check-cast p1, Leyt;

    .line 47
    .line 48
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p1}, Leyt;->q()V

    .line 52
    .line 53
    .line 54
    sget-object p0, Locn;->a:Locn;

    .line 55
    .line 56
    return-object p0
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
