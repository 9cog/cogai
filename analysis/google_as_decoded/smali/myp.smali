.class public final Lmyp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmod;


# static fields
.field static final a:Lmod;

.field static final b:Lmod;

.field public static final c:Lmod;

.field public static final d:Lmod;

.field static final e:Lmod;


# instance fields
.field private final synthetic f:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lmyp;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, Lmyp;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lmyp;->e:Lmod;

    .line 8
    .line 9
    new-instance v0, Lmyp;

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    invoke-direct {v0, v1}, Lmyp;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lmyp;->d:Lmod;

    .line 16
    .line 17
    new-instance v0, Lmyp;

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    invoke-direct {v0, v1}, Lmyp;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lmyp;->c:Lmod;

    .line 24
    .line 25
    new-instance v0, Lmyp;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-direct {v0, v1}, Lmyp;-><init>(I)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lmyp;->b:Lmod;

    .line 32
    .line 33
    new-instance v0, Lmyp;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-direct {v0, v1}, Lmyp;-><init>(I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lmyp;->a:Lmod;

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
.end method

.method private constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lmyp;->f:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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


# virtual methods
.method public final a(I)Z
    .locals 2

    .line 1
    iget p0, p0, Lmyp;->f:I

    .line 2
    .line 3
    if-eqz p0, :cond_6

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p0, v0, :cond_5

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq p0, v1, :cond_4

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq p0, v1, :cond_3

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    if-eq p1, v0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object p0, Lmyy;->b:Lmyy;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    sget-object p0, Lmyy;->a:Lmyy;

    .line 24
    .line 25
    :goto_0
    if-eqz p0, :cond_2

    .line 26
    .line 27
    return v0

    .line 28
    :cond_2
    const/4 p0, 0x0

    .line 29
    return p0

    .line 30
    :cond_3
    invoke-static {p1}, La;->K(I)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    return p0

    .line 35
    :cond_4
    invoke-static {p1}, La;->M(I)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    return p0

    .line 40
    :cond_5
    invoke-static {p1}, La;->M(I)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    return p0

    .line 45
    :cond_6
    invoke-static {p1}, La;->M(I)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    return p0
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
